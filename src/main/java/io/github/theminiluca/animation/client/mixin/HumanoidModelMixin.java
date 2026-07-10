package io.github.theminiluca.animation.client.mixin;

import io.github.theminiluca.animation.client.state.ClassicAvatarRenderState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin {
    @Shadow
    @Final
    public ModelPart head;

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
    private void animation$applyClassicSwordBlockPose(HumanoidRenderState renderState, CallbackInfo callbackInfo) {
        if (!(renderState instanceof ClassicAvatarRenderState classicState) || !classicState.animation$isSwordBlocking()) {
            return;
        }

        HumanoidArm arm = classicState.animation$getSwordBlockingArm();
        ModelPart armPart = arm == HumanoidArm.RIGHT ? this.rightArm : this.leftArm;
        animation$poseClassicBlockingArm(armPart, arm == HumanoidArm.RIGHT);
    }

    @Unique
    private void animation$poseClassicBlockingArm(ModelPart armPart, boolean rightArm) {
        armPart.xRot = armPart.xRot * 0.5F - 0.9424779F + Mth.clamp(this.head.xRot, -1.3962634F, 0.43633232F);
        armPart.yRot = (rightArm ? -30.0F : 30.0F) * Mth.DEG_TO_RAD + Mth.clamp(this.head.yRot, -0.5235988F, 0.5235988F);
    }
}
