package io.github.theminiluca.animation.client.mixin;

import io.github.theminiluca.animation.client.state.ClassicAvatarRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public abstract class AvatarRenderStateMixin implements ClassicAvatarRenderState {
    @Unique
    private boolean animation$swordBlocking;

    @Unique
    private HumanoidArm animation$swordBlockingArm = HumanoidArm.RIGHT;

    @Override
    public boolean animation$isSwordBlocking() {
        return this.animation$swordBlocking;
    }

    @Override
    public HumanoidArm animation$getSwordBlockingArm() {
        return this.animation$swordBlockingArm;
    }

    @Override
    public void animation$setSwordBlocking(boolean swordBlocking, HumanoidArm arm) {
        this.animation$swordBlocking = swordBlocking;
        if (arm != null) {
            this.animation$swordBlockingArm = arm;
        }
    }
}
