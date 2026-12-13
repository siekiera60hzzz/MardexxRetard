package ua.mardexx.retard.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** The original Rv ray-shape exception and Rb pre-attack block traversal. */
public final class AuraWalls {
    private static String mode="None";
    static void configure(String value) {mode=value;}
    public static BlockHitResult clip(Minecraft mc,Vec3 from,Vec3 to,ClipContext.Block block) {
        return mc.level.clip(new ClipContext(from,to,block,ClipContext.Fluid.NONE,mc.player) {
            @Override public VoxelShape getBlockShape(BlockState state,BlockGetter world,BlockPos pos) {
                if(mode.equals("FunTime") && (pos.equals(BlockPos.containing(mc.player.getEyePosition()))
                        || mc.player.getPose()==Pose.SWIMMING && pos.equals(mc.player.blockPosition().below())
                        || ignored(state.getBlock())))return Shapes.empty();
                return super.getBlockShape(state,world,pos);
            }
        });
    }
    private static boolean ignored(Block block) {
        return block instanceof StairBlock || block instanceof SlabBlock || block instanceof SnowLayerBlock
                || block instanceof FenceBlock || block instanceof ChestBlock || block instanceof VegetationBlock
                || block instanceof WallBlock || block instanceof TrapDoorBlock;
    }
    static void beforeAttack(Minecraft mc,LivingEntity target) {
        if(!mode.equals("ReallyWorld"))return;
        var from=mc.player.getEyePosition();var to=from.y<target.getY()?target.position():target.getEyePosition();
        BlockGetter.traverseBlocks(from,to,mc.level,(level,pos)->{
            if(!level.getBlockState(pos).isAir())mc.player.connection.send(new ServerboundPlayerActionPacket(
                    ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK,pos.immutable(),Direction.DOWN));
            return null;
        },level->null);
    }
    private AuraWalls() {}
}
