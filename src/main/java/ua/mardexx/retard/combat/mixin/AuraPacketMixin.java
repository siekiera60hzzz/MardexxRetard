package ua.mardexx.retard.combat.mixin;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.combat.CombatModules;

@Mixin(Connection.class)
abstract class AuraPacketMixin {
    @Inject(method="send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V",at=@At("HEAD"),cancellable=true)
    private void mardexx$combatPackets(Packet<?> packet,ChannelFutureListener listener,boolean flush,CallbackInfo ci) {
        Connection self = (Connection)(Object)this;
        var mc=net.minecraft.client.Minecraft.getInstance();
        if(mc.getConnection()!=null && mc.getConnection().getConnection()==self && ua.mardexx.retard.player.FakeLag.intercept(packet)){ci.cancel();return;}
        if(CombatModules.interceptOutbound(self,packet,listener,flush)){ci.cancel();return;}
        if(packet instanceof net.minecraft.network.protocol.game.ServerboundMovePlayerPacket && !ua.mardexx.retard.player.FakeLag.replaying())
            ua.mardexx.retard.combat.CombatPacketPhase.movementSent();
    }
    @Inject(method="channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V",at=@At("HEAD"))
    private void mardexx$fakeLagReceive(io.netty.channel.ChannelHandlerContext context,Packet<?> packet,CallbackInfo ci) {
        var mc=net.minecraft.client.Minecraft.getInstance();
        if(ua.mardexx.retard.player.FakeLag.enabled() && mc.getConnection()!=null && mc.getConnection().getConnection()==(Object)this)
            mc.execute(()->ua.mardexx.retard.player.FakeLag.receive(packet));
    }
}
