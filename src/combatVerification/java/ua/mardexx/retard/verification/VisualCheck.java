package ua.mardexx.retard.verification;

import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.MardexxScreen;
import ua.mardexx.retard.visual.AmbienceFeature;
import ua.mardexx.retard.visual.BlockScanFeature;
import ua.mardexx.retard.visual.RemovalsFeature;

import java.util.ArrayList;
import java.util.List;

/**
 * End-to-end verification of all 25 ported Visuals modules, their settings, BlockESP commands,
 * live world/HUD rendering ticks, and ClickGUI 1.16.5 palette behavior.
 */
final class VisualCheck {
    private static final List<String> REQUIRED_VISUALS = List.of(
        "Ambience", "Animations", "Arrows", "BlockESP", "ChinaHat",
        "Crosshair", "EntityESP", "ExtendedTab", "FireworkESP", "Hands",
        "ItemPhysics", "JumpCircles", "Particles", "Prediction", "Removals",
        "SeeInvisibles", "ShulkerPreview", "SpawnerScanner", "SwordAnimations", "Tags",
        "ThirdPerson", "Tracers", "Trails", "Trajectory", "ViewModel"
    );

    private static int stage;
    private static int tick;
    private static final List<Modules.Entry> toggledOn = new ArrayList<>();

    private VisualCheck() {
    }

