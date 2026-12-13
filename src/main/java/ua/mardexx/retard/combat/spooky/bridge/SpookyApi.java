package ua.mardexx.retard.combat.spooky.bridge;

import java.util.*;
import java.util.function.Predicate;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Typed 1.21.11 boundary for the recovered Spooky mathematics. No legacy game classes or native methods are used. */
public final class SpookyApi {
    public static final class Context {
        public Minecraft minecraft;
        public boolean criticals,accurateCriticals,throughWalls;
        public int sinceAttack,minimumAttackTicks=10;
        public float cameraYaw,cameraPitch,previousYaw,previousPitch;
    }
    private static Context context=new Context();
    private static final uy CLIENT=new uy();
    private static final IdentityHashMap<Entity,OWw> ENTITIES=new IdentityHashMap<>();
    private static ClientLevel previousWorld;
    public static void configure(Context value) {
        context=value;
        var mc=value.minecraft;
        if(mc.level!=previousWorld){ENTITIES.clear();previousWorld=mc.level;}
        CLIENT.f_while[21]=new uF(mc.options.sensitivity().get());
        CLIENT.f_while[52]=new wf();
        CLIENT.f_while[53]=mc.level==null?null:new OLm(mc.level);
        if(mc.player!=null) {
            var self=(yY)ENTITIES.computeIfAbsent(mc.player,yY::new);
            self.f_double[29]=(float)mc.player.fallDistance;
            CLIENT.f_while[54]=self;
        } else CLIENT.f_while[54]=null;
    }
    public static ORn target(LivingEntity entity) {return (ORn)wrap(entity);}
    public static cg angles(float yaw,float pitch) {return new cg(yaw,pitch);}
    private static OWw wrap(Entity entity) {
        return ENTITIES.computeIfAbsent(entity,e->e instanceof LivingEntity?new ORn(e):new OWw(e));
    }
    public static class OOjo {
        public static final OOjo f_super=new OOjo(0,0,0);
        public final double f_while,f_static,f_try;
        public OOjo(double x,double y,double z){f_while=x;f_static=y;f_try=z;}
        public OOjo(Vec3 point){this(point.x,point.y,point.z);}
        public Vec3 modern(){return new Vec3(f_while,f_static,f_try);}
        public OOjo m_super(double scale){return new OOjo(f_while*scale,f_static*scale,f_try*scale);}
        public OOjo m_static(double x,double y,double z){return new OOjo(f_while+x,f_static+y,f_try+z);}
        public OOjo m_long(OOjo point){return m_static(point.f_while,point.f_static,point.f_try);}
        public OOjo m_try(OOjo point){return m_static(-point.f_while,-point.f_static,-point.f_try);}
        public double m_double(){return f_while*f_while+f_static*f_static+f_try*f_try;}
        public double m_while(OOjo point){return f_while*point.f_while+f_static*point.f_static+f_try*point.f_try;}
        public float m_interface(OOjo point){float x=(float)(point.f_while-f_while),y=(float)(point.f_static-f_static),z=(float)(point.f_try-f_try);return x*x+y*y+z*z;}
        public double m_transient(OOjo point){return Math.sqrt(m_try(point).m_double());}
    }
    public static class OOCI {
        public final double f_super,f_while,f_static,f_try,f_long,f_transient;
        public OOCI(double x0,double y0,double z0,double x1,double y1,double z1){f_super=x0;f_while=y0;f_static=z0;f_try=x1;f_long=y1;f_transient=z1;}
        public OOCI(OOjo from,OOjo to){this(Math.min(from.f_while,to.f_while),Math.min(from.f_static,to.f_static),Math.min(from.f_try,to.f_try),Math.max(from.f_while,to.f_while),Math.max(from.f_static,to.f_static),Math.max(from.f_try,to.f_try));}
        public OOCI(AABB box){this(box.minX,box.minY,box.minZ,box.maxX,box.maxY,box.maxZ);}
        public AABB modern(){return new AABB(f_super,f_while,f_static,f_try,f_long,f_transient);}
        public OOCI m_super(double amount){return new OOCI(modern().inflate(amount));}
        public OOCI m_while(OOjo delta){return new OOCI(modern().expandTowards(delta.modern()));}
        public OOCI m_try(double x,double y,double z){return new OOCI(modern().move(x,y,z));}
        public boolean m_try(OOjo point){return modern().contains(point.modern());}
        public Optional<OOjo> m_while(OOjo from,OOjo to){return modern().clip(from.modern(),to.modern()).map(OOjo::new);}
        public OOjo m_transient(){return new OOjo((f_super+f_try)*.5,(f_while+f_long)*.5,(f_static+f_transient)*.5);}
        public double m_while(){return f_try-f_super;}
        public double m_try(){return f_transient-f_static;}
    }
    public static class OOCS {
        final BlockPos position;
        public OOCS(double x,double y,double z){position=BlockPos.containing(x,y,z);}
        public OOCS(int x,int y,int z){position=new BlockPos(x,y,z);}
        private OOCS(BlockPos position){this.position=position;}
        public int m_synchronized(){return position.getX();}
        public int m_boolean(){return position.getY();}
        public int m_else(){return position.getZ();}
        public OOCS m_static(int x,int y,int z){return new OOCS(position.offset(x,y,z));}
    }
    public static class OWw {
        protected final Entity entity;
        public OWw(Entity entity){this.entity=entity;}
        public OOCI Of(){return new OOCI(entity.getBoundingBox());}
        public float UK(){return entity.getPickRadius();}
        public boolean UT(){return entity.isPickable();}
        public boolean m_continue(){return entity.isSpectator();}
    }
    public static class ORn extends OWw {
        public ORn(Entity entity){super(entity);}
        public OOjo PI(){return new OOjo(entity.getDeltaMovement());}
        public int PS(){return entity.getId();}
        public OOjo m_this(float partial){return new OOjo(entity.getEyePosition(partial));}
    }
    public static class yY extends ORn {
        public final Object[] f_double=new Object[30];
        public yY(Entity entity){super(entity);}
        private net.minecraft.client.player.LocalPlayer player(){return (net.minecraft.client.player.LocalPlayer)entity;}
        public boolean PW(){return player().isInWater();}
        public boolean Pf(){return player().isSwimming();}
        public boolean Up(){return player().isInLava();}
        public boolean UQ(){return player().isPassenger();}
        public boolean h_(){return player().onClimbable();}
        public double UC(){return entity.getX();}
        public double Us(){return entity.getY();}
        public double Pq(){return entity.getZ();}
        public OOCS Uw(){return new OOCS(entity.blockPosition());}
        public boolean m_static(ONm effect){return player().hasEffect(effect.effect);}
        public OOjo m_long(float yaw,float pitch){
            float p=pitch*.017453292F,y=-yaw*.017453292F;
            return new OOjo(OOCJ.m_super(y)*OOCJ.m_while(p),-OOCJ.m_super(p),OOCJ.m_while(y)*OOCJ.m_while(p));
        }
    }
    public static class uy {
        public final Object[] f_while=new Object[55];
        public static uy p(){return CLIENT;}
    }
    public static class uF {public final double f_super;public uF(double sensitivity){f_super=sensitivity;}}
    public static class wf {public int m_class(){return context.sinceAttack;}}
    public static class OObC {protected final ClientLevel level;public OObC(ClientLevel level){this.level=level;}}
    public static class OLm extends OObC {
        public OLm(ClientLevel level){super(level);}
        public boolean a_(OWw player,OOCI box){return level.noCollision(player.entity,box.modern());}
        public FS m_while(OOCS position){return new FS(level.getBlockState(position.position));}
        public List<OWw> m_while(OWw except,OOCI box,Predicate<OWw> filter){return level.getEntities(except.entity,box.modern(),entity->filter.test(wrap(entity))).stream().map(SpookyApi::wrap).toList();}
        public OOCe m_super(OOCr ray){
            var result=ua.mardexx.retard.combat.AuraWalls.clip(context.minecraft,ray.from.modern(),ray.to.modern(),ClipContext.Block.COLLIDER);
            return new OOCe(result);
        }
    }
    public static class FS {
        private final BlockState state;
        public FS(BlockState state){this.state=state;}
        public boolean m_double(){return state.isAir();}
        public boolean m_super(FW block){return state.is(block.block);}
        public OOjp m_this(OObC world,OOCS position){return new OOjp(state.getCollisionShape(world.level,position.position).isEmpty());}
    }
    public static class FW {final Block block;FW(Block block){this.block=block;}}
    public static class Fk {public static final FW w=new FW(Blocks.COBWEB);}
    public static class OOjp {final boolean empty;OOjp(boolean empty){this.empty=empty;}public boolean m_while(){return empty;}}
    public static class ONm {final Holder<MobEffect> effect;ONm(Holder<MobEffect> effect){this.effect=effect;}}
    public static class ONj {
        public static final ONm f_package=new ONm(MobEffects.LEVITATION),f_strictfp=new ONm(MobEffects.BLINDNESS),f_void=new ONm(MobEffects.SLOW_FALLING);
    }
    public enum OOCN {NONE}
    public enum OOCQ {COLLIDER}
    public enum OOCh {MISS,BLOCK,ENTITY}
    public static class OOCr {
        final OOjo from,to;final OWw entity;
        public OOCr(OOjo from,OOjo to,OOCQ shape,OOCN fluid,OWw entity){this.from=from;this.to=to;this.entity=entity;}
    }
    public static class OOCw {
        final HitResult hit;
        public OOCw(HitResult hit){this.hit=hit;}
        public OOjo m_long(){return new OOjo(hit.getLocation());}
        public OOCh m_static(){return switch(hit.getType()){case MISS->OOCh.MISS;case BLOCK->OOCh.BLOCK;case ENTITY->OOCh.ENTITY;};}
    }
    public static class OOCe extends OOCw {public OOCe(HitResult result){super(result);}}
    public static class cg {
        private final float yaw,pitch;private boolean normalize,returnMotion;
        public cg(float yaw,float pitch){this.yaw=yaw;this.pitch=pitch;}
        private float quantize(float anchor,float value){double f=((uF)CLIENT.f_while[21]).f_super*.6000000238418579D+.20000000298023224D;double step=f*f*f*8*.15D;return value-(float)((value-anchor)%step);}
        public float m_protected(){return normalize?quantize(context.previousYaw,yaw):yaw;}
        public float m_super(){return normalize?quantize(context.previousPitch,pitch):pitch;}
        public cg m_interface(){var result=new cg(yaw,Mth.clamp(pitch,-90,90));result.normalize=normalize;result.returnMotion=returnMotion;return result;}
        public cg m_static(boolean enabled){normalize=enabled;return this;}
        public cg m_super(boolean enabled){returnMotion=enabled;return this;}
    }
    public static class cW {
        public static cg m_super(){return new cg(context.cameraYaw,context.cameraPitch);}
        public static cg m_while(){return new cg(context.previousYaw,context.previousPitch);}
        public static cg m_super(OOjo point){
            var eye=context.minecraft.player.getEyePosition();double x=point.f_while-eye.x,y=point.f_static-eye.y,z=point.f_try-eye.z;
            return new cg(Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(z,x))-90),-(float)Math.toDegrees(Math.atan2(y,Math.hypot(x,z))));
        }
    }
    public static abstract class pj {
        public abstract cg m_super(uy client,ORn target,boolean attacking,float range);
        public abstract OOjo m_while(uy client,ORn target,float range);
        public cg m_super(uy client,ORn target,boolean attacking,float range,cg previous){return m_super(client,target,attacking,range);}
        public cg m_super(uy client,float range){return cW.m_super();}
        public void m_super(uy client,ORn target,float range){}
        public boolean m_super(){return false;}
        public boolean m_while(){return false;}
    }
    public static class BooleanSetting {final BooleanSupplier read;BooleanSetting(BooleanSupplier read){this.read=read;}public Object m_continue(){return read.getAsBoolean();}}
    public static class AttackAura {
        public BooleanSetting m_char(){return new BooleanSetting(()->context.criticals);}
        public BooleanSetting m_import(){return new BooleanSetting(()->context.throughWalls);}
        public int m_short(){return context.minimumAttackTicks;}
        public static boolean m_public(){return context.criticals && context.accurateCriticals;}
    }
    public static class ModuleManager {public AttackAura Op(){return new AttackAura();}}
    public static class Mardexx {public static ModuleManager m_super(){return new ModuleManager();}}
    public static class OOCJ {
        private static final float[] SIN=new float[65536];
        static {for(int i=0;i<SIN.length;i++)SIN[i]=(float)Math.sin(i*Math.PI*2/65536);}
        public static float m_super(float radians){return SIN[(int)(radians*10430.378F)&65535];}
        public static float m_while(float radians){return SIN[(int)(radians*10430.378F+16384)&65535];}
        public static float m_static(float value){return (float)Math.sqrt(value);}
        public static float m_double(float value){return Mth.wrapDegrees(value);}
        public static float m_super(float value,float minimum,float maximum){return Math.min(Math.max(value,minimum),maximum);}
        public static double m_super(double value,double minimum,double maximum){return Math.min(Math.max(value,minimum),maximum);}
        public static float m_const(float alpha,float from,float to){return from+alpha*(to-from);}
        public static double m_try(double alpha,double from,double to){return from+alpha*(to-from);}
    }
    private SpookyApi() {}
}
