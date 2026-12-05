package cc.cassian.bigger_fish.mixin;

import cc.cassian.bigger_fish.DataAttachments;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ItemEntity.class)
public class FireproofItemEntityMixin {
    @WrapMethod(method = "fireImmune")
    private boolean fireproofItems(Operation<Boolean> original) {
        var itemEntity = (ItemEntity) (Object) this;
        return DataAttachments.isFireproof(itemEntity) || original.call();
    }
}