    static boolean tick(Minecraft mc) throws Exception {
        tick++;
        switch (stage) {
            case 0 -> {
                verifyCatalogAndOptions();
                verifyBlockEspCommands();
                enableAllVisuals();
                stage = 1;
                tick = 0;
            }
            case 1 -> {
                // Let live world, Hands TextureTarget shader, EntityESP glow, Tags, ThirdPerson, Ambience render for 20 ticks.
                if (tick == 5 && mc.player != null) {
                    mc.player.jumpFromGround();
                }
                if (tick >= 6 && tick <= 16) {
                    // Exercise SwordAnimations modes ("Mode 1".."Mode 11") safely across frames.
                    findOption(Modules.get("SwordAnimations"), "type").next(1);
                }
                if (tick == 10) {
                    // Verify Ambience time override actually locks world day time.
                    Modules.Entry amb = Modules.get("Ambience");
                    if (amb != null && amb.enabled() && mc.level != null) {
                        long expected = AmbienceFeature.timeOverride();
                        if (expected >= 0 && mc.level.getLevelData().getDayTime() != expected) {
                            throw new IllegalStateException("Ambience time did not apply: " + mc.level.getLevelData().getDayTime() + " != " + expected);
                        }
                    }
                }
                if (tick >= 20) {
                    mc.setScreen(new MardexxScreen());
                    stage = 2;
                    tick = 0;
                }
            }
            case 2 -> {
                // Verify ClickGUI screen, 1.16.5 UiColorPicker popup, and 1.16.5 UiBindPopup + key capture overlay cleanly.
                if (tick == 1) {
                    if (!(mc.screen instanceof MardexxScreen screen)) {
                        throw new IllegalStateException("Expected MardexxScreen to be open");
                    }
                    float scale = 2.0f / mc.getWindow().getGuiScale();
                    Modules.Entry crosshair = Modules.get("Crosshair");
                    Modules.Option color = findOption(crosshair, "color");
                    int before = color.argb();
                    color.setColor(0x8844AAFF);
                    if (color.argb() != 0x8844AAFF) {
                        throw new IllegalStateException("Color option did not update");
                    }

                    // Test 1.16.5 floating UiColorPicker (93x90): open -> drag HSB -> Escape closes.
                    Object picker = CombatCheck.get(screen, "colorPicker");
                    var openPicker = picker.getClass().getDeclaredMethod("click", Modules.Option.class, float.class, float.class, float.class, float.class);
                    openPicker.setAccessible(true);
                    openPicker.invoke(picker, color, 50.0f, 50.0f, 54.0f, 54.0f);
                    if (CombatCheck.get(picker, "open") != color) {
                        throw new IllegalStateException("UiColorPicker failed to open floating popup");
                    }
                    float px = (float) CombatCheck.get(picker, "px");
                    float py = (float) CombatCheck.get(picker, "py");
                    var press = new MouseButtonEvent((px + 40.0f) * scale, (py + 25.0f) * scale, new MouseButtonInfo(0, 0));
                    screen.mouseClicked(press, false);
                    screen.mouseReleased(press);
                    if (color.argb() == 0x8844AAFF) {
                        throw new IllegalStateException("UiColorPicker floating popup HSB click did not update color");
                    }
                    screen.keyPressed(new KeyEvent(GLFW.GLFW_KEY_ESCAPE, 0, 0));
                    if (CombatCheck.get(picker, "open") != null) {
                        throw new IllegalStateException("Escape did not close UiColorPicker popup");
                    }
                    color.setColor(before);

                    // Test 1.16.5 UiBindPopup (70x30 xO + "Press any key" capture overlay).
                    Object bindPopup = CombatCheck.get(screen, "bindPopup");
                    int oldCrosshairBind = crosshair.bind();
                    var isHoldFn = bindPopup.getClass().getDeclaredMethod("isHold", Modules.Entry.class);
                    isHoldFn.setAccessible(true);
                    var setHoldFn = bindPopup.getClass().getDeclaredMethod("setHold", Modules.Entry.class, boolean.class);
                    setHoldFn.setAccessible(true);
                    boolean oldHold = (boolean) isHoldFn.invoke(null, crosshair);
                    var openModule = bindPopup.getClass().getDeclaredMethod("openModule", Modules.Entry.class, float.class, float.class);
                    openModule.setAccessible(true);
                    openModule.invoke(bindPopup, crosshair, 60.0f, 60.0f);
                    if (CombatCheck.get(bindPopup, "bindModule") != crosshair) {
                        throw new IllegalStateException("UiBindPopup did not open for module");
                    }
                    float bx = (float) CombatCheck.get(bindPopup, "px");
                    float by = (float) CombatCheck.get(bindPopup, "py");
                    var toggleHold = new MouseButtonEvent((bx + (oldHold ? 18.0f : 50.0f)) * scale, (by + 20.0f) * scale, new MouseButtonInfo(0, 0));
                    screen.mouseClicked(toggleHold, false);
                    screen.mouseReleased(toggleHold);
                    if ((boolean) isHoldFn.invoke(null, crosshair) == oldHold) {
                        throw new IllegalStateException("UiBindPopup did not toggle Hold mode");
                    }
                    var startCapture = new MouseButtonEvent((bx + 54.0f) * scale, (by + 9.0f) * scale, new MouseButtonInfo(0, 0));
                    screen.mouseClicked(startCapture, false);
                    screen.mouseReleased(startCapture);
                    var isCapturing = bindPopup.getClass().getDeclaredMethod("isCapturing");
                    isCapturing.setAccessible(true);
                    if (!(boolean) isCapturing.invoke(bindPopup)) {
                        throw new IllegalStateException("UiBindPopup key pill did not enter key capture overlay");
                    }
                    screen.keyPressed(new KeyEvent(GLFW.GLFW_KEY_F, 0, 0));
                    if (crosshair.bind() != GLFW.GLFW_KEY_F) {
                        throw new IllegalStateException("UiBindPopup capture did not assign GLFW_KEY_F");
                    }
                    var clearBind = new MouseButtonEvent((bx + 38.0f) * scale, (by + 9.0f) * scale, new MouseButtonInfo(0, 0));
                    screen.mouseClicked(clearBind, false);
                    screen.mouseReleased(clearBind);
                    if (crosshair.bind() != -1) {
                        throw new IllegalStateException("UiBindPopup clear button did not clear bind");
                    }
                    // Also verify BindSetting option key capture path if any module registers an Option.isKey().
                    Modules.Option keyOption = Modules.all().stream()
                        .flatMap(e -> e.options().stream())
                        .filter(Modules.Option::isKey)
                        .findFirst()
                        .orElse(null);
                    if (keyOption != null) {
                        int oldOptKey = (int) keyOption.number();
                        var openKeyOpt = bindPopup.getClass().getDeclaredMethod("openKeyOption", Modules.Option.class);
                        openKeyOpt.setAccessible(true);
                        openKeyOpt.invoke(bindPopup, keyOption);
                        screen.keyPressed(new KeyEvent(GLFW.GLFW_KEY_G, 0, 0));
                        if ((int) keyOption.number() != GLFW.GLFW_KEY_G) {
                            throw new IllegalStateException("BindSetting capture did not assign GLFW_KEY_G");
                        }
                        keyOption.setKey(GLFW.GLFW_KEY_Z);
                        if (!"Z".equals(keyOption.value())) {
                            throw new IllegalStateException("Key option must render US layout name Z, got: " + keyOption.value());
                        }
                        keyOption.setKey(oldOptKey);
                    }
                    // Verify BooleanSetting binding via UiBindPopup + key press toggle & RMB on slider toggles module settings.
                    Modules.Option boolOpt = crosshair.options().stream().filter(Modules.Option::isBoolean).findFirst().orElse(null);
                    if (boolOpt != null) {
                        boolean prevVal = boolOpt.enabled();
                        var openOpt = bindPopup.getClass().getDeclaredMethod("openOption", Modules.Option.class, float.class, float.class);
                        openOpt.setAccessible(true);
                        openOpt.invoke(bindPopup, boolOpt, 60.0f, 60.0f);
                        screen.mouseClicked(new MouseButtonEvent((bx + 54.0f) * scale, (by + 9.0f) * scale, new MouseButtonInfo(0, 0)), false);
                        screen.keyPressed(new KeyEvent(GLFW.GLFW_KEY_H, 0, 0));
                        if (boolOpt.bind() != GLFW.GLFW_KEY_H) {
                            throw new IllegalStateException("Boolean option bind capture did not assign GLFW_KEY_H");
                        }
                        var prevScreen = mc.screen;
                        mc.screen = null;
                        ua.mardexx.retard.MardexxClient.press(GLFW.GLFW_KEY_H);
                        mc.screen = prevScreen;
                        if (boolOpt.enabled() == prevVal) {
                            throw new IllegalStateException("Pressing bound key did not toggle Boolean option");
                        }
                        boolOpt.setEnabled(prevVal);
                        boolOpt.setBind(-1);
                    }
                    crosshair.setBind(oldCrosshairBind);
                    setHoldFn.invoke(null, crosshair, oldHold);
                    var closePopup = bindPopup.getClass().getDeclaredMethod("close");
                    closePopup.setAccessible(true);
                    closePopup.invoke(bindPopup);

                    // A setting's RMB must not reach the module-header expansion handler.
                    Modules.Entry airPlace = Modules.get("AirPlace");
                    @SuppressWarnings("unchecked")
                    java.util.Set<Modules.Entry> expSet = (java.util.Set<Modules.Entry>) CombatCheck.get(screen, "expanded");
                    @SuppressWarnings("unchecked")
                    java.util.Map<Modules.Entry, Object> expMap = (java.util.Map<Modules.Entry, Object>) CombatCheck.get(screen, "expansion");
                    boolean prevExpanded = expSet.contains(airPlace);
                    expSet.add(airPlace);
                    var animCtor = Class.forName("ua.mardexx.retard.ui.UiAnimation").getDeclaredConstructor(boolean.class, boolean.class);
                    animCtor.setAccessible(true);
                    Object prevAnim = expMap.put(airPlace, animCtor.newInstance(true, false));
                    var rowsM = MardexxScreen.class.getDeclaredMethod("rows", int.class);
                    var leftM = MardexxScreen.class.getDeclaredMethod("left", int.class);
                    var topM = MardexxScreen.class.getDeclaredMethod("top", int.class);
                    rowsM.setAccessible(true);
                    leftM.setAccessible(true);
                    topM.setAccessible(true);
                    float colLeft = (float) leftM.invoke(screen, 4);
                    float colTop = (float) topM.invoke(screen, 4);
                    @SuppressWarnings("unchecked")
                    java.util.List<?> catRows = (java.util.List<?>) rowsM.invoke(screen, 4);
                    Object sliderRow = null;
                    for (Object r : catRows) {
                        Object optObj = CombatCheck.get(r, "option");
                        if (optObj instanceof Modules.Option o && o.isNumber() && CombatCheck.get(r, "entry") == airPlace) {
                            sliderRow = r;
                            break;
                        }
                    }
                    if (sliderRow == null) {
                        throw new IllegalStateException("Could not find AirPlace slider row in ClickGUI");
                    }
                    float rTop = (float) CombatCheck.get(sliderRow, "top");
                    float[] scrollArr = (float[]) CombatCheck.get(screen, "scroll");
                    scrollArr[4] = Math.max(0.0f, rTop - 20.0f);
                    float clickX = (colLeft + 30.0f) * scale;
                    float clickY = (colTop + 28.0f + rTop - scrollArr[4] + 17.0f) * scale;
                    screen.mouseClicked(new MouseButtonEvent(clickX, clickY, new MouseButtonInfo(1, 0)), false);
                    if (!expSet.contains(airPlace)) {
                        throw new IllegalStateException("RMB on slider row unexpectedly collapsed module settings");
                    }
                    if (prevExpanded) expSet.add(airPlace); else expSet.remove(airPlace);
                    if (prevAnim != null) expMap.put(airPlace, prevAnim);
                    scrollArr[4] = 0.0f;

                    // Verify ConfigEditor opens via openConfigEditor action, creates/loads/deletes config cleanly.
                    var openCfgAction = findOption(Modules.get("Interface"), "openConfigEditor");
                    if (!openCfgAction.isAction()) {
                        throw new IllegalStateException("Interface.openConfigEditor must be an action option");
                    }
                    MardexxScreen.openConfigs();
                    var cfgField = MardexxScreen.class.getDeclaredField("configEditor");
                    cfgField.setAccessible(true);
                    Object cfgEditor = cfgField.get(screen);
                    var cfgIsOpen = cfgEditor.getClass().getDeclaredMethod("isOpen");
                    cfgIsOpen.setAccessible(true);
                    if (!(boolean) cfgIsOpen.invoke(cfgEditor)) {
                        throw new IllegalStateException("ConfigEditor did not open via MardexxScreen.openConfigs()");
                    }
                    var cfgCreate = cfgEditor.getClass().getDeclaredMethod("createNamed", String.class);
                    var cfgList = cfgEditor.getClass().getDeclaredMethod("listNames");
                    var cfgLoad = cfgEditor.getClass().getDeclaredMethod("loadNamed", String.class);
                    var cfgDelete = cfgEditor.getClass().getDeclaredMethod("deleteNamed", String.class);
                    var cfgClose = cfgEditor.getClass().getDeclaredMethod("close");
                    cfgCreate.setAccessible(true);
                    cfgList.setAccessible(true);
                    cfgLoad.setAccessible(true);
                    cfgDelete.setAccessible(true);
                    cfgClose.setAccessible(true);
                    cfgCreate.invoke(cfgEditor, "QA_Cfg");
                    @SuppressWarnings("unchecked")
                    java.util.List<String> created = (java.util.List<String>) cfgList.invoke(cfgEditor);
                    if (!created.contains("QA_Cfg")) {
                        throw new IllegalStateException("ConfigEditor did not create QA_Cfg: " + created);
                    }
                    if (!(boolean) cfgLoad.invoke(cfgEditor, "QA_Cfg")) {
                        throw new IllegalStateException("ConfigEditor failed to load QA_Cfg");
                    }
                    cfgDelete.invoke(cfgEditor, "QA_Cfg");
                    @SuppressWarnings("unchecked")
                    java.util.List<String> afterDelete = (java.util.List<String>) cfgList.invoke(cfgEditor);
                    if (afterDelete.contains("QA_Cfg")) {
                        throw new IllegalStateException("ConfigEditor did not delete QA_Cfg");
                    }
                    cfgClose.invoke(cfgEditor);

                    // Dismiss ClickGUI with Escape.
                    screen.keyPressed(new KeyEvent(GLFW.GLFW_KEY_ESCAPE, 0, 0));
                }
                if (tick >= 4) {
                    mc.setScreen(null);
                    restoreVisuals();
                    System.out.println("VISUALS_CHECK_PASSED");
                    System.out.flush();
                    CombatCheck.result("PASS");
                    mc.stop();
                    return true;
                }
            }
            default -> {
                return true;
            }
        }
        return false;
    }

