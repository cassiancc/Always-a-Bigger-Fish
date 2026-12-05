package cc.cassian.bigger_fish;

//? fabric
import cc.cassian.bigger_fish.fabric.BiggerFishFabric;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.FishingHook;

//? fabric {
import static cc.cassian.bigger_fish.fabric.BiggerFishFabric.FIREPROOF;
import static cc.cassian.bigger_fish.fabric.BiggerFishFabric.HOOK;
//?} else {
//?}

public class DataAttachments {

    public static void makeFireproof(ItemEntity itemEntity) {
        //? fabric
        itemEntity.setAttached(FIREPROOF, true);
        //? neoforge
        //itemEntity.setData(FIREPROOF, true);
    }

    public static Boolean isFireproof(ItemEntity itemEntity) {
        //? fabric
        return itemEntity.getAttachedOrElse(FIREPROOF, false);
        //? neoforge
        //return itemEntity.getExistingData(FIREPROOF).orElse(false);
    }

    public static void setHookData(FishingHook hook, String data) {
        //? fabric
        hook.setAttached(HOOK, data);
        //? neoforge
        //hook.setData(HOOK, data);
    }

    public static String getHookData(FishingHook hook) {
        //? fabric
        return hook.getAttachedOrElse(HOOK, "vanilla");
        //? neoforge
        //return hook.getExistingData(HOOK).orElse("vanilla");
    }

}
