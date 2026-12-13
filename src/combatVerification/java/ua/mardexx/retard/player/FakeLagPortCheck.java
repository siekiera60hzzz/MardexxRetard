package ua.mardexx.retard.player;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import ua.mardexx.retard.player.ghost.RoundedGhostMesh;

/** Queue boundary and visual geometry regressions without a server connection. */
public final class FakeLagPortCheck {
    public static void main(String[] args)throws Exception {
        var instanceField=FakeLag.class.getDeclaredField("INSTANCE");instanceField.setAccessible(true);
        var instance=instanceField.get(null);
        var packetField=FakeLag.class.getDeclaredField("packets");packetField.setAccessible(true);
        var queue=(List<?>)packetField.get(instance);
        var enqueue=FakeLag.class.getDeclaredMethod("queuePacket",FakeLagPacketEvent.class,Packet.class,int.class);enqueue.setAccessible(true);
        var movement=FakeLag.class.getDeclaredMethod("isMovementStatePacket",Packet.class);movement.setAccessible(true);
        require((boolean)movement.invoke(null,ServerboundClientTickEndPacket.INSTANCE),"Tick-end stays with movement");
        require((boolean)movement.invoke(null,new ServerboundMovePlayerPacket.StatusOnly(true,false)),"Movement packet classification");
        for(int limit:new int[]{5,10,50,200}) {
            queue.clear();
            for(int i=0;i<limit;i++) {
                var event=new FakeLagPacketEvent(ServerboundClientTickEndPacket.INSTANCE,true);
                require(!(boolean)enqueue.invoke(instance,event,event.getPacket(),limit),"Within capacity");
                require(event.cancelled() && queue.size()==i+1,"Queued packet is cancelled exactly once");
            }
            var overflow=new FakeLagPacketEvent(ServerboundClientTickEndPacket.INSTANCE,true);
            require((boolean)enqueue.invoke(instance,overflow,overflow.getPacket(),limit),"Full queue requests flush");
            require(!overflow.cancelled() && queue.size()==limit,"Triggering packet is not lost or queued twice");
        }
        var changedWorld=FakeLag.class.getDeclaredMethod("worldChanged");changedWorld.setAccessible(true);
        changedWorld.invoke(instance);
        require(queue.isEmpty(),"World changes discard stale packets instead of flushing them");
        queue.clear();
        var visibility=new LagGhostVisibility();
        require(visibility.sample(false,false,0)==0,"No ghost before buffering");
        require(visibility.sample(true,false,1)==1,"Ghost appears with first buffered packet");
        require(visibility.sample(false,false,100_000_000L)>0,"Brief queue flush preserves visibility");
        require(visibility.sample(false,false,2_000_000_000L)==0,"Inactive ghost fades away");
        var mesh=ByteBuffer.allocateDirect(RoundedGhostMesh.BYTES).order(ByteOrder.nativeOrder());
        RoundedGhostMesh.write(mesh,.3f,.9f,.3f,.035f);
        require(mesh.remaining()==RoundedGhostMesh.BYTES,"Exact GPU vertex buffer length");
        while(mesh.remaining()>0) {
            float x=mesh.getFloat(),y=mesh.getFloat(),z=mesh.getFloat();
            require(Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(z),"Finite ghost vertices");
            require(Math.abs(x)<=.30001 && Math.abs(y)<=.90001 && Math.abs(z)<=.30001,"Ghost stays inside player bounds");
        }
        System.out.println("FAKELAG_PORT_PASS");
    }
    private static void require(boolean value,String message){if(!value)throw new AssertionError(message);}
}
