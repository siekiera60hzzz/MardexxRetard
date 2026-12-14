package ua.mardexx.retard.combat;

/** Weapon-based charge window used with velocity jump reset. */
public final class AuraCooldown {
    public static float threshold(boolean empty,boolean axeOrShovel){return empty?.9f:axeOrShovel?.95f:.93f;}
    public static boolean ready(int elapsed,int minimum,float strength,float threshold){
        return elapsed>=minimum && Float.isFinite(strength) && strength>=threshold;
    }
    private AuraCooldown() {}
}
