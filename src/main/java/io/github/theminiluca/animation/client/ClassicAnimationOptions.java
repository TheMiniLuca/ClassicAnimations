package io.github.theminiluca.animation.client;

public final class ClassicAnimationOptions {
    private static boolean oldSwordBlock = true;
    private static boolean oldBlockHit = true;
    private static boolean itemUseNoReequip = true;
    private static boolean oldItemPosition = true;
    private static boolean oldBow = true;
    private static boolean oldRod = true;
    private static boolean oldEating = true;

    private ClassicAnimationOptions() {
    }

    public static boolean oldSwordBlock() {
        return oldSwordBlock;
    }

    public static boolean oldBlockHit() {
        return oldBlockHit;
    }

    public static boolean itemUseNoReequip() {
        return itemUseNoReequip;
    }

    public static boolean oldItemPosition() {
        return oldItemPosition;
    }

    public static boolean oldBow() {
        return oldBow;
    }

    public static boolean oldRod() {
        return oldRod;
    }

    public static boolean oldEating() {
        return oldEating;
    }
}
