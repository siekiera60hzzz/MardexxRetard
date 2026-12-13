package ua.mardexx.retard.player;

import net.minecraft.network.protocol.Packet;

final class FakeLagPacketEvent {
    private final Packet<?> packet;
    private final boolean send;
    private boolean cancelled;
    FakeLagPacketEvent(Packet<?> packet,boolean send){this.packet=packet;this.send=send;}
    Packet<?> getPacket(){return packet;}
    boolean isSend(){return send;}
    void setCancelled(boolean value){cancelled=value;}
    boolean cancelled(){return cancelled;}
}
