#version 410 core
layout(std140) uniform FilterData { vec4 StepMode; vec4 Tint; };
uniform sampler2D SourceTexture;
in vec2 texCoord;
out vec4 fragColor;
vec3 sampleAt(vec2 p) { return texture(SourceTexture,clamp(p,vec2(0.001),vec2(0.999))).rgb; }
void main() {
    if(StepMode.z>0.5) {
        float light=texture(SourceTexture,texCoord).r;
        if(StepMode.w>0.5) {
            // Keep the glow in the smooth transition of the blurred silhouette.
            // Both fully covered and fully clear pixels emit no light.
            light=clamp(light,0.0,1.0);
            light=0.80*pow(4.0*light*(1.0-light),1.65);
        }
        fragColor=vec4(Tint.rgb*light*Tint.a,1.0);return;
    }
    vec2 stepUv=StepMode.xy;
    vec3 result=sampleAt(texCoord)*0.2270270270;
    result+=(sampleAt(texCoord+stepUv*1.3846153846)+sampleAt(texCoord-stepUv*1.3846153846))*0.3162162162;
    result+=(sampleAt(texCoord+stepUv*3.2307692308)+sampleAt(texCoord-stepUv*3.2307692308))*0.0702702703;
    fragColor=vec4(result,1.0);
}
