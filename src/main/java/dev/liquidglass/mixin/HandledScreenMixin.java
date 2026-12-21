package dev.liquidglass.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the opaque vanilla container plate with a translucent glass panel.
 * Slot rendering and all interaction logic remain vanilla.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
    @Shadow protected int x;
    @Shadow protected int y;
    @Shadow protected int backgroundWidth;
    @Shadow protected int backgroundHeight;

    @Inject(method = "render", at = @At("HEAD"))
    private void liquidglass$blurWorldBehindScreen(DrawContext context, int mouseX,
                                                    int mouseY, float delta,
                                                    CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            client.gameRenderer.renderBlur();
        }
    }

    @Redirect(
        method = "renderMain",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawBackground(Lnet/minecraft/client/gui/DrawContext;FII)V"
        )
    )
    private void liquidglass$replaceVanillaPanel(HandledScreen<?> screen,
                                                  DrawContext context, float delta,
                                                  int mouseX, int mouseY) {
        int left = x - 7;
        int top = y - 7;
        int width = backgroundWidth + 14;
        int height = backgroundHeight + 14;

        // Soft shadow, cool frosted tint, and a restrained glass rim.
        roundedFill(context, left + 2, top + 3, width, height, 11, 0x40202D3C);
        roundedFill(context, left, top, width, height, 11, 0xA83A5268);
        roundedFill(context, left + 1, top + 1, width - 2, height - 2, 10, 0x263F5B73);

        context.fill(left + 12, top + 1, left + width - 12, top + 2, 0x72FFFFFF);
        context.fill(left + 7, top + 4, left + 8, top + height - 7, 0x28FFFFFF);
        context.fill(left + 12, top + height - 2, left + width - 12, top + height - 1, 0x35FFFFFF);
        context.fill(left + 10, top + 4, left + width - 10, top + 5, 0x20FFFFFF);
    }

    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void liquidglass$drawGlassSlot(DrawContext context, Slot slot,
                                           int mouseX, int mouseY,
                                           CallbackInfo ci) {
        int slotX = slot.x;
        int slotY = slot.y;
        roundedFill(context, slotX - 1, slotY - 1, 18, 18, 3, 0x66304459);
        context.fill(slotX + 3, slotY - 1, slotX + 15, slotY, 0x42FFFFFF);
        context.fill(slotX + 3, slotY + 16, slotX + 15, slotY + 17, 0x24FFFFFF);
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
