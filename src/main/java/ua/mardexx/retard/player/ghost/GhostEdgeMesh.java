package ua.mardexx.retard.player.ghost;

import java.nio.ByteBuffer;

/** Twelve round tubes with spherical joints; positions store centers, color stores normals. */
public final class GhostEdgeMesh {
    private static final int SIDES=16,RINGS=6;
    public static final int VERTICES=12*SIDES*6+8*RINGS*SIDES*6;
    public static final int BYTES=VERTICES*16;
    private static final int[] TRIANGLES={0,1,2,0,2,3};
    private GhostEdgeMesh() {}
    public static void write(ByteBuffer out,float hx,float hy,float hz) {
        if(!(hx>0 && hy>0 && hz>0))throw new IllegalArgumentException("Invalid edge bounds");
        out.clear();
        for(int axis=0;axis<3;axis++)for(int a=-1;a<=1;a+=2)for(int b=-1;b<=1;b+=2)
            for(int i=0;i<SIDES;i++)for(int corner:TRIANGLES) {
                boolean end=corner>=2;
                double angle=2*Math.PI*(i+((corner==1 || corner==2)?1:0))/SIDES;
                float c=(float)Math.cos(angle),s=(float)Math.sin(angle);
                float x=axis==0?(end?hx:-hx):axis==1?b*hx:a*hx;
                float y=axis==0?a*hy:axis==1?(end?hy:-hy):b*hy;
                float z=axis==0?b*hz:axis==1?a*hz:(end?hz:-hz);
                vertex(out,x,y,z,axis==0?0:axis==1?s:c,axis==0?c:axis==1?0:s,axis==0?s:axis==1?c:0);
            }
        for(int sx=-1;sx<=1;sx+=2)for(int sy=-1;sy<=1;sy+=2)for(int sz=-1;sz<=1;sz+=2)
            for(int ring=0;ring<RINGS;ring++)for(int side=0;side<SIDES;side++)for(int corner:TRIANGLES) {
                double longitude=2*Math.PI*(side+((corner==1 || corner==2)?1:0))/SIDES;
                double latitude=Math.PI*(ring+(corner>=2?1:0))/RINGS;
                vertex(out,sx*hx,sy*hy,sz*hz,(float)(Math.sin(latitude)*Math.cos(longitude)),(float)Math.cos(latitude),(float)(Math.sin(latitude)*Math.sin(longitude)));
            }
        out.flip();
    }
    private static void vertex(ByteBuffer out,float x,float y,float z,float nx,float ny,float nz) {
        out.putFloat(x).putFloat(y).putFloat(z);
        out.put((byte)Math.round((nx*.5F+.5F)*255F)).put((byte)Math.round((ny*.5F+.5F)*255F)).put((byte)Math.round((nz*.5F+.5F)*255F)).put((byte)255);
    }
}
