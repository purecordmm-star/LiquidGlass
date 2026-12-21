package dev.liquidglass.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds a restrained frosted-glass plate behind each slot.
 * Since this targets the common HandledScreen base class, it covers vanilla
 * inventory, crafting, storage and workstation screens without changing
 * their handlers or click behavior.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void liquidglass$drawGlassSlot(DrawContext context, Slot slot,
                                           int mouseX, int mouseY,
                                           CallbackInfo ci) {
        int x = slot.x;
        int y = slot.y;

        // Soft neutral glass; intentionally low contrast to keep item icons clear.
        roundedPanel(context, x - 1, y - 1, 18, 18, 3, 0x665B6875);
        // A very subtle upper edge gives the surface a glass-like highlight.
        context.fill(x + 3, y, x + 14, y + 1, 0x269FFFFFF);
        // Fine neutral outline, without neon or glow.
        roundedOutline(context, x - 1, y - 1, 18, 18, 3, 0x3FFFFFFF);
    }

    private static void roundedPanel(DrawContext context, int x, int y,
                                     int width, int height, int radius, int color) {
        for (int row = 0; row < height; row++) {
            int inset = row < radius
                    ? radius - 1 - row
                    : (row >= height - radius ? row - (height - radius) : 0);
            context.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
        }
    }

    private static void roundedOutline(DrawContext context, int x, int y,
                                       int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + 1, color);
        context.fill(x + radius, y + height - 1, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + 1, y + height - radius, color);
        context.fill(x + width - 1, y + radius, x + width, y + height - radius, color);
    }
}
