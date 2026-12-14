package ua.mardexx.retard.misc;

import com.sun.jna.Library;
import com.sun.jna.Callback;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** ABI of Discord's official discord-rpc 3.4.0 Windows x64 DLL. */
public interface DiscordNative extends Library {
    void Discord_Initialize(String applicationId,Handlers handlers,int autoRegister,String steamId);
    void Discord_RunCallbacks();
    void Discord_UpdatePresence(Presence presence);
    void Discord_ClearPresence();
    void Discord_Shutdown();

    static DiscordNative load() throws IOException {
        if(!System.getProperty("os.name","").startsWith("Windows") || Native.POINTER_SIZE!=8)
            throw new IOException("Discord native RPC currently supports Windows x64");
        Path dll=Files.createTempFile("mardexx-discord-rpc-",".dll");
        dll.toFile().deleteOnExit();
        try(var stream=DiscordNative.class.getResourceAsStream("/assets/mardexx/native/windows-x64/discord-rpc.dll")) {
            if(stream==null)throw new IOException("Bundled Discord RPC DLL is missing");
            Files.copy(stream,dll,java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
        return Native.load(dll.toString(),DiscordNative.class,java.util.Map.of(Library.OPTION_STRING_ENCODING,"UTF-8"));
    }

    @Structure.FieldOrder({"ready","disconnected","errored","joinGame","spectateGame","joinRequest"})
    class Handlers extends Structure {
        public ReadyCallback ready;
        public StatusCallback disconnected,errored;
        public Pointer joinGame,spectateGame,joinRequest;
    }
    interface ReadyCallback extends Callback { void invoke(Pointer user); }
    interface StatusCallback extends Callback { void invoke(int code,String message); }

    @Structure.FieldOrder({"state","details","startTimestamp","endTimestamp","largeImageKey","largeImageText",
            "smallImageKey","smallImageText","partyId","partySize","partyMax","matchSecret","joinSecret","spectateSecret","instance"})
    class Presence extends Structure {
        public String state,details;
        public long startTimestamp,endTimestamp;
        public String largeImageKey,largeImageText,smallImageKey,smallImageText,partyId;
        public int partySize,partyMax;
        public String matchSecret,joinSecret,spectateSecret;
        public byte instance;
    }
}
