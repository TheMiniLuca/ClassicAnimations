package io.github.theminiluca.animation.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.theminiluca.animation.client.ClassicAnimationState;
import io.github.theminiluca.animation.client.render.ClassicSwordBlockTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    public abstract void renderItem(net.minecraft.world.entity.LivingEntity livingEntity, ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight);

    @Shadow
    private void applyItemArmTransform(PoseStack poseStack, HumanoidArm arm, float equipProgress) {
    }

    @Shadow
    private void applyItemArmAttackTransform(PoseStack poseStack, HumanoidArm arm, float swingProgress) {
    }

    @Inject(method = "itemUsed", at = @At("HEAD"), cancellable = true)
    private void animation$skipSwordBlockReequip(InteractionHand hand, CallbackInfo callbackInfo) {
        if (ClassicAnimationState.isSwordBlocking(this.minecraft.player, hand)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderArmWithItem", at = @At("HEAD"), cancellable = true)
    private void animation$renderSwordBlock(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand, float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight, CallbackInfo callbackInfo) {
        LocalPlayer localPlayer = this.minecraft.player;
        if (player != localPlayer || !ClassicAnimationState.isSwordBlocking(localPlayer, hand)) {
            return;
        }

        HumanoidArm arm = hand == InteractionHand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        boolean rightArm = arm == HumanoidArm.RIGHT;
        poseStack.pushPose();
        this.applyItemArmTransform(poseStack, arm, equipProgress);
        this.applyItemArmAttackTransform(poseStack, arm, swingProgress);
        ClassicSwordBlockTransforms.applyFirstPersonBlock(poseStack, arm);
        this.renderItem(player,
                stack,
                rightArm ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND,
                poseStack,
                submitNodeCollector,
                packedLight);
        poseStack.popPose();
        callbackInfo.cancel();
    }
}
