package io.github.theminiluca.animation.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;

public final class ClassicSwingState {
    private static final int SWING_DURATION_TICKS = 6;

    private static float prevSwingProgress;
    private static float swingProgress;
    private static int swingProgressTicks;
    private static boolean swinging;

    private ClassicSwingState() {
    }

    public static void tick(Minecraft minecraft) {
        prevSwingProgress = swingProgress;

        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || !isEnabled()) {
            reset();
            return;
        }

        if (shouldStartSwing(minecraft, player)) {
            swinging = true;
            swingProgressTicks = -1;
        }

        if (swinging) {
            swingProgressTicks++;
            if (swingProgressTicks >= SWING_DURATION_TICKS) {
                swingProgressTicks = 0;
                swinging = false;
            }
        } else {
            swingProgressTicks = 0;
        }

        swingProgress = (float) swingProgressTicks / (float) SWING_DURATION_TICKS;
    }

    public static boolean isSwinging() {
        return isEnabled() && swinging;
    }

    public static float getSwingProgress(float partialTick) {
        if (!isSwinging()) {
            return swingProgress;
        }

        float progress = swingProgress - prevSwingProgress;
        if (progress < 0.0F) {
            progress++;
        }
        return prevSwingProgress + progress * partialTick;
    }

    private static boolean shouldStartSwing(Minecraft minecraft, LocalPlayer player) {
        if (!minecraft.options.keyAttack.isDown()) {
            return false;
        }

        boolean usePunching = ClassicAnimationState.isUsePunching(minecraft);
        boolean blocking = ClassicAnimationState.isSwordBlocking(player, InteractionHand.MAIN_HAND)
                || ClassicAnimationState.isSwordBlocking(player, InteractionHand.OFF_HAND);
        boolean consuming = player.isUsingItem() && ClassicAnimationState.isConsumable(player.getUseItem());
        return usePunching && (blocking || consuming) && (!swinging || swingProgressTicks >= SWING_DURATION_TICKS / 2 || swingProgressTicks < 0);
    }

    private static boolean isEnabled() {
        return ClassicAnimationOptions.oldBlockHit() || ClassicAnimationOptions.oldEating();
    }

    private static void reset() {
        swingProgress = 0.0F;
        prevSwingProgress = 0.0F;
        swingProgressTicks = 0;
        swinging = false;
    }
}
