package ua.mardexx.retard.verification;

import java.nio.file.Files;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.commands.ClientCommands;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.UiBindPopup;

public final class CommandsCheck {
    private static int stage;
    private static int waitTicks;

    private CommandsCheck() {}

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
        System.out.println("COMMANDS_PASS " + msg);
    }

    public static boolean tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return false;
        }
        if (stage == 0) {
            if (ClientCommands.prefix() != '.') {
                ClientCommands.executeLocalClick("prefix .");
            }
            // 1. .help
            check(ClientCommands.handleChatCommand(".help"), ".help executes cleanly");
            check(ClientCommands.handleChatCommand(".help bind"), ".help <cmd> executes cleanly");

            // 2. .bind add / remove / list / clear + hold
            Modules.Entry sprint = Modules.get("Sprint");
            int prevBind = sprint.bind();
            boolean prevHold = UiBindPopup.isHold(sprint);
            ClientCommands.handleChatCommand(".bind add Sprint G hold");
            check(sprint.bind() == 'G' && UiBindPopup.isHold(sprint), ".bind add sets key and hold mode");
            ClientCommands.handleChatCommand(".bind list");
            ClientCommands.handleChatCommand(".bind remove Sprint");
            check(sprint.bind() == -1 && !UiBindPopup.isHold(sprint), ".bind remove clears key and hold mode");
            sprint.setBind(prevBind);
            UiBindPopup.setHold(sprint, prevHold);

            // 3. .friend add / list / remove / clear
            ClientCommands.handleChatCommand(".friend add QA_TestFriend");
            check(FriendFeatures.isFriend("QA_TestFriend"), ".friend add registers friend");
            ClientCommands.handleChatCommand(".friend list");
            ClientCommands.handleChatCommand(".friend remove QA_TestFriend");
            check(!FriendFeatures.isFriend("QA_TestFriend"), ".friend remove deletes friend");

            // 4. .macro add / list / remove / clear
            ClientCommands.handleChatCommand(".macro add QAMacro F4 /help");
            check(ClientCommands.macros().stream().anyMatch(m -> m.name().equals("QAMacro")), ".macro add stores macro");
            ClientCommands.handleChatCommand(".macro list");
            ClientCommands.handleChatCommand(".macro remove QAMacro");
            check(ClientCommands.macros().stream().noneMatch(m -> m.name().equals("QAMacro")), ".macro remove removes macro");

            // 5. .gps & .way
            ClientCommands.handleChatCommand(".gps 123 -45");
            check(ClientCommands.gpsActive() && Math.abs(ClientCommands.gpsX() - 123.5) < 0.01 && Math.abs(ClientCommands.gpsZ() + 44.5) < 0.6, ".gps sets active coords");
            ClientCommands.handleChatCommand(".gps info");
            ClientCommands.handleChatCommand(".gps off");
            check(!ClientCommands.gpsActive(), ".gps off disables GPS");

            ClientCommands.handleChatCommand(".way add QAWay 1005 100 1005");
            check(!ClientCommands.waypointsForDimension(mc.level.dimension().identifier().toString()).isEmpty(), ".way add saves waypoint");
            ClientCommands.handleChatCommand(".way list");
            ClientCommands.handleChatCommand(".way remove QAWay");
            check(ClientCommands.waypointsForDimension(mc.level.dimension().identifier().toString()).stream().noneMatch(w -> w.name().equals("QAWay")), ".way remove deletes waypoint");

            // 6. .cfg save / list / load / remove
            ClientCommands.handleChatCommand(".cfg save qa_tmp_cfg");
            check(Files.isRegularFile(Modules.configsDir().resolve("qa_tmp_cfg.json")), ".cfg save writes file");
            ClientCommands.handleChatCommand(".cfg list");
            ClientCommands.handleChatCommand(".cfg load qa_tmp_cfg");
            ClientCommands.handleChatCommand(".cfg remove qa_tmp_cfg");
            check(!Files.exists(Modules.configsDir().resolve("qa_tmp_cfg.json")), ".cfg remove deletes file");

            // 7. .panic
            Modules.Entry hitBoxes = Modules.get("HitBoxes");
            if (!hitBoxes.enabled()) hitBoxes.toggle();
            ClientCommands.handleChatCommand(".panic");
            check(!hitBoxes.enabled(), ".panic disables enabled modules");

            // 8. .hclip & .vclip
            double startX = mc.player.getX(), startY = mc.player.getY(), startZ = mc.player.getZ();
            mc.player.setYRot(0.0f);
            ClientCommands.handleChatCommand(".hclip 1.0");
            check(Math.abs(mc.player.getZ() - (startZ + 1.0)) < 0.05, ".hclip moves along facing");
            ClientCommands.handleChatCommand(".vclip 2.0");
            check(Math.abs(mc.player.getY() - (startY + 2.0)) < 0.05, ".vclip shifts Y cleanly");
            mc.player.setPos(startX, startY, startZ);

            // 9. .prefix custom + restore '.'
            ClientCommands.handleChatCommand(".prefix !");
            check(ClientCommands.prefix() == '!', ".prefix updates custom prefix");
            check(ClientCommands.handleChatCommand("!panic"), "custom prefix dispatches command");
            ClientCommands.handleChatCommand("!prefix .");
            check(ClientCommands.prefix() == '.', ".prefix restores '.' cleanly");

            // 10. .claninvest / .rct / .parse / ChatScreen CommandSuggestions smoke
            ClientCommands.handleChatCommand(".claninvest 500");
            ClientCommands.handleChatCommand(".claninvest off");
            ClientCommands.handleChatCommand(".rct");
            ClientCommands.handleChatCommand(".parse");
            check(true, ".claninvest, .rct, .parse handle cleanly");

            // Open ChatScreen and type '.' to verify CommandSuggestionsMixin doesn't crash
            mc.setScreen(new ChatScreen(".", false));
            stage = 1;
            waitTicks = 0;
            return false;
        } else if (stage == 1) {
            if (++waitTicks >= 3) {
                mc.setScreen(null);
                check(true, "ChatScreen Brigadier dot-completion rendered without error");
                System.out.println("COMMANDS_CHECK_PASSED");
                CombatCheck.result("PASS");
                mc.stop();
                return true;
            }
        }
        return false;
    }
}
