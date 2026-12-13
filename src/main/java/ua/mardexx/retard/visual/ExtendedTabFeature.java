package ua.mardexx.retard.visual;

import ua.mardexx.retard.Modules;

/**
 * ExtendedTab: configures maximum players per column and total columns shown in PlayerTabOverlay.
 */
public final class ExtendedTabFeature {
    private static Modules.Entry module;
    private static Modules.Option maxPlayersPerColumn;
    private static Modules.Option maxColumns;

    private ExtendedTabFeature() {
    }

    public static void init() {
        module = Modules.implement("ExtendedTab");
        maxPlayersPerColumn = module.number("maxPlayersPerColumn", "Players per column", 40.0, 20.0, 50.0, 5.0);
        maxColumns = module.number("maxColumns", "Max columns", 4.0, 3.0, 5.0, 1.0);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static int playersPerColumn() {
        return enabled() && maxPlayersPerColumn != null ? (int) Math.round(maxPlayersPerColumn.number()) : 20;
    }

    public static long maxTotalPlayers() {
        if (!enabled() || maxPlayersPerColumn == null || maxColumns == null) {
            return 80L;
        }
        return (long) Math.round(maxPlayersPerColumn.number()) * (long) Math.round(maxColumns.number());
    }
}
