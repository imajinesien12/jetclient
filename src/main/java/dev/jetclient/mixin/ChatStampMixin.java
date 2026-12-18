package dev.jetclient.mixin;

import dev.jetclient.module.ModuleManager;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Chat RP: menambah timestamp [HH:mm] di depan setiap pesan. */
@Mixin(ChatHud.class)
public class ChatStampMixin {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");

    @ModifyVariable(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
            at = @At("HEAD"), argsOnly = true)
    private Text jet$stamp(Text message) {
        if (!ModuleManager.isOn("chat")) return message;
        return Text.literal("[" + LocalTime.now().format(FMT) + "] ").formatted(Formatting.GRAY).append(message);
    }
}
