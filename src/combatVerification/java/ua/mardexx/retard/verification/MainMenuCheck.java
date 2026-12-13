package ua.mardexx.retard.verification;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.ui.MardexxAccountsScreen;
import ua.mardexx.retard.ui.MardexxMainMenuScreen;

/**
 * Live verification of MardexxMainMenuScreen and MardexxAccountsScreen rendering and interactions.
 */
final class MainMenuCheck {
    private static int stage;
    private static int ticks;
    private static String originalUser;

    private MainMenuCheck() {}

    static boolean tick(Minecraft mc) {
        ticks++;
        switch (stage) {
            case 0 -> {
                originalUser = mc.getUser().getName();
                mc.setScreen(new MardexxMainMenuScreen());
                stage = 1;
                ticks = 0;
                return false;
            }
            case 1 -> {
                CombatCheck.check(mc.screen instanceof MardexxMainMenuScreen, "MainMenuScreen opens cleanly");
                if (ticks >= 12) {
                    mc.setScreen(new MardexxAccountsScreen(mc.screen));
                    stage = 2;
                    ticks = 0;
                }
                return false;
            }
            case 2 -> {
                CombatCheck.check(mc.screen instanceof MardexxAccountsScreen, "AccountsScreen opens cleanly");
                if (ticks == 8) {
                    boolean added = MardexxAccountsScreen.addAccount("QATester_123");
                    CombatCheck.check(added || MardexxAccountsScreen.accounts().stream().anyMatch(a -> a.name().equals("QATester_123")),
                        "AccountsScreen stores offline account");
                    MardexxAccountsScreen.loginOffline("QATester_123");
                    CombatCheck.check(mc.getUser().getName().equals("QATester_123"),
                        "AccountsScreen switches active Minecraft User name");
                    MardexxAccountsScreen.removeAccount("QATester_123");
                    MardexxAccountsScreen.loginOffline(originalUser);
                    CombatCheck.check(mc.getUser().getName().equals(originalUser),
                        "AccountsScreen restores original Minecraft User name");
                    Screen sc = mc.screen;
                    sc.keyPressed(new KeyEvent(GLFW.GLFW_KEY_ESCAPE, 0, 0));
                    stage = 3;
                    ticks = 0;
                }
                return false;
            }
            case 3 -> {
                if (mc.screen instanceof MardexxMainMenuScreen) {
                    mc.setScreen(null);
                    System.out.println("MAINMENU_CHECK_PASSED");
                    System.out.flush();
                    CombatCheck.result("PASS");
                    mc.stop();
                    return true;
                }
                CombatCheck.check(ticks <= 40, "AccountsScreen returns to MainMenuScreen after ESC");
                return false;
            }
            default -> {
                return true;
            }
        }
    }
}
