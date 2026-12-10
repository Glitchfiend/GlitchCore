/*******************************************************************************
 * Copyright 2023, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package glitchcore.fabric.mixin.client;

import glitchcore.fabric.gui.IExtendedGuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class MixinSlotWidget
{
    @Shadow @Final
    private Slot slot;

    @Inject(method="extractTooltipForNextRenderPass", at=@At(value = "HEAD"))
    public void onPreExtractTooltip(GuiGraphicsExtractor guiGraphics, CallbackInfo ci)
    {
        ((IExtendedGuiGraphics)guiGraphics).setCurrentTooltipStack(this.slot != null ? this.slot.getItem() : ItemStack.EMPTY);
    }

    @Inject(method="extractTooltipForNextRenderPass", at=@At(value = "TAIL"))
    public void onPostExtractTooltip(GuiGraphicsExtractor guiGraphics, CallbackInfo ci)
    {
        ((IExtendedGuiGraphics)guiGraphics).setCurrentTooltipStack(ItemStack.EMPTY);
    }
}
