package dev.liquidglass.mixin;

import java.util.List;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public abstract class DrawContextMixin {
    @Inject(
        method = "drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;Lnet/minecraft/util/Identifier;Z)V",
        at = @At("HEAD")
    )
    private void liquidglass$tooltipGlass(TextRenderer textRenderer,
                                          List<TooltipComponent> components,
                                          int x, int y, TooltipPositioner positioner,
                                          Identifier texture, boolean focused,
                                          CallbackInfo ci) {
        if (components.isEmpty()) return;
        int width = 0;
        int height = 0;
        for (TooltipComponent component : components) {
            width = Math.max(width, component.getWidth(textRenderer));
            height += component.getHeight(textRenderer);
        }
        height += Math.max(0, components.size() - 1) * 2;
        DrawContext context = (DrawContext) (Object) this;
        roundedFill(context, x - 4, y - 4, width + 8, height + 8, 4, 0xE64B5662);
        context.fill(x, y - 3, x + width, y - 2, 0x35FFFFFF);
        context.fill(x, y + height + 2, x + width, y + height + 3, 0x24FFFFFF);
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
