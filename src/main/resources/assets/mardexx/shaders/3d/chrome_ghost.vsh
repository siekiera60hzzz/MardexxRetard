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
in vec3 Position;
out vec3 localPoint;
out vec3 viewNormal;
out vec3 viewPoint;
void main() {
    vec3 core=max(HalfRadius.xyz-vec3(HalfRadius.w),vec3(0.001));
    vec3 n=normalize(Position-clamp(Position,-core,core));
    vec3 p=Center.xyz+Position+n*Shell.x;
    gl_Position=ViewProjection*vec4(p,1.0);
    localPoint=Position;
    viewNormal=mat3(View)*n;
    viewPoint=(View*vec4(p,1.0)).xyz;
}
