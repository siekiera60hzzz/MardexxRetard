#version 410 core
layout(std140) uniform GhostData {
    mat4 ViewProjection;
    mat4 View;
    vec4 Center;
    vec4 HalfRadius;
    vec4 TintAlpha;
    vec4 Scene;
    vec4 Shell;
};
uniform sampler2D SceneTexture;
in vec3 localPoint;
in vec3 viewNormal;
in vec3 viewPoint;
out vec4 fragColor;
float wireframeEdge() {
    vec3 core=max(HalfRadius.xyz-vec3(HalfRadius.w),vec3(0.001));
    vec3 n=abs(normalize(localPoint-clamp(localPoint,-core,core)));
    float middle=max(min(n.x,n.y),min(max(n.x,n.y),n.z));
    float bevel=smoothstep(0.035,0.33,middle);
    // The bevel shrinks with distance; retain a small, antialiased pixel-width core.
    // Derivatives use the current target resolution, including the half-size bloom mask.
    vec3 dx=dFdx(localPoint),dy=dFdy(localPoint);
    vec3 pixelFootprint=max(sqrt(dx*dx+dy*dy),vec3(0.000001));
    vec3 faceDistance=max(HalfRadius.xyz-abs(localPoint),vec3(0.0))/pixelFootprint;
    float edgePixels=max(min(faceDistance.x,faceDistance.y),min(max(faceDistance.x,faceDistance.y),faceDistance.z));
    // The mask is half-resolution. Its minimum width matches the visible edge in screen pixels.
    float minCore=Shell.w>0.5 ? 0.85 : 1.7;
    float antialias=Shell.w>0.5 ? 0.35 : 0.68;
    float screenEdge=1.0-smoothstep(minCore-antialias,minCore+antialias,edgePixels);
    return max(bevel,screenEdge);
}
void main() {
    // Actual round columns keep their cross-section when the camera turns.
    if(Shell.w>1.5) {
        if(Shell.w>2.5)fragColor=vec4(1.0);
        else fragColor=vec4(mix(vec3(1.0),TintAlpha.rgb,0.35),min(1.0,TintAlpha.a*1.25)*clamp(Shell.z,0.0,1.0)*Center.w);
        return;
    }
    vec3 normal=normalize(viewNormal);
    float viewCos=max(dot(normal,normalize(-viewPoint)),0.0);
    bool filled=Scene.w>0.5;
    if(filled && Shell.w>0.5) {
        fragColor=vec4(1.0);
        return;
    }
    float edge=filled ? 0.0 : wireframeEdge();
    vec3 tint=mix(vec3(1.0),TintAlpha.rgb,0.26);
    if(Shell.w>0.5) {
        if(edge<0.002)discard;
        fragColor=vec4(vec3(edge),1.0);return;
    }
    if(!filled && edge<0.002)discard;
    vec2 uv=gl_FragCoord.xy/Scene.xy;
    vec2 bend=normal.xy*(0.006+0.012*edge);
    vec2 stepUv=vec2(1.0)/Scene.xy;
    vec2 p=clamp(uv+bend,stepUv,vec2(1.0)-stepUv);
    vec3 reflected=texture(SceneTexture,p).rgb;
    float silver=dot(reflected,vec3(0.2126,0.7152,0.0722));
    float facing=1.0-viewCos;
    float upper=smoothstep(-0.25,0.85,normal.y);
    vec3 frost=mix(vec3(0.25,0.27,0.30),vec3(0.62,0.64,0.67),upper);
    vec3 chrome=mix(frost,mix(reflected,vec3(silver),0.88),0.53);
    chrome=mix(chrome,tint,0.10+pow(clamp(facing,0.0,1.0),3.0)*0.12);
    float emission=clamp(Shell.z,0.0,1.0);
    vec3 color=mix(chrome,tint,edge*emission);
    float fillOpacity=pow(clamp(TintAlpha.a,0.0,1.0),0.18)*0.97;
    float rimOpacity=edge*clamp(TintAlpha.a*1.2,0.0,1.0)*emission;
    float a=filled ? max(fillOpacity,rimOpacity) : rimOpacity;
    fragColor=vec4(color,a*Center.w);
}
