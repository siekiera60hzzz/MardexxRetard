package ua.mardexx.retard.ui;

import net.minecraft.util.Util;

final class UiAnimation {
    private float from,to;
    private long started;
    private final boolean sine;
    private final int duration;
    private final boolean decelerating;
    UiAnimation(boolean initial,boolean sine) {this(initial,sine,300);}
    UiAnimation(boolean initial,boolean sine,int duration) {this(initial,sine,duration,false);}
    private UiAnimation(boolean initial,boolean sine,int duration,boolean decelerating) {
        from=to=initial?1:0;this.sine=sine;this.duration=duration;this.decelerating=decelerating;
    }
    static UiAnimation out(boolean initial,int duration) {return new UiAnimation(initial,false,duration,true);}
    float value(boolean enabled) {
        float target=enabled?1:0;
        long now=Util.getMillis();
        float current=at(now);
        if(to!=target) {from=current;to=target;started=now;}
        return current;
    }
    private float at(long now) {
        float t=Math.clamp((now-started)/(float)duration,0,1);
        float eased=decelerating?1-(1-t)*(1-t):sine?(float)Math.sin(t*Math.PI/2):
                t<.5f?2*t*t:1-(float)Math.pow(-2*t+2,2)/2;
        return from+(to-from)*eased;
    }
    boolean finished(boolean enabled) {return to==(enabled?1:0) && Util.getMillis()-started>=duration;}
    static int blend(int a,int b,float amount) {
        int color=0;
        for(int shift=0;shift<=24;shift+=8)
            color|=Math.round(((a>>>shift)&255)*(1-amount)+((b>>>shift)&255)*amount)<<shift;
        return color;
    }
    static int alpha(int color,float amount) {
        return (Math.round((color>>>24)*amount)<<24)|(color&0xffffff);
    }
}
