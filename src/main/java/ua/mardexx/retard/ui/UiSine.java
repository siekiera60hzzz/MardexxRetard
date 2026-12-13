package ua.mardexx.retard.ui;

import net.minecraft.util.Util;

/** Original jN/jl: reverse time on dismissal, retaining phase when direction changes. */
final class UiSine {
    private final int duration;
    private long updated;
    private float phase;
    private boolean showing;
    UiSine(int duration){this.duration=duration;}
    float value(boolean show) {
        long now=Util.getMillis();
        if(updated!=0)phase=Math.clamp(phase+(showing?1:-1)*(now-updated)/(float)duration,0,1);
        updated=now;showing=show;
        return (float)Math.sin(phase*Math.PI/2);
    }
}
