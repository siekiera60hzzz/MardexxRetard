package ua.mardexx.retard.combat;

/** Local tick ordering: automatic interactions precede the tick's first movement packet. */
public final class CombatPacketPhase {
    private static volatile boolean movementSent;
    public static void beginTick() {movementSent=false;}
    public static void movementSent() {movementSent=true;}
    static boolean canAttack() {return !movementSent;}
    private CombatPacketPhase() {}
}
