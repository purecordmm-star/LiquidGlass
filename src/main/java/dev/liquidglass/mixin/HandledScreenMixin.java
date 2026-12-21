package dev.liquidglass.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Styles slots in every vanilla HandledScreen (inventory, crafting,
 * chests, furnaces, anvils, grindstones, smithing tables and more).
 * Only rendering is changed; slot handlers and click behavior stay vanilla.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
    @Inject(
        method = "drawSlot",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawItem(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
            shift = At.Shift.BEFORE,
            ordinal = 0
        )
    )
    private void liquidglass$drawGlassSlot(DrawContext context, Slot slot,
                                           int mouseX, int mouseY,
                                           CallbackInfo ci) {
        int x = slot.x;
        int y = slot.y;
        glassPanel(context, x - 1, y - 1, 18, 18);
    }

    private static void glassPanel(DrawContext context, int x, int y, int width, int height) {
        roundedFill(context, x, y, width, height, 3, 0x665B6875);
        context.fill(x + 3, y, x + width - 3, y + 1, 0x29FFFFFF);
        context.fill(x + 2, y + 1, x + width - 2, y + 2, 0x12FFFFFF);
        context.fill(x + 3, y + height - 1, x + width - 3, y + height, 0x30FFFFFF);
    }

    private static void roundedFill(DrawContext context, int x, int y,
                                    int width, int height, int radius, int color) {
        for (int row = 0; row < height; row++) {
            int inset = row < radius
                ? radius - 1 - row
                : (row >= height - radius ? row - (height - radius) : 0);
            context.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
        }
    }
}
