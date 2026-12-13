package ua.mardexx.retard.player;

import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

/** Original iy material sets, batch bounds and iA expiry counter. */
public final class FuntimeTraps {
    private record Definition(String key,String name,int ticks,List<String> blocks) {}
    private record Kind(String name,int ticks,Set<Block> blocks) {}
    public record Trap(String name,Vec3 position,int expiresAt) {
        public int remainingTicks(){return expiresAt-ticks;}
    }
    private static final List<Kind> kinds=new ArrayList<>();
    private static final List<BlockPos> changed=new ArrayList<>();
    private static final List<Trap> traps=new ArrayList<>();
    private static int ticks;
    public static void init() {
        try (var reader=new InputStreamReader(Objects.requireNonNull(FuntimeTraps.class.getResourceAsStream("/mardexx-funtime-traps.json")),StandardCharsets.UTF_8)) {
            for(var row:new Gson().fromJson(reader,Definition[].class)) {
                Set<Block> materials=new HashSet<>();
                for(var id:row.blocks)materials.add(BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace(id)));
                kinds.add(new Kind(row.name,row.ticks,Set.copyOf(materials)));
            }
        } catch(java.io.IOException e) {throw new java.io.UncheckedIOException(e);}
        ClientTickEvents.END_CLIENT_TICK.register(FuntimeTraps::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->{changed.clear();traps.clear();});
        ua.mardexx.retard.ui.HelperWorldHud.init();
    }
    public static List<Trap> traps(){return List.copyOf(traps);}
    public static void changed(ClientboundSectionBlocksUpdatePacket packet) {
        if (!FuntimeHelper.trapDetect()) return;
        packet.runUpdates((pos,state)->{if(!state.isAir())changed.add(pos.immutable());});
    }
    private static void tick(Minecraft mc) {
        ticks++;
        if (!FuntimeHelper.trapDetect() || mc.level==null || mc.player==null) {changed.clear();return;}
        traps.removeIf(trap->trap.remainingTicks() < -40 && mc.player.distanceToSqr(trap.position)<=25600);
        if (changed.isEmpty()) return;
        int minX=Integer.MAX_VALUE,minY=minX,minZ=minX,maxX=Integer.MIN_VALUE,maxY=maxX,maxZ=maxX;
        var materials=new HashSet<Block>();
        for(var pos:changed) {
            minX=Math.min(minX,pos.getX());minY=Math.min(minY,pos.getY());minZ=Math.min(minZ,pos.getZ());
            maxX=Math.max(maxX,pos.getX());maxY=Math.max(maxY,pos.getY());maxZ=Math.max(maxZ,pos.getZ());
            materials.add(mc.level.getBlockState(pos).getBlock());
        }
        changed.clear();
        int x=maxX-minX,y=maxY-minY,z=maxZ-minZ;
        if (!(x==4 && z==4 && (y==4 || y==5) || x==6 && y==6 && z==6)) return;
        var center=new Vec3((minX+maxX)/2d+.5,(minY+maxY)/2d+.5,(minZ+maxZ)/2d+.5);
        if (traps.stream().anyMatch(trap->trap.position.distanceToSqr(center)<.01)) return;
        for(var kind:kinds)if(materials.containsAll(kind.blocks)) {
            traps.add(new Trap(kind.name,center,ticks+kind.ticks));break;
        }
    }
    private FuntimeTraps() {}
}
