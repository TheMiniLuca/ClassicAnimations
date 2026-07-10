package io.github.theminiluca.animation.client.mixin;

import io.github.theminiluca.animation.client.ClassicAnimationState;
import io.github.theminiluca.animation.client.state.ClassicAvatarRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void animation$extractClassicRenderState(Avatar avatar, AvatarRenderState renderState, float partialTick, CallbackInfo callbackInfo) {
        ClassicAvatarRenderState classicState = (ClassicAvatarRenderState) renderState;
        classicState.animation$setSwordBlocking(false, null);

        LocalPlayer player = Minecraft.getInstance().player;
        if (avatar != player) {
            return;
        }

        if (ClassicAnimationState.isSwordBlocking(player, InteractionHand.MAIN_HAND)) {
            classicState.animation$setSwordBlocking(true, player.getMainArm());
        } else if (ClassicAnimationState.isSwordBlocking(player, InteractionHand.OFF_HAND)) {
            classicState.animation$setSwordBlocking(true, player.getMainArm().getOpposite());
        }
    }
}
