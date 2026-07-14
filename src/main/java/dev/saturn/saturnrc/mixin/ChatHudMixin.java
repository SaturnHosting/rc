package dev.saturn.saturnrc.mixin;

import dev.saturn.saturnrc.modules.RCModule;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import org.jetbrains.annotations.Nullable;

@Mixin(ChatComponent.class)
public abstract class ChatHudMixin {

    @Inject(
        method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageSource;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void onAddMessage(
        Component message,
        @Nullable MessageSignature signature,
        GuiMessageSource source,
        @Nullable GuiMessageTag tag,
        CallbackInfo ci
    ) {
        RCModule rcModule = Modules.get().get(RCModule.class);

        if (rcModule != null
            && rcModule.isActive()
            && rcModule.normalMessages.get()
            && message.getString().contains("»")) {
            ci.cancel();
        }
    }
}
