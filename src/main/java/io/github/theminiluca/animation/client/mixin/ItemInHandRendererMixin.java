package io.github.theminiluca.animation.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.theminiluca.animation.client.ClassicAnimationOptions;
import io.github.theminiluca.animation.client.ClassicAnimationState;
import io.github.theminiluca.animation.client.ClassicSwingState;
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
    private float mainHandHeight;

    @Shadow
    private float offHandHeight;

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
        if (ClassicAnimationState.shouldSkipReequip(this.minecraft.player, hand)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void animation$stabilizeSwordBlockEquip(CallbackInfo callbackInfo) {
        LocalPlayer player = this.minecraft.player;
        if (ClassicAnimationState.isSwordBlocking(player, InteractionHand.MAIN_HAND)) {
            this.mainHandHeight = 1.0F;
        }
        if (ClassicAnimationState.isSwordBlocking(player, InteractionHand.OFF_HAND)) {
            this.offHandHeight = 1.0F;
        }
    }

    @Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void animation$applyUsePunchingSwing(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand, float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight, CallbackInfo callbackInfo) {
        if (!ClassicAnimationOptions.oldEating()
                || !player.isUsingItem()
                || player.getUsedItemHand() != hand
                || !ClassicAnimationState.isConsumable(stack)
                || !ClassicAnimationState.isUsePunching(this.minecraft)) {
            return;
        }

        HumanoidArm arm = hand == InteractionHand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        float classicSwingProgress = ClassicSwingState.isSwinging() ? ClassicSwingState.getSwingProgress(partialTick) : swingProgress;
        this.applyItemArmAttackTransform(poseStack, arm, classicSwingProgress);
    }

    @Inject(method = "renderArmWithItem", at = @At("HEAD"), cancellable = true)
    private void animation$renderSwordBlock(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand, float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int packedLight, CallbackInfo callbackInfo) {
        LocalPlayer localPlayer = this.minecraft.player;
        if (player != localPlayer) {
            return;
        }

        HumanoidArm arm = hand == InteractionHand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        boolean rightArm = arm == HumanoidArm.RIGHT;
        if (!ClassicAnimationState.isSwordBlocking(localPlayer, hand)) {
            return;
        }

        float classicSwingProgress = ClassicSwingState.isSwinging() ? ClassicSwingState.getSwingProgress(partialTick) : swingProgress;
        poseStack.pushPose();
        this.applyItemArmTransform(poseStack, arm, equipProgress);
        this.applyItemArmAttackTransform(poseStack, arm, classicSwingProgress);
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
