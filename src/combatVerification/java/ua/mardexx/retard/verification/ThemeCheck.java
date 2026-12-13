package ua.mardexx.retard.verification;

import java.nio.file.*;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.*;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class ThemeCheck {
    private static int tick,stage,at,before;
    private static MardexxScreen screen;
    private static Object editor;
    private static Themes.Theme original;
    private static float scale,x,y;
    private static void advance(){stage++;at=tick;}
    private static void click(float a,float b){click(a,b,0);}
    private static void click(float a,float b,int button){var event=new MouseButtonEvent(a*scale,b*scale,new MouseButtonInfo(button,0));screen.mouseClicked(event,false);screen.mouseReleased(event);}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;if(tick>250)throw new AssertionError("Theme test timeout "+stage);
        if(stage==0) {
            enabled(false);original=Themes.current();
            check(Themes.selectors().size()==24,"All 24 original theme selectors loaded");
            var iconic=Themes.all().stream().filter(t->t.name().equals("Iconic")).findFirst().orElseThrow();
            Themes.select(new Themes.Theme("Iconic","Verification",true,iconic.values()));Themes.init();
            check(!Themes.current().builtin(),"Original selected preset entry determines editability when active Theme.file has stale default flag");
            check(iconic.values().get("selector.logo")==0xffc685ff && iconic.values().get("selector.windowBackground")==0xa7130c19,"Original compressed Iconic theme keeps exact ARGB values");
            var blue=Themes.all().stream().filter(t->t.name().equals("Blue")).findFirst().orElseThrow();
            check(blue.values().get("selector.basic")==-888468452 && blue.values().get("selector.logo")==-8024833,"Russian selector labels in original Blue preset map by name rather than position");
            Themes.select(blue);check((int)get(Class.forName("ua.mardexx.retard.ui.UiShapes"),"PANEL")==-888468452,"Selecting theme updates live GUI palette");
            Themes.setColor("selector.windowText",0x7f123456);check((int)get(Class.forName("ua.mardexx.retard.ui.UiShapes"),"WINDOW_TEXT")==0x7f123456,"HUD text palette preserves transparent ARGB independently of GUI text");
            var exported=Themes.saveAs("QA Roundtrip","Verification");var disk=Themes.read(Themes.directory().resolve("QA Roundtrip.file"));
            check(disk.values().equals(exported.values()) && disk.author().equals("Verification"),"All colors and author roundtrip through original compressed .file structure");
            Themes.init();check(Themes.current().values().equals(exported.values()),"Current edited theme survives reload from disk");
            boolean rejected=false;try{Themes.saveAs("../outside","Verification");}catch(java.io.IOException e){rejected=true;}
            check(rejected,"Theme name cannot escape theme directory");
            Themes.select(iconic);screen=new MardexxScreen();mc.setScreen(screen);
            var settings=(Map<?,?>)get(Modules.get("Interface"),"settings");((Modules.Option)settings.get("openColorEditor")).next(1);
            editor=get(screen,"themeEditor");check((boolean)get(editor,"open"),"Interface button opens actual Theme Editor panel");
            scale=2f/mc.getWindow().getGuiScale();x=(float)get(editor,"x");y=(float)get(editor,"y");advance();
        }else if(stage==1 && tick-at>=10){
            before=Themes.color("selector.basic");click(x+25,y+46);
            check(get(editor,"selector")==null,"Selector label does not open popup outside original circular swatch");
            click(x+104,y+46);
            check("selector.basic".equals(get(editor,"selector")),"Original nine-unit circular swatch opens HSV editor");
            click(x+104,y+46);check(get(editor,"selector")==null,"Second click on same swatch toggles popup closed");click(x+104,y+46);
            float px=(float)get(editor,"px"),py=(float)get(editor,"py");click(px+50,py+25);
            check(Themes.color("selector.basic")!=before,"HSV mouse input changes active theme color");
            int alphaBefore=Themes.color("selector.basic")>>>24;click(px+83,py+40);
            check((Themes.color("selector.basic")>>>24)!=alphaBefore,"Opacity input changes alpha without dropping RGB");
            click(px+86,py+82);check((boolean)get(editor,"picking"),"Original R-icon button enters eyedropper mode");
            screen.keyPressed(new KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE,0,0));
            check(!(boolean)get(editor,"picking") && get(editor,"selector")!=null && (boolean)get(editor,"open"),"Escape cancels eyedropper before dismissing color picker or editor");
            var sample=editor.getClass().getDeclaredMethod("sample",com.mojang.blaze3d.platform.NativeImage.class,float.class,float.class,float.class,float.class,int.class);sample.setAccessible(true);
            try(var pixels=new com.mojang.blaze3d.platform.NativeImage(2,2,false)) {
                pixels.setPixel(0,0,0xff123456);pixels.setPixel(1,0,0xffaabbcc);pixels.setPixel(0,1,0xffabcdef);pixels.setPixel(1,1,0xff654321);
                check((int)sample.invoke(null,pixels,75f,5f,100f,100f,0x77112233)==0x77aabbcc,"Eyedropper maps GUI coordinates to native top-left image pixels and preserves palette alpha");
                check((int)sample.invoke(null,pixels,100f,100f,100f,100f,0x77000000)==0x77654321,"Eyedropper clamps window-edge coordinates to final framebuffer pixel");
            }
            var format=editor.getClass().getDeclaredMethod("formatColor",int.class,boolean.class);format.setAccessible(true);
            var parse=editor.getClass().getDeclaredMethod("parseColor",String.class,int.class);parse.setAccessible(true);
            check(format.invoke(null,0x77123456,true).equals("#12345677") && format.invoke(null,0x77123456,false).equals("#123456"),"Color clipboard format is original RGBA or RGB rather than ARGB");
            check((int)parse.invoke(null,"#12345677",0xff000000)==0x77123456,"Eight-digit RGBA input restores all original channels");
            check((int)parse.invoke(null,"#abcdef",0x77123456)==0x77abcdef,"Six-digit RGB input preserves existing alpha");
            check(parse.invoke(null,"not-a-color",0xff000000)==null,"Invalid clipboard color leaves palette unchanged");
            advance();
        }else if(stage==2 && tick-at>=8){
            screen.mouseScrolled((x+20)*scale,(y+150)*scale,0,-3);advance();
        }else if(stage==3 && tick-at>=8){
            check((float)get(editor,"scroll")>35,"Editor scroll uses interpolated original wheel motion");
            click(x+12,y+30);for(int code:"QA Editor".codePoints().toArray())screen.charTyped(new CharacterEvent(code,0));
            click(x+99,y+30);check(Files.isRegularFile(Themes.directory().resolve("QA Editor.file")),"Original top creation field and button save user-named file through screen input");
            var disk=Themes.read(Themes.directory().resolve("QA Editor.file"));check(disk.values().equals(Themes.current().values()),"Theme created in editor contains edited HSV and alpha values");
            boolean duplicate=false;try{Themes.saveAs("qa editor","Verification");}catch(java.io.IOException e){duplicate=true;}
            check(duplicate,"Duplicate theme names cannot overwrite an existing palette");
            var transfer=Themes.fileTransfer(Themes.current());
            var copiedFiles=(java.util.List<?>)transfer.getTransferData(java.awt.datatransfer.DataFlavor.javaFileListFlavor);
            check(copiedFiles.size()==1 && copiedFiles.getFirst().equals(Themes.directory().resolve("QA Editor.file").toFile()),"Copy theme produces original file-list clipboard representation without changing OS clipboard in fixture");
            check(!transfer.isDataFlavorSupported(java.awt.datatransfer.DataFlavor.stringFlavor),"File copying does not silently copy palette text instead");
            int userIndex=java.util.stream.IntStream.range(0,Themes.all().size()).filter(i->Themes.all().get(i).name().equals("QA Editor")).findFirst().orElseThrow();
            float sx=x+10+userIndex%10*11,sy=y+259+userIndex/10*11;
            click(sx,sy,1);check(get(editor,"contextTheme")!=null,"Right click on saved theme opens original management menu");
            screen.keyPressed(new KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE,0,0));
            check(get(editor,"contextTheme")==null && (boolean)get(editor,"open"),"Escape dismisses context menu before editor");
            click(sx,sy,1);click((float)get(editor,"contextX")+6,(float)get(editor,"contextY")+5);
            check(!Files.exists(Themes.directory().resolve("QA Editor.file")) && !Themes.current().name().equals("QA Editor"),"Delete menu removes selected theme file and selects preceding surviving theme");
            Themes.reload();check(Themes.all().stream().noneMatch(t->t.name().equals("QA Editor")),"Deleted user theme remains absent after theme reload");
            var supplied=Themes.all().stream().filter(t->t.name().equals("500$")).findFirst().orElseThrow();
            var suppliedPath=Themes.directory().resolve("500$.file");byte[] backup=Files.readAllBytes(suppliedPath);
            Themes.delete(supplied);Themes.reload();
            check(Themes.all().stream().noneMatch(t->t.name().equals("500$")),"Supplied editable themes do not reappear from bundled resource after deletion");
            Files.write(suppliedPath,backup);Themes.reload();
            click(x+21,y+259);check(Themes.current().name().equals("Blue"),"Original bottom swatches select preset themes");
            boolean locked=false;try{Themes.delete(Themes.current());}catch(java.io.IOException e){locked=true;}check(locked,"Original locked preset cannot be deleted");
            click(x+104,y+46);check(get(editor,"selector")==null,"Original locked preset cannot edit colors through swatch");
            click(x+10,y+259);click(x+104,y+62);
            check("selector.visualModules".equals(get(editor,"selector")),"Visual module color has its own second-row swatch");
            var alphaMethod=editor.getClass().getDeclaredMethod("alpha");alphaMethod.setAccessible(true);
            check(!(boolean)alphaMethod.invoke(editor),"Visual module selector omits alpha strip as in original");
            screen.keyPressed(new KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE,0,0));
            screen.keyPressed(new KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE,0,0));
            check(!(boolean)get(editor,"open"),"Escape closes editor before closing ClickGUI");
            Themes.select(original);Files.deleteIfExists(Themes.directory().resolve("QA Roundtrip.file"));Files.deleteIfExists(Themes.directory().resolve("QA Editor.file"));Themes.reload();
            mc.setScreen(null);System.out.println("THEME_EDITOR_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        return false;
    }
    private ThemeCheck(){}
}
