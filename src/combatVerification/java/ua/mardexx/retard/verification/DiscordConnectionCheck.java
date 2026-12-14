package ua.mardexx.retard.verification;

import ua.mardexx.retard.misc.DiscordNative;

/** Live connection diagnostic using the same bundled DLL as the game. */
public final class DiscordConnectionCheck {
    public static void main(String[] args)throws Exception {
        var rpc=DiscordNative.load();
        var handlers=new DiscordNative.Handlers();
        boolean[] ready={false};
        handlers.ready=user->{ready[0]=true;System.out.println("DISCORD_RPC_READY");};
        handlers.disconnected=(code,message)->System.out.println("DISCORD_RPC_DISCONNECTED "+code+" "+message);
        handlers.errored=(code,message)->System.out.println("DISCORD_RPC_ERROR "+code+" "+message);
        handlers.write();
        rpc.Discord_Initialize("1581788762470355096",handlers,0,null);
        try {
            var presence=new DiscordNative.Presence();
            presence.details="MardexxRetard | Minecraft 1.21.11";
            presence.state="Main menu";
            presence.startTimestamp=System.currentTimeMillis()/1000;
            presence.largeImageKey="logo";presence.largeImageText="MardexxRetard Client";
            presence.write();rpc.Discord_UpdatePresence(presence);
            long end=System.nanoTime()+java.util.concurrent.TimeUnit.SECONDS.toNanos(12);
            while(System.nanoTime()<end){rpc.Discord_RunCallbacks();Thread.sleep(100);}
            if(!ready[0])throw new AssertionError("Discord did not confirm the native RPC handshake");
        } finally {rpc.Discord_ClearPresence();rpc.Discord_Shutdown();}
    }
}
