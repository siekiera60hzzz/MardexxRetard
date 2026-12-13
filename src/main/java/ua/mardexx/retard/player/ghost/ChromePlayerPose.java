package ua.mardexx.retard.player.ghost;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Six reusable transforms and dimensions from Minecraft's actual animated player model. */
public final class ChromePlayerPose {
    static final int PARTS=6;
    final Matrix4f[] parts=new Matrix4f[PARTS];
    final float[] half=new float[PARTS*3];
    private final Matrix4f root=new Matrix4f();
    public ChromePlayerPose(){for(int i=0;i<PARTS;i++)parts[i]=new Matrix4f();}

    @SuppressWarnings({"rawtypes","unchecked"})
    public boolean update(AbstractClientPlayer player,float delta) {
        var raw=Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(player);
        if(!(raw instanceof AvatarRenderer renderer))return false;
        AvatarRenderState state=(AvatarRenderState)renderer.createRenderState(player,delta);
        PlayerModel model=(PlayerModel)renderer.getModel();
        model.setupAnim(state);
        float scale=.9375F*state.scale*state.ageScale;
        root.identity().rotateY((float)Math.toRadians(180F-state.bodyRot)).scale(-scale,-scale,scale).translate(0F,-1.501F,0F);
        if(state.isCrouching)root.translate(0F,.125F/scale,0F);
        capture(0,model.head);capture(1,model.body);capture(2,model.rightArm);
        capture(3,model.leftArm);capture(4,model.rightLeg);capture(5,model.leftLeg);
        return true;
    }

    public Vector3f transformPoint(int part, float x, float y, float z, Vector3f result) {
        return parts[part].transformPosition(result.set(x * half[part * 3], y * half[part * 3 + 1],
            z * half[part * 3 + 2]));
    }
    private void capture(int index,ModelPart part) {
        var cube=part.getRandomCube(net.minecraft.util.RandomSource.create(0));
        half[index*3]=(cube.maxX-cube.minX)/32F;
        half[index*3+1]=(cube.maxY-cube.minY)/32F;
        half[index*3+2]=(cube.maxZ-cube.minZ)/32F;
        parts[index].set(root).translate(part.x/16F,part.y/16F,part.z/16F)
            .rotateZYX(part.zRot,part.yRot,part.xRot).scale(part.xScale,part.yScale,part.zScale)
            .translate((cube.minX+cube.maxX)/32F,(cube.minY+cube.maxY)/32F,(cube.minZ+cube.maxZ)/32F);
    }
}
