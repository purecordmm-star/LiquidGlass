package dev.liquidglass.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds a translucent glass surface after each vanilla container background
 * has been drawn. Slot rendering and all interaction logic remain vanilla.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
    @Shadow protected int x;
    @Shadow protected int y;
    @Shadow protected int backgroundWidth;
    @Shadow protected int backgroundHeight;

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawBackground(Lnet/minecraft/client/gui/DrawContext;FII)V",
            shift = At.Shift.AFTER
        )
    )
    private void liquidglass$glassContainerSurface(DrawContext context, int mouseX,
                                                    int mouseY, float delta,
                                                    CallbackInfo ci) {
        int left = x - 5;
        int top = y - 5;
        int width = backgroundWidth + 10;
        int height = backgroundHeight + 10;

        roundedFill(context, left + 2, top + 3, width - 4, height - 4, 8, 0x38283D54);
        roundedFill(context, left, top, width, height, 8, 0x302E455C);

        // Restrained glass reflections and a fine cool-toned rim.
        context.fill(left + 9, top + 1, left + width - 9, top + 2, 0x45FFFFFF);
        context.fill(left + 5, top + 3, left + 7, top + height - 5, 0x18FFFFFF);
        context.fill(left + 9, top + height - 2, left + width - 9, top + height - 1, 0x2AFFFFFF);
        context.fill(left + 4, top + 3, left + width - 4, top + 4, 0x18FFFFFF);
    }

    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void liquidglass$drawGlassSlot(DrawContext context, Slot slot,
                                           int mouseX, int mouseY,
                                           CallbackInfo ci) {
        int x = slot.x;
        int y = slot.y;
        roundedFill(context, x - 1, y - 1, 18, 18, 3, 0x402A4056);
        context.fill(x + 3, y - 1, x + 15, y, 0x32FFFFFF);
        context.fill(x + 3, y + 16, x + 15, y + 17, 0x24FFFFFF);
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
