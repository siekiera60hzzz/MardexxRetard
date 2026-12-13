package ua.mardexx.retard.combat;

import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** A short item sequence sharing the ordinary silent movement/render controller. */
public final class ItemUseRotation {
    private static LocalPlayer owner;
    private static Rotation aim;
    private static BooleanSupplier active;
    private static Runnable first,second;
    private static int started,phase;

    public static boolean sequence(Minecraft mc,float yaw,float pitch,BooleanSupplier enabled,Runnable a,Runnable b) {
        if (owner!=null || mc.player==null) return false;
        owner=mc.player;aim=new Rotation(yaw,pitch);active=enabled;first=a;second=b;started=owner.tickCount;phase=0;
        return true;
    }
    static Rotation tick(LocalPlayer player) {
        if (owner!=player || owner==null || !active.getAsBoolean() || !player.isAlive() || player.tickCount-started>8) {
            owner=null;return null;
        }
        return aim;
    }
    static void applied() {
        if (owner==null) return;
        int elapsed=owner.tickCount-started;
        if (phase==0 && elapsed>=2) {phase=1;if (first!=null) first.run();}
        else if (phase==1 && elapsed>=3) {phase=2;if (second!=null) second.run();}
    }
    static void reset(){owner=null;aim=null;first=second=null;active=null;}
    private ItemUseRotation() {}
}
