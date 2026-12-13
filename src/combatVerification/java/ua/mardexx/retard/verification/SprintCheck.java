package ua.mardexx.retard.verification;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class SprintCheck {
    private static int tick,stage,at;
    private static boolean started;
    private static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("Sprint"),"settings")).get(key);}
    private static void on(String key,boolean value)throws Exception{var o=option(key);if(o.enabled()!=value)o.next(1);}
    private static void advance(){stage++;at=tick;}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;if(tick>250)throw new AssertionError("Sprint timeout "+stage);
        if(stage==0){
            enabled(false);check(Modules.get("Sprint").implemented(),"Sprint is registered in Movement and supports module binds");
            on("keepSprint",false);on("ignoreHunger",false);on("ignoreItemSlowness",false);
            if(!Modules.get("Sprint").enabled())Modules.get("Sprint").toggle();
            mc.options.keySprint.setDown(false);mc.options.keyUp.setDown(true);mc.player.setYRot(90);advance();
        }else if(stage==1 && tick-at>=8){
            check(mc.player.isSprinting(),"Forward movement automatically starts sprint without holding Control");
            mc.options.keyUp.setDown(false);advance();
        }else if(stage==2 && tick-at>=4){
            check(!mc.player.isSprinting(),"Releasing forward stops sprint through ordinary movement checks");
            Modules.get("Sprint").toggle();mc.options.keyUp.setDown(true);advance();
        }else if(stage==3 && tick-at>=8){
            check(!mc.player.isSprinting(),"Disabled Sprint does not force sprint input");mc.options.keyUp.setDown(false);
            Modules.get("Sprint").toggle();on("keepSprint",true);mc.player.setSprinting(true);mc.player.setDeltaMovement(.2,0,.3);
            var dummy=net.minecraft.world.entity.EntityType.PIG.create(mc.level,net.minecraft.world.entity.EntitySpawnReason.COMMAND);
            dummy.setPos(mc.player.position().add(0,0,1));mc.player.causeExtraKnockback(dummy,1,Vec3.ZERO);
            check(mc.player.isSprinting() && mc.player.getDeltaMovement().distanceTo(new Vec3(.2,0,.3))<1e-8,"KeepSprint preserves sprint and horizontal velocity on attack knockback");
            on("keepSprint",false);mc.player.setSprinting(true);mc.player.setDeltaMovement(.2,0,.3);mc.player.causeExtraKnockback(dummy,1,Vec3.ZERO);
            check(!mc.player.isSprinting() && mc.player.getDeltaMovement().distanceTo(new Vec3(.12,0,.18))<1e-8,"Default attack behavior still resets sprint and multiplies speed by 0.6");
            mc.player.setDeltaMovement(Vec3.ZERO);Modules.get("Sprint").toggle();System.out.println("SPRINT_MODULE_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        return false;
    }
    private SprintCheck(){}
}
