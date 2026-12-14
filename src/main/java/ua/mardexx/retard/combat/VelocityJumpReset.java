package ua.mardexx.retard.combat;

/** Jump-reset state machine; preserves incoming velocity packets. */
public final class VelocityJumpReset {
    private boolean needJump;
    private int hurtTicks;
    public void reset(){needJump=false;hurtTicks=0;}
    public void velocity(double vertical){if(vertical>.1){needJump=true;hurtTicks=0;}}
    public boolean update(boolean grounded){
        if(!needJump)return false;
        hurtTicks++;
        // Check grounded before checking the five-tick expiry.
        if(grounded){reset();return true;}
        if(hurtTicks>5)reset();
        return false;
    }
}
