package cc.cassian.bigger_fish.registry;

import cc.cassian.bigger_fish.BiggerFishMod;
import net.minecraft.sounds.SoundEvent;

public class BiggerFishSoundEvents {
    public static final SoundEvent LEECH_THROW = BiggerFishMod.REGISTRY.registerSoundEvent("entity.leech.throw");
    public static final SoundEvent GRAPPLING_HOOK_TIGHTEN = BiggerFishMod.REGISTRY.registerSoundEvent("entity.player.grappling_hook.tighten");

    public static void touch() {

    }
}
