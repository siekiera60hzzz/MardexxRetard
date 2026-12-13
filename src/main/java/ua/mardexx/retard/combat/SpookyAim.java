package ua.mardexx.retard.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi;
import ua.mardexx.retard.combat.spooky.source.Source7067;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** The reference pg solver, with an explicit boundary to the current Minecraft world. */
final class SpookyAim {
    private Source7067 solver;
    private final SpookyApi.Context context=new SpookyApi.Context();
    void configure(Minecraft mc,AttackAura.Options options,int sinceHit,int minimumTicks,Rotation previous) {
        var camera=camera(mc);var base=previous==null?camera:previous;
        context.minecraft=mc;context.criticals=options.crits.enabled();context.throughWalls=options.walls.enabled();
        context.accurateCriticals=options.accuracy.enabled();
        context.sinceAttack=sinceHit;context.minimumAttackTicks=minimumTicks;
        context.cameraYaw=camera.yaw();context.cameraPitch=camera.pitch();
        context.previousYaw=base.yaw();context.previousPitch=base.pitch();
        SpookyApi.configure(context);
        if(solver==null)solver=new Source7067();
    }
    Vec3 point(LivingEntity target,double range) {
        return solver.m_while(SpookyApi.uy.p(),SpookyApi.target(target),(float)range).modern();
    }
    Rotation rotate(LivingEntity target,double range,boolean attacking,Rotation previous) {
        if(attacking)return previous;
        var result=solver.m_super(SpookyApi.uy.p(),SpookyApi.target(target),false,(float)range,
                previous==null?null:SpookyApi.angles(previous.yaw(),previous.pitch()));
        return new Rotation(result.m_protected(),result.m_super());
    }
    void onHit(LivingEntity target,double range) {solver.m_super(SpookyApi.uy.p(),SpookyApi.target(target),(float)range);}
    void reset() {
        if(solver!=null && context.minecraft!=null && context.minecraft.player!=null)solver.m_super(SpookyApi.uy.p(),0f);
    }
}
