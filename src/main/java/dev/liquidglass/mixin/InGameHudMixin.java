package dev.liquidglass.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Inject(method = "renderHotbarItem", at = @At("HEAD"))
    private void liquidglass$hotbarGlass(DrawContext context, int x, int y,
                                         RenderTickCounter tickCounter, PlayerEntity player,
                                         ItemStack stack, int seed, CallbackInfo ci) {
        roundedFill(context, x - 1, y - 1, 18, 18, 3, 0x665B6875);
        context.fill(x + 2, y - 1, x + 15, y, 0x29FFFFFF);
        context.fill(x + 2, y + 16, x + 15, y + 17, 0x30FFFFFF);
    }

    private static void roundedFill(DrawContext context, int x, int y,
                                    int width, int height, int radius, int color) {
        for (int row = 0; row < height; row++) {
            int inset = row < radius ? radius - 1 - row
                : (row >= height - radius ? row - (height - radius) : 0);
            context.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
        }
    }
}
