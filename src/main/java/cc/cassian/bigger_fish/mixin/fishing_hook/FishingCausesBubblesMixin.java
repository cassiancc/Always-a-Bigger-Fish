package cc.cassian.bigger_fish.mixin.fishing_hook;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FishingHook.class)
public class FishingCausesBubblesMixin {
    @WrapOperation(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/material/FluidState;is(Ljava/lang/Object;)Z"))
    private boolean alwaysBubbleInFluids(FluidState instance, Object o, Operation<Boolean> original) {
        return instance.is(Fluids.LAVA) || instance.is(Fluids.WATER) || original.call(instance, o);
    }
}
