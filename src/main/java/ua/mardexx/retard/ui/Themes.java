package ua.mardexx.retard.ui;

import com.google.gson.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import net.fabricmc.loader.api.FabricLoader;

/** Original xN palette and compressed DirectoryManager .file representation. */
public final class Themes {
    public record Selector(String key,String label,String legacyLabel,int initial) {}
    public record Theme(String name,String author,boolean builtin,Map<String,Integer> values) {
        public Theme {values=Collections.unmodifiableMap(new LinkedHashMap<>(values));}
    }
    private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
    private static final List<Selector> selectors;
    private static final LinkedHashMap<String,Theme> themes=new LinkedHashMap<>();
    private static final Map<String,Path> files=new HashMap<>();
    private static Theme current;
    static {
        try(var reader=new InputStreamReader(Objects.requireNonNull(Themes.class.getResourceAsStream("/mardexx-theme-selectors.json")),StandardCharsets.UTF_8)) {
            selectors=List.of(GSON.fromJson(reader,Selector[].class));
        }catch(IOException e){throw new UncheckedIOException(e);}
    }
    public static void init() {
        reload();
        var file=directory().resolve("Theme.file");
        try {current=Files.isRegularFile(file)?read(file):resource("Current.file");}
        catch(IOException|RuntimeException e){log("Could not read active theme",e);current=themes.values().iterator().next();}
        var listed=themes.get(current.name);
        if(listed!=null)current=new Theme(current.name,current.author,listed.builtin,current.values);
        apply();
    }
    public static List<Selector> selectors(){return selectors;}
    public static List<Theme> all(){return List.copyOf(themes.values());}
    public static Theme current(){return current;}
    public static int color(String key){return current.values.get(key);}
    public static Path directory(){return FabricLoader.getInstance().getConfigDir().resolve("mardexx/themes");}
    public static void reload() {
        themes.clear();files.clear();
        // Non-default supplied themes are ordinary editable/deletable files in the reference client.
        var installed=directory().resolve(".bundled-themes-v1");
        if(!Files.exists(installed))try {
            for(var name:List.of("Iconic.file","500$.file")) {
                var theme=resource(name);var file=directory().resolve(theme.name+".file");
                if(!Files.exists(file))write(file,theme);
            }
            Files.writeString(installed,"1",StandardCharsets.UTF_8);
        }catch(IOException|RuntimeException e){log("Could not install editable supplied themes",e);}
        for(var name:List.of("Iconic.file","Blue.file","500$.file"))try {
            var theme=resource(name);if(theme.builtin || Files.isRegularFile(directory().resolve(theme.name+".file")))themes.put(theme.name,theme);
        }catch(IOException|RuntimeException e){log("Could not read bundled theme "+name,e);}
        if(Files.isDirectory(directory()))try(var paths=Files.list(directory())) {
            for(var file:paths.filter(p->p.getFileName().toString().endsWith(".file") && !p.getFileName().toString().equals("Theme.file")).sorted().toList())try {
                var theme=read(file);themes.put(theme.name,theme);files.put(theme.name,file);
            }catch(IOException|RuntimeException e){log("Could not read theme "+file.getFileName(),e);}
        }catch(IOException e){log("Could not list themes",e);}
    }
    private static Theme resource(String name)throws IOException {
        try(var stream=Objects.requireNonNull(Themes.class.getResourceAsStream("/assets/mardexx/themes/"+name))) {return read(stream);}
    }
    public static Theme read(Path file)throws IOException {try(var stream=Files.newInputStream(file)){return read(stream);}}
    private static Theme read(InputStream stream)throws IOException {
        // Cap inflated input: a palette has only 24 entries; malformed files must not allocate without bounds.
        try(var compressed=new InflaterInputStream(stream)) {
            byte[] bytes=compressed.readNBytes(262145);if(bytes.length>262144)throw new IOException("Theme file is too large");
            var json=JsonParser.parseString(new String(bytes,StandardCharsets.UTF_8)).getAsJsonObject();
            var values=new LinkedHashMap<String,Integer>();for(var selector:selectors)values.put(selector.key,selector.initial);
            for(var entry:json.getAsJsonArray("values"))for(var pair:entry.getAsJsonObject().entrySet()) {
                var selector=selectors.stream().filter(s->s.key.equals(pair.getKey()) || s.label.equals(pair.getKey()) || s.legacyLabel.equals(pair.getKey())).findFirst();
                if(selector.isPresent()){long value=pair.getValue().getAsLong();if(value<Integer.MIN_VALUE || value>0xffffffffL)throw new IOException("Invalid ARGB value");values.put(selector.get().key,(int)value);}
            }
            String name=json.get("name").getAsString();if(name.isBlank())throw new IOException("Theme name is empty");
            if (name.equals("Синяя") && json.has("default") && json.get("default").getAsBoolean()) name="Blue";
            return new Theme(name,json.has("author")?json.get("author").getAsString():"",json.has("default") && json.get("default").getAsBoolean(),values);
        }
    }
    public static void select(Theme theme){current=new Theme(theme.name,theme.author,theme.builtin,theme.values);apply();persist();}
    public static void setColor(String key,int argb) {
        if(!current.values.containsKey(key))throw new IllegalArgumentException(key);
        var values=new LinkedHashMap<>(current.values);values.put(key,argb);current=new Theme(current.name,current.author,current.builtin,values);apply();persist();
    }
    public static Theme saveAs(String name,String author)throws IOException {
        String safe=name.trim();if(safe.isEmpty() || safe.equalsIgnoreCase("Theme") || safe.matches(".*[\\\\/:*?\"<>|].*") || safe.endsWith(".") || safe.length()>80)throw new IOException("Invalid theme name");
        if(themes.values().stream().anyMatch(t->t.name.equalsIgnoreCase(safe)) || Files.exists(directory().resolve(safe+".file")))throw new IOException("A theme with this name already exists");
        var theme=new Theme(safe,author,false,current.values);var file=directory().resolve(safe+".file");write(file,theme);themes.put(theme.name,theme);files.put(theme.name,file);select(theme);return theme;
    }
    public static boolean canManage(Theme theme){return !theme.builtin && files.containsKey(theme.name);}
    public static void delete(Theme theme)throws IOException {
        if(!canManage(theme))throw new IOException("This theme cannot be deleted");
        var previous=all();int index=previous.indexOf(theme);var fallback=previous.get(index>0?index-1:1);
        Files.deleteIfExists(files.get(theme.name));reload();
        if(current.name.equals(theme.name))select(themes.getOrDefault(fallback.name,themes.values().iterator().next()));
    }
    public static java.awt.datatransfer.Transferable fileTransfer(Theme theme)throws IOException {
        if(!canManage(theme))throw new IOException("Theme file unavailable");
        var path=files.get(theme.name).toFile();
        return new java.awt.datatransfer.Transferable() {
            public java.awt.datatransfer.DataFlavor[] getTransferDataFlavors(){return new java.awt.datatransfer.DataFlavor[]{java.awt.datatransfer.DataFlavor.javaFileListFlavor};}
            public boolean isDataFlavorSupported(java.awt.datatransfer.DataFlavor flavor){return java.awt.datatransfer.DataFlavor.javaFileListFlavor.equals(flavor);}
            public Object getTransferData(java.awt.datatransfer.DataFlavor flavor)throws java.awt.datatransfer.UnsupportedFlavorException {
                if(!isDataFlavorSupported(flavor))throw new java.awt.datatransfer.UnsupportedFlavorException(flavor);return List.of(path);
            }
        };
    }
    public static void copyFile(Theme theme)throws IOException {java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(fileTransfer(theme),null);}
    private static void persist(){try{write(directory().resolve("Theme.file"),current);}catch(IOException e){log("Could not save active theme",e);}}
    private static void write(Path file,Theme theme)throws IOException {
        var json=new JsonObject();json.addProperty("name",theme.name);json.addProperty("author",theme.author);json.addProperty("default",theme.builtin);
        var values=new JsonArray();for(var selector:selectors){var entry=new JsonObject();entry.addProperty(selector.key,theme.values.get(selector.key));values.add(entry);}json.add("values",values);
        Files.createDirectories(file.getParent());var temp=Files.createTempFile(file.getParent(),"theme-",".tmp");
        try {
            try(var stream=new DeflaterOutputStream(Files.newOutputStream(temp))){stream.write(GSON.toJson(json).getBytes(StandardCharsets.UTF_8));}
            try{Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(temp,file,StandardCopyOption.REPLACE_EXISTING);}
        }finally{Files.deleteIfExists(temp);}
    }
    private static void apply() {
        UiShapes.PANEL=color("selector.basic");UiShapes.TEXT=color("selector.text");UiShapes.MUTED=color("selector.inactiveText");
        UiShapes.VISUAL=color("selector.visualModules");
        UiShapes.HEADER_TEXT=color("selector.headerText");UiShapes.PREMIUM=color("selector.premiumText");
        UiShapes.SLIDER=color("selector.slider");UiShapes.SLIDER_CIRCLE=color("selector.sliderCircle");UiShapes.SLIDER_WINDOW=color("selector.sliderWindow");
        UiShapes.SWITCH=color("selector.switch");UiShapes.INACTIVE_SWITCH=color("selector.inactiveSwitch");UiShapes.ACTIVE=color("selector.button");UiShapes.INACTIVE=color("selector.inactiveButton");
        UiShapes.OUTLINE=color("selector.outline");UiShapes.DIVIDER=color("selector.separator");UiShapes.SCROLL=color("selector.scrollBar");
        UiShapes.FIELD=color("selector.field");UiShapes.INACTIVE_FIELD=color("selector.inactiveField");UiShapes.ACCENT=color("selector.logo");
        UiShapes.LOGO_TEXT=color("selector.textInLogo");UiShapes.TOOLTIP_TEXT=color("selector.textInTooltips");UiShapes.WINDOW=color("selector.windowBackground");UiShapes.WINDOW_TEXT=color("selector.windowText");
    }
    private static void log(String message,Exception e){org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn(message,e);}
    private Themes(){}
}