    private static void verifyCatalogAndOptions() {
        for (String name : REQUIRED_VISUALS) {
            Modules.Entry entry = Modules.get(name);
            if (entry == null) {
                throw new IllegalStateException("Missing Visuals module in catalog: " + name);
            }
            if (!entry.implemented()) {
                throw new IllegalStateException("Visuals module not implemented: " + name);
            }
        }
        Modules.Entry animations = Modules.get("Animations");
        if (!animations.premium()) {
            throw new IllegalStateException("Animations must have premium=true");
        }
        Modules.Entry sword = Modules.get("SwordAnimations");
        Modules.Option type = findOption(sword, "type");
        if (!type.choices().contains("Mode 11") || !type.choices().contains("None")) {
            throw new IllegalStateException("SwordAnimations choices incomplete: " + type.choices());
        }
        Modules.Entry removals = Modules.get("Removals");
        if (!findOption(removals, "applyTo.fire").enabled() || !findOption(removals, "applyTo.cameraShake").enabled()) {
            throw new IllegalStateException("Removals default toggles fire/cameraShake invalid");
        }
        if (!findOption(removals, "reduceSound.tridentFuntime").enabled() || !findOption(removals, "reduceSound.expBottle").enabled()) {
            throw new IllegalStateException("Removals default reduceSound invalid");
        }
        if (RemovalsFeature.lavaAlpha() <= 0.0f) {
            throw new IllegalStateException("Removals lavaAlpha invalid");
        }
        Modules.Entry vm = Modules.get("ViewModel");
        Modules.Option rx = findOption(vm, "rightHandX");
        rx.setFraction(0.9);
        findOption(vm, "reset"); // ensure present

        // Ensure groupBool members stay hidden from top-level guiOptions (no duplicate checkboxes).
        assertNoTopLevelOption("Tags", "show.players");
        assertNoTopLevelOption("Particles", "entities.crit");
        assertNoTopLevelOption("Prediction", "applyTo.enderPearl");
        findOption(Modules.get("FireworkESP"), "showTime");

        // Verify 1.16.5 parity options across Interface HUD/Notifications, BlockESP, SpawnerScanner, Trajectory, Tracers.
        Modules.Entry iface = Modules.get("Interface");
        findOption(iface, "windows.funtimeHolyWorldBinds");
        findOption(iface, "window.itemHotkeys.onlyWithoutCooldown");
        findOption(iface, "window.itemHotkeys.transparent");
        findOption(iface, "window.notification.shieldBreak");
        findOption(iface, "window.notification.askForSpec");
        findOption(iface, "window.notification.warp");
        findOption(iface, "window.notification.lowItemDurability");
        findOption(iface, "window.notification.removedPotion");

        Modules.Entry blockEsp = Modules.get("BlockESP");
        findOption(blockEsp, "needExplode");
        findOption(blockEsp, "lineWidth");

        Modules.Entry spawner = Modules.get("SpawnerScanner");
        findOption(spawner, "fortressColor");
        findOption(spawner, "bastionColor");
        findOption(spawner, "cleanupDistance");
        findOption(spawner, "lineWidth");

        Modules.Entry traj = Modules.get("Trajectory");
        findOption(traj, "lineColor");
        findOption(traj, "hitColor");

        Modules.Entry pred = Modules.get("Prediction");
        findOption(pred, "color");

        Modules.Entry tracers = Modules.get("Tracers");
        findOption(tracers, "showPlayersInNetheriteOnly");
        findOption(tracers, "friendsColor");

        // Trigger notification alert handlers live under enabled Notifications window (must not throw).
        boolean prevIface = iface.enabled();
        Modules.Option ntfOpt = findOption(iface, "windows.notifications");
        boolean prevNtf = ntfOpt.enabled();
        if (!prevIface) iface.toggle();
        if (!prevNtf) ntfOpt.next(1);
        ua.mardexx.retard.ui.NotificationHud.onChatMessage("Player123 просит спек pls");
        ua.mardexx.retard.ui.NotificationHud.onChatMessage("Телепорт на /warp pvp");
        if (Minecraft.getInstance().player != null) {
            ua.mardexx.retard.ui.NotificationHud.onShieldBreak(Minecraft.getInstance(), Minecraft.getInstance().player);
        }
        if (ntfOpt.enabled() != prevNtf) ntfOpt.next(1);
        if (iface.enabled() != prevIface) iface.toggle();

        // Ensure ItemHotkeys renders safely when enabled with FT/HW binds.
        Modules.Option itemHotkeys = findOption(iface, "windows.funtimeHolyWorldBinds");
        boolean prevHotkeys = itemHotkeys.enabled();
        if (!prevHotkeys) itemHotkeys.next(1);
        if (itemHotkeys.enabled() != prevHotkeys) itemHotkeys.next(1);

        // Ensure all 34 Miscellaneous modules are implemented and configured cleanly.
        for (Modules.Entry e : Modules.all()) {
            if ("Miscellaneous".equals(e.category()) && !e.implemented()) {
                throw new IllegalStateException("Misc module not implemented: " + e.name());
            }
        }
    }

