#version 330
#moj_import <minecraft:dynamictransforms.glsl>
#moj_import <minecraft:projection.glsl>
in vec3 Position;
in vec2 UV0;
in vec4 Color;
out vec2 maskUv;
out vec2 screenUv;
out vec4 vertexColor;
void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    maskUv = UV0;
    screenUv = gl_Position.xy / gl_Position.w * 0.5 + 0.5;
    vertexColor = Color * ColorModulator;
}
