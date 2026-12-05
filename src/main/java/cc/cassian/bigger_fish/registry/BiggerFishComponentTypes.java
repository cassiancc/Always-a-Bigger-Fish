package cc.cassian.bigger_fish.registry;

import cc.cassian.bigger_fish.BiggerFishMod;
import cc.cassian.bigger_fish.components.FishSize;
import cc.cassian.bigger_fish.components.FishingLoot;
import cc.cassian.bigger_fish.components.HookEffects;
import net.minecraft.core.component.DataComponentType;

public class BiggerFishComponentTypes {

    public static final DataComponentType<FishSize> SIZE = BiggerFishMod.REGISTRY.registerComponentType("size",
            (builder) -> builder.persistent(FishSize.CODEC).networkSynchronized(FishSize.STREAM_CODEC));

    public static final DataComponentType<FishingLoot> FISHING_LOOT = BiggerFishMod.REGISTRY.registerComponentType("fishing_loot_table",
            (builder) -> builder.persistent(FishingLoot.CODEC).networkSynchronized(FishingLoot.STREAM_CODEC));

    public static final DataComponentType<HookEffects> HOOK_EFFECTS = BiggerFishMod.REGISTRY.registerComponentType("hook_effects",
            (builder) -> builder.persistent(HookEffects.CODEC).networkSynchronized(HookEffects.STREAM_CODEC));

    public static void touch() {

    }
}
