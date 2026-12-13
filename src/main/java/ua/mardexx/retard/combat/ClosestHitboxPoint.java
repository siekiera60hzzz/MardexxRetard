package ua.mardexx.retard.combat;

import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Closest visible surface point; null means that none of the candidates can be hit. */
public final class ClosestHitboxPoint {
    public static Vec3 find(Vec3 eye,AABB box,double range,Predicate<Vec3> hittable) {
        if(!Double.isFinite(range) || range<0)return null;
        Vec3 nearest=new Vec3(clamp(eye.x,box.minX,box.maxX),clamp(eye.y,box.minY,box.maxY),clamp(eye.z,box.minZ,box.maxZ));
        double limit=range*range;
        if(eye.distanceToSqr(nearest)>limit)return null;
        if(hittable.test(nearest))return nearest;
        Vec3 best=null;double distance=Double.POSITIVE_INFINITY;
        // Include the eye's projected coordinates as well as an even face grid.
        double[] xs=coordinates(box.minX,box.maxX,nearest.x),ys=coordinates(box.minY,box.maxY,nearest.y),zs=coordinates(box.minZ,box.maxZ,nearest.z);
        for(int face=0;face<6;face++)for(int a=0;a<xs.length;a++)for(int b=0;b<xs.length;b++) {
            Vec3 p=switch(face) {
                case 0->new Vec3(box.minX,ys[a],zs[b]);case 1->new Vec3(box.maxX,ys[a],zs[b]);
                case 2->new Vec3(xs[a],box.minY,zs[b]);case 3->new Vec3(xs[a],box.maxY,zs[b]);
                case 4->new Vec3(xs[a],ys[b],box.minZ);default->new Vec3(xs[a],ys[b],box.maxZ);
            };
            double d=eye.distanceToSqr(p);
            if(d<=limit && d<distance && hittable.test(p)){best=p;distance=d;}
        }
        return best;
    }
    private static double[] coordinates(double min,double max,double projected) {
        double[] result=new double[10];result[0]=projected;
        for(int i=0;i<9;i++)result[i+1]=min+(max-min)*i/8;
        return result;
    }
    private static double clamp(double value,double min,double max){return Math.max(min,Math.min(max,value));}
    private ClosestHitboxPoint() {}
}
