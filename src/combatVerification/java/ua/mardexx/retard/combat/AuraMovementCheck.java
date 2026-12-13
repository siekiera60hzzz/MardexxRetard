package ua.mardexx.retard.combat;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;

/** Pure regression checks; no game window or server connection is needed. */
public final class AuraMovementCheck {
    public static void main(String[] args) {
        CombatPacketPhase.beginTick();
        require(CombatPacketPhase.canAttack(),"Attack phase begins before movement");
        CombatPacketPhase.movementSent();
        require(!CombatPacketPhase.canAttack(),"Automatic attacks wait after any movement packet");
        CombatPacketPhase.movementSent();
        require(!CombatPacketPhase.canAttack(),"Duplicate movement does not reopen attack phase");
        CombatPacketPhase.beginTick();
        require(CombatPacketPhase.canAttack(),"Next client tick reopens attack phase");
        int checks=0;
        for(int bits=0;bits<128;bits++) {
            Input input=new Input((bits&1)!=0,(bits&2)!=0,(bits&4)!=0,(bits&8)!=0,
                    (bits&16)!=0,(bits&32)!=0,(bits&64)!=0);
            var suppressed=AuraMovement.withoutForward(input);
            require(!suppressed.forward() && suppressed.backward()==input.backward(),"Forward suppression");
            require(suppressed.left()==input.left() && suppressed.right()==input.right(),"Strafe preservation");
            flags(input,suppressed);
            var vector=AuraMovement.vector(suppressed);
            // WTap must renormalize a diagonal to a full sideways key impulse.
            if(!suppressed.backward() && suppressed.left()!=suppressed.right())
                require(Math.abs(vector.x)==1 && vector.y==0,"WTap sideways normalization");
            for(int yaw=-540;yaw<=540;yaw+=15) {
                for(int target=-180;target<180;target+=15) {
                    var directed=AuraMovement.toward(input,yaw,target);
                    flags(input,directed);
                    var move=AuraMovement.vector(directed);
                    float actual=yaw+(float)Math.toDegrees(Math.atan2(-move.x,move.y));
                    require(Math.abs(Mth.wrapDegrees(actual-target))<=22.501f,"Nearest keyboard direction");
                    require(!(directed.forward() && directed.backward()) && !(directed.left() && directed.right()),"Conflicting directions");
                    var corrected=AuraMovement.correct(input,yaw,target,0,"Free",false,false);
                    flags(input,corrected);
                    if(AuraMovement.vector(input).lengthSquared()==0)
                        require(corrected.equals(input),"Free correction preserves stationary input");
                    require(AuraMovement.correct(input,yaw,target,0,"Focused",false,false).equals(input),"Focused input");
                    require(AuraMovement.correct(input,yaw,target,0,"Free",false,true).equals(input),"Gliding input");
                    checks++;
                }
            }
        }
        System.out.println("AURA_MOVEMENT_PASS cases="+checks);
    }
    private static void flags(Input before,Input after) {
        require(before.jump()==after.jump() && before.shift()==after.shift() && before.sprint()==after.sprint(),"Action key preservation");
    }
    private static void require(boolean value,String message) {
        if(!value)throw new AssertionError(message);
    }
}
