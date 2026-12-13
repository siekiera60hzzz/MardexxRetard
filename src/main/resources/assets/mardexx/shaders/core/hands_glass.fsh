#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec2 texCoord;

out vec4 fragColor;

void main() {
    vec4 hand = texture(Sampler0, texCoord);
    if (hand.a <= 0.005) {
        discard;
    }

    vec2 texel = 3.5 / vec2(max(vec2(1.0), vec2(textureSize(Sampler1, 0))));
    vec3 blur = texture(Sampler1, texCoord).rgb * 0.28;
    blur += texture(Sampler1, texCoord + vec2(texel.x, texel.y)).rgb * 0.18;
    blur += texture(Sampler1, texCoord + vec2(-texel.x, texel.y)).rgb * 0.18;
    blur += texture(Sampler1, texCoord + vec2(texel.x, -texel.y)).rgb * 0.18;
    blur += texture(Sampler1, texCoord + vec2(-texel.x, -texel.y)).rgb * 0.18;

    float gray = dot(hand.rgb, vec3(0.299, 0.587, 0.114));
    float mixFactor = clamp(ModelOffset.x, 0.0, 1.0);
    vec3 mixed = mix(blur, vec3(gray), mixFactor);
    vec3 finalRgb = mixed * ColorModulator.rgb;
    fragColor = vec4(finalRgb, hand.a * ColorModulator.a);
}
