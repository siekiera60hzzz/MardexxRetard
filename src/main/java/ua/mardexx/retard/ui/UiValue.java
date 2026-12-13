package ua.mardexx.retard.ui;

import net.minecraft.util.Util;

/** The source jA scalar animation uses a quadratic ease-out over a fixed interval. */
final class UiValue {
    private final int duration;
    private float from,target;
    private long started;
    UiValue(float initial,int duration) {from=target=initial;this.duration=duration;}
    void reset(float value) {from=target=value;started=0;}
    float value(float next) {
        long now=Util.getMillis();
        float t=Math.clamp((now-started)/(float)duration,0,1);
        float current=from+(target-from)*(1-(1-t)*(1-t));
        if(next!=target) {from=current;target=next;started=now;}
        return current;
    }
}
