package io.github.theminiluca.animation.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ClassicAnimationState {
    private ClassicAnimationState() {
    }

    public static boolean isSwordBlocking(LocalPlayer player, InteractionHand hand) {
        if (player == null || hand == null) {
            return false;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.options.keyUse.isDown()) {
            return false;
        }

        ItemStack stack = player.getItemInHand(hand);
        return stack.is(Items.WOODEN_SWORD)
                || stack.is(Items.STONE_SWORD)
                || stack.is(Items.IRON_SWORD)
                || stack.is(Items.GOLDEN_SWORD)
                || stack.is(Items.DIAMOND_SWORD)
                || stack.is(Items.NETHERITE_SWORD);
    }
}
