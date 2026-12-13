package ua.mardexx.retard.ui;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.*;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

final class UiState {
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("mardexx-ui.json");
    private static JsonObject state=new JsonObject();
    static {
        if(Files.isRegularFile(FILE)) {
            try(var reader=Files.newBufferedReader(FILE)) { state=JsonParser.parseReader(reader).getAsJsonObject(); }
            catch(IOException|RuntimeException ex) { LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not read interface layout",ex); }
        }
    }
    static float read(String id,String axis,float fallback) {
        try {
            if(!(state.get(id) instanceof JsonObject row) || !row.has(axis)) return fallback;
            float value=row.get(axis).getAsFloat();
            return Float.isFinite(value)?value:fallback;
        } catch(RuntimeException ex) {return fallback;}
    }
    static void put(String id,float x,float y) {
        var row=new JsonObject();
        row.addProperty("x",x);row.addProperty("y",y);
        state.add(id,row);
    }
    static void remove(String id) {state.remove(id);save();}
    static boolean flag(String id) {
        try {return state.has(id) && state.get(id).getAsBoolean();}
        catch(RuntimeException ex) {return false;}
    }
    static void flag(String id,boolean value) {state.addProperty(id,value);save();}
    static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Path temp=Files.createTempFile(FILE.getParent(),"mardexx-ui-",".tmp");
            try {
                Files.writeString(temp,new GsonBuilder().setPrettyPrinting().create().toJson(state));
                try {Files.move(temp,FILE,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
                catch(AtomicMoveNotSupportedException ex) {Files.move(temp,FILE,StandardCopyOption.REPLACE_EXISTING);}
            } finally {Files.deleteIfExists(temp);}
        } catch(IOException ex) {LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not save interface layout",ex);}
    }
    private UiState() {}
}
