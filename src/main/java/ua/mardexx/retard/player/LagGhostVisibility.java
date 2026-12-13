package ua.mardexx.retard.player;

/** Render-only hysteresis across queue flushes; it never retains or delays a packet. */
final class LagGhostVisibility {
    private static final long HOLD=350_000_000L;
    private static final double FADE=180_000_000D,RISE=90_000_000D;
    private long lastFrame,lastBusy;
    private boolean initialized,seenBuffered;
    private float opacity;
    float sample(boolean buffered,boolean releasing,long now) {
        if(!initialized){initialized=true;lastFrame=now;}
        if(buffered || releasing && seenBuffered) {
            if(!seenBuffered)opacity=1F;
            seenBuffered=true;lastBusy=now;
        }
        if(seenBuffered) {
            long until=lastBusy+HOLD;
            if(now<=until)opacity=Math.min(1F,opacity+(float)(Math.max(0L,now-lastFrame)/RISE));
            else opacity=Math.max(0F,opacity-(float)(Math.max(0L,now-Math.max(lastFrame,until))/FADE));
        }
        lastFrame=now;return opacity;
    }
    void reset(){initialized=false;seenBuffered=false;opacity=0F;lastFrame=lastBusy=0L;}
}
