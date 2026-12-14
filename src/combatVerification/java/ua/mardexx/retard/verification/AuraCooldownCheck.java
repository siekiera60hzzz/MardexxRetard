package ua.mardexx.retard.verification;

import ua.mardexx.retard.combat.AuraCooldown;

public final class AuraCooldownCheck {
    public static void main(String[] args){
        check(AuraCooldown.ready(6,0,.94f,AuraCooldown.threshold(false,false)),"Charged fast weapon is not held for ten ticks");
        check(!AuraCooldown.ready(20,0,.92f,AuraCooldown.threshold(false,false)),"Uncharged sword waits");
        check(!AuraCooldown.ready(20,0,.94f,AuraCooldown.threshold(false,true)),"Axe uses higher charge threshold");
        check(AuraCooldown.ready(6,0,.95f,AuraCooldown.threshold(false,true)),"Axe charge boundary");
        check(AuraCooldown.ready(3,0,.9f,AuraCooldown.threshold(true,false)),"Empty hand boundary");
        check(!AuraCooldown.ready(9,10,1,.9f),"Other velocity modes retain minimum interval");
        check(!AuraCooldown.ready(10,0,Float.NaN,.93f),"Non-finite charge rejected");
        System.out.println("AURA_COOLDOWN_PASS 7 weapon, interval and charge cases");
    }
    private static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
}
