package cc.cassian.bigger_fish.registry;

import cc.cassian.bigger_fish.BiggerFishMod;
import cc.cassian.bigger_fish.blocks.FishBarrelBlock;
import cc.cassian.bigger_fish.blocks.FishTrapBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class BiggerFishBlocks {
	public static final Block FISH_BARREL = BiggerFishMod.REGISTRY.registerBlock("fish_barrel", FishBarrelBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL));
	public static final Block FISH_TRAP = BiggerFishMod.REGISTRY.registerBlock("fish_trap", FishTrapBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL).randomTicks().noOcclusion());

	public static void touch() {

	}
}