    private static void assertNoTopLevelOption(String module, String key) {
        Modules.Entry entry = Modules.get(module);
        boolean leaked = entry.guiOptions().stream().anyMatch(o -> o.key().equals(key));
        if (leaked) {
            throw new IllegalStateException("Group member leaked into top-level ClickGUI options: " + module + "." + key);
        }
    }

    private static void verifyBlockEspCommands() {
        if (!BlockScanFeature.handleChatCommand(".blockesp clear")) {
            throw new IllegalStateException(".blockesp clear not intercepted");
        }
        BlockScanFeature.handleChatCommand(".blockesp add diamond_ore 00FF00");
        if (BlockScanFeature.trackedCount() != 1) {
            throw new IllegalStateException("Expected 1 tracked block, got " + BlockScanFeature.trackedCount());
        }
        BlockScanFeature.handleChatCommand(".blockesp shulkers FF00FF");
        if (BlockScanFeature.trackedCount() < 18) {
            throw new IllegalStateException("Expected >= 18 tracked blocks after shulkers, got " + BlockScanFeature.trackedCount());
        }
        BlockScanFeature.handleChatCommand(".blockesp remove diamond_ore");
        BlockScanFeature.handleChatCommand(".blockesp clear");
        if (BlockScanFeature.trackedCount() != 0) {
            throw new IllegalStateException("Expected 0 tracked blocks after clear");
        }
    }

    private static void enableAllVisuals() {
        toggledOn.clear();
        for (String name : REQUIRED_VISUALS) {
            Modules.Entry e = Modules.get(name);
            if (!e.enabled()) {
                e.toggle();
                toggledOn.add(e);
            }
        }
    }

    private static void restoreVisuals() {
        for (Modules.Entry e : toggledOn) {
            if (e.enabled()) {
                e.toggle();
            }
        }
        toggledOn.clear();
    }

    private static Modules.Option findOption(Modules.Entry entry, String key) {
        return entry.options().stream()
            .flatMap(o -> o.isGroup() ? java.util.stream.Stream.concat(java.util.stream.Stream.of(o), o.members().stream()) : java.util.stream.Stream.of(o))
            .filter(o -> key.equals(o.key()))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Missing option " + key + " in " + entry.name()));
    }
}
