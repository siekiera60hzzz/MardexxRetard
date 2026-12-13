#version 330
uniform sampler2D Sampler0;
uniform sampler2D Sampler1;
in vec2 maskUv;
in vec2 screenUv;
in vec4 vertexColor;
out vec4 fragColor;
void main() {
    float alpha = texture(Sampler0, maskUv).a * vertexColor.a;
    if (alpha <= 0.0) discard;
    fragColor = vec4(texture(Sampler1, screenUv).rgb, alpha);
}
