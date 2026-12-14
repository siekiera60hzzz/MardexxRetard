package ua.mardexx.retard.misc;

import com.google.gson.GsonBuilder;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import ua.mardexx.retard.Modules;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** Native RPC runs away from the render thread; only an immutable activity snapshot crosses threads. */
public final class DiscordActivity {
    private static final Modules.Entry MODULE=Modules.implement("DiscordActivity");
    private static final ScheduledExecutorService WORKER=Executors.newSingleThreadScheduledExecutor(task->{
        Thread thread=new Thread(task,"mardexx-discord-rpc");thread.setDaemon(true);return thread;
    });
    private record Snapshot(boolean enabled,String state) {}
    private static volatile Snapshot snapshot=new Snapshot(false,"Main menu");
    private static DiscordNative nativeRpc;
    private static final DiscordNative.Handlers handlers=new DiscordNative.Handlers();
    private static boolean running,warned;
    private static boolean connected;
    private static long lastPublishedNanos;
    private static final long REFRESH_NANOS=TimeUnit.SECONDS.toNanos(15);
    private static Settings settings;
    private static final long startedAt=System.currentTimeMillis()/1000;
    private static String lastState="";
    private static Path configPath;

    public static final class Settings {
        public String applicationId="1581788762470355096";
        public String largeImageKey="logo";
        public String details="MardexxRetard | Minecraft 1.21.11";
    }

    public static void init() {
        var log=org.slf4j.LoggerFactory.getLogger("MardexxRetard");
        handlers.ready=user->{connected=true;lastState="";lastPublishedNanos=0;log.info("Discord RPC connected");};
        handlers.disconnected=(code,message)->{connected=false;lastState="";lastPublishedNanos=0;log.warn("Discord RPC disconnected ({}): {}",code,message);};
        handlers.errored=(code,message)->log.warn("Discord RPC error ({}): {}",code,message);
        configPath=FabricLoader.getInstance().getConfigDir().resolve("mardexx-discord-rpc.json");
        ClientTickEvents.END_CLIENT_TICK.register(mc->{
            String state;
            if(mc.level!=null) {
                var server=mc.getCurrentServer();
                state=mc.hasSingleplayerServer()?"Playing singleplayer":server==null?"Playing multiplayer":"Playing on "+server.ip;
                if(mc.isPaused())state+=" • Paused";
            } else if(mc.screen instanceof net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen) {
                state="Browsing servers";
            } else if(mc.screen instanceof net.minecraft.client.gui.screens.worldselection.SelectWorldScreen) {
                state="Choosing a world";
            } else if(mc.screen instanceof net.minecraft.client.gui.screens.ConnectScreen) {
                state="Connecting to a server";
            } else state="Main menu";
            snapshot=new Snapshot(MODULE.enabled(),state);
        });
        WORKER.scheduleWithFixedDelay(DiscordActivity::update,0,2,TimeUnit.SECONDS);
        ClientLifecycleEvents.CLIENT_STOPPING.register(mc->{
            snapshot=new Snapshot(false,"Main menu");
            WORKER.execute(DiscordActivity::stop);
            WORKER.shutdown();
            try{WORKER.awaitTermination(1500,TimeUnit.MILLISECONDS);}catch(InterruptedException e){Thread.currentThread().interrupt();}
        });
    }

    private static Settings readSettings()throws java.io.IOException {
        var gson=new GsonBuilder().setPrettyPrinting().create();
        if(!Files.exists(configPath)) {
            var value=new Settings();Files.createDirectories(configPath.getParent());
            Files.writeString(configPath,gson.toJson(value));return value;
        }
        var value=gson.fromJson(Files.readString(configPath),Settings.class);
        return value==null?new Settings():value;
    }

    private static void update() {
        try {
            if(settings==null)settings=readSettings();
            var current=snapshot;
            if(!current.enabled()){stop();return;}
            if(!running) {
                settings=readSettings();
                if(settings.applicationId==null || !settings.applicationId.matches("[0-9]{17,20}")) {
                    if(!warned){warned=true;org.slf4j.LoggerFactory.getLogger("MardexxRetard").info("Set your public Discord Application ID in {}",configPath);}
                    return;
                }
                if(nativeRpc==null)nativeRpc=DiscordNative.load();
                handlers.write();nativeRpc.Discord_Initialize(settings.applicationId,handlers,0,null);
                running=true;connected=false;lastState="";lastPublishedNanos=0;warned=false;
            }
            nativeRpc.Discord_RunCallbacks();
            long now=System.nanoTime();
            if(connected && (!current.state().equals(lastState) || lastPublishedNanos==0 || now-lastPublishedNanos>=REFRESH_NANOS)) {
                var presence=new DiscordNative.Presence();
                presence.details=settings.details;
                presence.state=current.state().length()>120?current.state().substring(0,120):current.state();
                presence.startTimestamp=startedAt;
                presence.largeImageKey=settings.largeImageKey;
                presence.largeImageText="MardexxRetard Client • Minecraft 1.21.11";
                presence.write();nativeRpc.Discord_UpdatePresence(presence);lastState=current.state();lastPublishedNanos=now;
            }
        } catch(Exception | LinkageError failure) {
            stop();
            if(!warned){warned=true;org.slf4j.LoggerFactory.getLogger("MardexxRetard").warn("Discord RPC unavailable: {}",failure.toString());}
        }
    }

    private static void stop() {
        if(!running)return;
        running=false;connected=false;lastState="";lastPublishedNanos=0;
        try{nativeRpc.Discord_ClearPresence();}finally{nativeRpc.Discord_Shutdown();}
    }
    private DiscordActivity() {}
}
