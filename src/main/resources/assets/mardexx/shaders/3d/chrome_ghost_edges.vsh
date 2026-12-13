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
in vec4 Color;
out vec3 localPoint;
out vec3 viewNormal;
out vec3 viewPoint;
void main() {
    vec3 normal=normalize(Color.rgb*2.0-1.0);
    localPoint=Position+normal*Shell.x;
    vec3 p=Center.xyz+localPoint;
    gl_Position=ViewProjection*vec4(p,1.0);
    viewNormal=mat3(View)*normal;
    viewPoint=(View*vec4(p,1.0)).xyz;
}
