package dev.liquidglass.mixin;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Uses Minecraft's native GUI blur pass for item and widget tooltips.
 * The vanilla tooltip text, item icons and layout are left untouched.
 */
@Mixin(DrawContext.class)
public abstract class DrawContextMixin {
    @Inject(
        method = "drawTooltipImmediately(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;Lnet/minecraft/util/Identifier;)V",
        at = @At("HEAD")
    )
    private void liquidglass$blurTooltipBackground(TextRenderer textRenderer,
                                                   List<TooltipComponent> components,
                                                   int x, int y,
                                                   TooltipPositioner positioner,
                                                   Identifier texture,
                                                   CallbackInfo ci) {
        if (!components.isEmpty()) {
            ((DrawContext) (Object) this).applyBlur();
        }
    }
}
