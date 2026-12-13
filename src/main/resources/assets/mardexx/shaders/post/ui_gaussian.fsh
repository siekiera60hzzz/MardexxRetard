#version 330
uniform sampler2D InSampler;
layout(std140) uniform SamplerInfo {
    vec2 OutSize;
    vec2 InSize;
};
layout(std140) uniform BlurConfig {
    vec2 Direction;
    float FinalPass;
};
in vec2 texCoord;
out vec4 fragColor;
void main() {
    vec2 stepSize = Direction / OutSize;
    float sum = 1.0;
    vec3 center = texture(InSampler, texCoord).rgb;
    vec3 color = center * center;
    for (int r = 1; r <= 10; ++r) {
        float w = exp(-float(r * r) / 50.0);
        vec2 offset = stepSize * float(r);
        vec3 positive = texture(InSampler, texCoord + offset).rgb;
        vec3 negative = texture(InSampler, texCoord - offset).rgb;
        color += (positive * positive + negative * negative) * w;
        sum += 2.0 * w;
    }
    color /= sum;
    if (FinalPass > 0.5) {
        float luma = dot(color, vec3(0.2126, 0.7152, 0.0722));
        color = mix(vec3(luma), color, 1.20);
        color = mix(color, smoothstep(vec3(0.0), vec3(1.0), color), 0.15);
    }
    fragColor = vec4(sqrt(max(color, vec3(0.0))), 1.0);
}
