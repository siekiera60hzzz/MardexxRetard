package ua.mardexx.retard.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import ua.mardexx.retard.Modules;

/** HitSound settings and sound selection ported from MotiveWare. */
public final class HitSound {
    private static final Modules.Entry MODULE=Modules.implement("HitSound");
    private static final Modules.Option SOUND=MODULE.choice("sound","Sound","1","1","2","3","4","5","6","7");
    private static final Modules.Option VOLUME=MODULE.number("volume","Volume",60,1,100,1);
    private static final Modules.Option PITCH=MODULE.number("pitch","Pitch",1,.5,2,.05);
    private static final String[] NAMES={"uwu","pew","messenger","imposter","winxp","bell","nwm1"};
    private static final SoundEvent[] SOUNDS=new SoundEvent[NAMES.length];
    public static void init() {
        for(int i=0;i<NAMES.length;i++) {
            var id=Identifier.fromNamespaceAndPath("mardexx",NAMES[i]);
            SOUNDS[i]=Registry.register(BuiltInRegistries.SOUND_EVENT,id,SoundEvent.createVariableRangeEvent(id));
        }
    }
    public static void onAttack(Entity target) {
        var mc=Minecraft.getInstance();
        if(!MODULE.enabled() || !(target instanceof LivingEntity) || mc.player==null || mc.level==null || mc.getCameraEntity()==null)return;
        int index=Integer.parseInt(SOUND.value())-1;
        mc.level.playLocalSound(mc.getCameraEntity().blockPosition(),SOUNDS[index],SoundSource.PLAYERS,
                (float)VOLUME.number()/100f,(float)PITCH.number(),false);
    }
    private HitSound() {}
}
