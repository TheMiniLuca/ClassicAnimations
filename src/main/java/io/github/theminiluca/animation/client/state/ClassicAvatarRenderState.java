package io.github.theminiluca.animation.client.state;

import net.minecraft.world.entity.HumanoidArm;

public interface ClassicAvatarRenderState {
    boolean animation$isSwordBlocking();

    HumanoidArm animation$getSwordBlockingArm();

    void animation$setSwordBlocking(boolean swordBlocking, HumanoidArm arm);
}
