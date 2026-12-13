package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public enum Source7049 {
    MID_CHEST, UPPER_CHEST, SHOULDER, HEAD_LINE;
    public static final Object[] staticFieldsf14cf5a77b233909aead260dc506cb5d={ MID_CHEST, UPPER_CHEST, SHOULDER, HEAD_LINE, values() };

    public Source7049 m_super(Source576a random) {
        Source7049[] candidates=values();
        Source7049 selected=candidates[random.m_super(0,candidates.length-1)];
        return selected==this?candidates[(ordinal()+1)%candidates.length]:selected;
    }
}
