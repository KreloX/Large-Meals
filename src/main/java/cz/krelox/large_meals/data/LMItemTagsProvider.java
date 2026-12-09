package cz.krelox.large_meals.data;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.item.LMItems;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.ModTags;

public class LMItemTagsProvider extends ItemTagsProvider {
    public LMItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, LargeMeals.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.MEALS).add(LMItems.COD_DELUXE.get(), LMItems.HEARTY_LUNCH.get(), LMItems.CHICKEN_CURRY.get(), LMItems.PASTA_WITH_MUSHROOM_SAUCE.get());
        tag(ModTags.Items.SWEETS).add(LMItems.SWEET_BERRY_CUSTARD.get(), LMItems.RICE_PUDDING.get());
        tag(ModTags.Items.FEASTS).add(LMItems.OMURICE_BLOCK.get(), LMItems.MUSHROOM_POT_PIE_BLOCK.get(), LMItems.ROASTED_MUTTON_RACK_BLOCK.get());

        tag(Tags.Items.FOODS_EDIBLE_WHEN_PLACED).add(LMItems.OMURICE_BLOCK.get(), LMItems.MUSHROOM_POT_PIE_BLOCK.get(), LMItems.ROASTED_MUTTON_RACK_BLOCK.get());
        tag(Tags.Items.FOODS_SOUP).add(LMItems.PUFFERFISH_BROTH.get(), LMItems.POTATO_SOUP.get(), LMItems.RED_SOUP.get(), LMItems.TOMATO_EGG_SOUP.get());
        tag(Tags.Items.FOODS_PIE).add(LMItems.MUSHROOM_POT_PIE.get());
    }
}
