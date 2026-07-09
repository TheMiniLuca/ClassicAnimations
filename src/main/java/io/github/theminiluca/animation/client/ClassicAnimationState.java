package io.github.theminiluca.animation.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;

public final class ClassicAnimationState {
    private ClassicAnimationState() {
    }

    public static boolean isSwordBlocking(LocalPlayer player, InteractionHand hand) {
        if (!ClassicAnimationOptions.oldSwordBlock() || player == null || hand == null) {
            return false;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.options.keyUse.isDown()) {
            return false;
        }

        return isSword(player.getItemInHand(hand));
    }

    public static boolean shouldSkipReequip(LocalPlayer player, InteractionHand hand) {
        return ClassicAnimationOptions.itemUseNoReequip()
                && ClassicAnimationOptions.oldSwordBlock()
                && player != null
                && hand != null
                && isSword(player.getItemInHand(hand));
    }

    public static boolean isUsePunching(Minecraft minecraft) {
        return minecraft.player != null
                && minecraft.options.keyUse.isDown()
                && minecraft.options.keyAttack.isDown()
                && minecraft.hitResult != null
                && minecraft.hitResult.getType() == HitResult.Type.BLOCK;
    }

    public static boolean isSword(ItemStack stack) {
        return stack.is(Items.WOODEN_SWORD)
                || stack.is(Items.STONE_SWORD)
                || stack.is(Items.IRON_SWORD)
                || stack.is(Items.GOLDEN_SWORD)
                || stack.is(Items.DIAMOND_SWORD)
                || stack.is(Items.NETHERITE_SWORD);
    }

    public static boolean isConsumable(ItemStack stack) {
        ItemUseAnimation animation = stack.getUseAnimation();
        return animation == ItemUseAnimation.EAT || animation == ItemUseAnimation.DRINK;
    }
}
