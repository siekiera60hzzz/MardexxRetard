package ua.mardexx.retard.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.commands.ClientCommands;

@Mixin(CommandSuggestions.class)
abstract class CommandSuggestionsMixin {
    @Shadow @Final private EditBox input;
    @Shadow @Final private boolean commandsOnly;

    @WrapOperation(method = "updateCommandInfo", at = @At(value = "INVOKE", target = "Lcom/mojang/brigadier/StringReader;peek()C", remap = false))
    private char mardexx$acceptDotPrefix(StringReader reader, Operation<Character> original) {
        char c = original.call(reader);
        if (!this.commandsOnly && ClientCommands.isCommandPrefix(c)) {
            return '/';
        }
        return c;
    }

    @WrapOperation(method = "updateCommandInfo", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;getCommands()Lcom/mojang/brigadier/CommandDispatcher;"))
    private CommandDispatcher<ClientSuggestionProvider> mardexx$dotDispatcher(ClientPacketListener listener, Operation<CommandDispatcher<ClientSuggestionProvider>> original) {
        if (!this.commandsOnly && ClientCommands.startsWithPrefix(this.input.getValue())) {
            return ClientCommands.dispatcher();
        }
        return original.call(listener);
    }
}

@Mixin(Screen.class)
abstract class CommandClickMixin {
    @Inject(method = "clickCommandAction", at = @At("HEAD"), cancellable = true)
    private static void mardexx$handleDotClick(LocalPlayer player, String command, Screen screen, CallbackInfo ci) {
        if (ClientCommands.startsWithPrefix(command)) {
            ClientCommands.executeLocalClick(command);
            ci.cancel();
        }
    }
}
