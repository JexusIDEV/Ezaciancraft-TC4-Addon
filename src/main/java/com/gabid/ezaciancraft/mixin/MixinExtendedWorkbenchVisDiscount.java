package com.gabid.ezaciancraft.mixin;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.gabid.ezaciancraft.common.blocks.container.ContainerExtendedArcaneWorkbench;
import com.gabid.ezaciancraft.config.EzacianCraftConfiguration;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.wands.ItemWandCasting;

/// @apiNote Gives any wand/staff placed in the extended arcane workbench an extra base vis discount when crafting,
/// stacking with the wand's own cost modifier and the player's existing discounts. The percentage is configured by
/// [EzacianCraftConfiguration#extraDiscountWorkbenchValue] (default 5%).
@Mixin(value = ItemWandCasting.class, remap = false)
public class MixinExtendedWorkbenchVisDiscount {

    @Inject(method = "getConsumptionModifier", at = @At("RETURN"), cancellable = true)
    private void applyExtendedWorkbenchDiscount(ItemStack is, EntityPlayer player, Aspect aspect, boolean crafting,
        CallbackInfoReturnable<Float> cir) {
        if (!crafting || player == null) {
            return;
        }

        Container openContainer = player.openContainer;
        if (!(openContainer instanceof ContainerExtendedArcaneWorkbench)) {
            return;
        }

        // Slot 1 is the wand/staff slot of the extended arcane workbench.
        if (openContainer.getSlot(1) == null || !openContainer.getSlot(1)
            .getHasStack()) {
            return;
        }

        float discount = EzacianCraftConfiguration.extraDiscountWorkbenchValue / 100.0F;
        cir.setReturnValue(Math.max(cir.getReturnValue() - discount, 0.01F));
    }
}
