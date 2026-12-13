package ua.mardexx.retard.verification;

import ua.mardexx.retard.misc.DiscordNative;

public final class DiscordNativeCheck {
    public static void main(String[] args)throws Exception {
        var presence=new DiscordNative.Presence();
        var handlers=new DiscordNative.Handlers();
        if(presence.size()!=112 || handlers.size()!=48)throw new AssertionError("Discord RPC 3.4.0 x64 ABI mismatch");
        presence.details="MardexxRetard | Minecraft 1.21.11";
        presence.state="Multiplayer • By Siekiera • MotiveWare";
        presence.startTimestamp=System.currentTimeMillis()/1000;
        presence.write();presence.read();
        if(!presence.state.contains("Siekiera"))throw new AssertionError("Native string round trip");
        if(DiscordNative.load()==null)throw new AssertionError("Bundled DLL load");
        System.out.println("DISCORD_NATIVE_PASS ABI and bundled Windows DLL");
    }
}
