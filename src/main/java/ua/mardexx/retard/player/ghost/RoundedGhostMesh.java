package ua.mardexx.retard.player.ghost;

import java.nio.ByteBuffer;

/** Cached bevel geometry. The large faces stay flat; only the edge strips curve. */
public final class RoundedGhostMesh {
    public static final int VERTICES=6*9*9*6;
    public static final int BYTES=VERTICES*12;
    private static final int[] TRIANGLES={0,1,2,0,2,3};
    private RoundedGhostMesh() {}
    public static void write(ByteBuffer out,float hx,float hy,float hz,float radius) {
        if(!(hx>0 && hy>0 && hz>0 && radius>0 && radius<Math.min(hx,Math.min(hy,hz))))
            throw new IllegalArgumentException("Invalid rounded ghost dimensions");
        out.clear();
        for(int axis=0;axis<3;axis++)for(int sign=-1;sign<=1;sign+=2)
            for(int i=0;i<9;i++)for(int j=0;j<9;j++)for(int corner:TRIANGLES) {
                int u=i+((corner==1 || corner==2)?1:0),v=j+(corner>=2?1:0);
                if(sign<0){int swap=u;u=i+(v-j);v=j+(swap-i);}
                float a=sample(u,axis==0 ? hy : axis==1 ? hz : hx,radius);
                float b=sample(v,axis==0 ? hz : axis==1 ? hx : hy,radius);
                float x=axis==0 ? sign*hx : axis==1 ? b : a;
                float y=axis==0 ? a : axis==1 ? sign*hy : b;
                float z=axis==0 ? b : axis==1 ? a : sign*hz;
                float cx=clamp(x,hx-radius),cy=clamp(y,hy-radius),cz=clamp(z,hz-radius);
                float dx=x-cx,dy=y-cy,dz=z-cz;
                float scale=radius/(float)Math.sqrt(dx*dx+dy*dy+dz*dz);
                out.putFloat(cx+dx*scale).putFloat(cy+dy*scale).putFloat(cz+dz*scale);
            }
        out.flip();
    }
    private static float clamp(float x,float half){return Math.max(-half,Math.min(half,x));}
    private static float sample(int i,float half,float r){return i<5 ? -half+r*i/4F : half-r+r*(i-5)/4F;}
}
