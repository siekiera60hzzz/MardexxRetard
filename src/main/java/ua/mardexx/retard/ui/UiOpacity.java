package ua.mardexx.retard.ui;

/** Nested opacity for client UI renderers; always restore the enclosing layer. */
final class UiOpacity implements AutoCloseable {
    private static float current=1;
    private final float previous;
    private UiOpacity(float amount) {previous=current;current*=Math.clamp(amount,0,1);}
    static UiOpacity push(float amount) {return new UiOpacity(amount);}
    static int color(int color) {return UiAnimation.alpha(color,current);}
    public void close() {current=previous;}
}
