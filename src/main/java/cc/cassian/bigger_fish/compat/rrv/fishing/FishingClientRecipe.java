package cc.cassian.bigger_fish.compat.rrv.fishing;
//? if >1.21.10 {
import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewScreen;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class FishingClientRecipe implements ReliableClientRecipe {
    private final SlotContent output;
    private final String translationKey;

    //You can design your constructor to suit your needs
    public FishingClientRecipe(TagKey<Item> output) {

        //Define your inputs and outputs here
        this.output = SlotContent.of(output);
        this.translationKey = "tag." + output.location().toLanguageKey() + ".description";

    }

    //You can design your constructor to suit your needs
    public FishingClientRecipe(Item itemSupplier, Identifier id) {
        //Define your inputs and outputs here
        this.output = SlotContent.of(itemSupplier);
        this.translationKey = "item." + id.toLanguageKey() + ".description";
    }

    @Override
    public ReliableClientRecipeType getType() {
        return FishingClientRecipeType.INSTANCE; //Here you need your type's instance you created before
    }

    @Override
    public void addSlots(SlotPlacementDefinition slotPlacementDefinition) {
        slotPlacementDefinition.addItemSlot((getType().getDisplayWidth()/2)-5, 65).bindSlot(output);
    }

    @Override
    public void renderRecipe(RecipeViewScreen screen, RecipePosition recipePosition, GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
        guiGraphics.textWithWordWrap(Minecraft.getInstance().font, FormattedText.of(Language.getInstance().getOrDefault(translationKey)), 5, 5, FishingClientRecipeType.INSTANCE.getDisplayWidth()-8, ARGB.opaque(1842204), false);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(SlotContent.of(Blocks.WATER.asItem())); //Return all of your inputs here
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.output); //Return all of your outputs here
    }
}
//?}