package ua.mardexx.retard.verification;

import ua.mardexx.retard.combat.VelocityJumpReset;

public final class VelocityJumpResetCheck {
    public static void main(String[] args) {
        var state=new VelocityJumpReset();
        state.velocity(.1);check(!state.update(true),"Threshold is strictly above 0.1");
        state.velocity(.10001);check(state.update(true),"Immediate grounded jump");
        check(!state.update(true),"Only one jump per armed velocity");
        state.velocity(.2);for(int i=0;i<5;i++)check(!state.update(false),"Wait for ground");
        check(state.update(true),"Ground is tested before expiry on sixth update");
        state.velocity(.2);for(int i=0;i<6;i++)check(!state.update(false),"Airborne expiry");
        check(!state.update(true),"Expired request cannot jump on landing");
        state.velocity(.2);state.reset();check(!state.update(true),"Lifecycle reset clears request");
        state.velocity(.2);for(int i=0;i<5;i++)state.update(false);
        state.velocity(.3);for(int i=0;i<5;i++)state.update(false);
        check(state.update(true),"New velocity restarts the counter");
        System.out.println("VELOCITY_JUMP_RESET_PASS threshold, single jump, five-tick window, sixth-update ordering, expiry and lifecycle");
    }
    static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
}
