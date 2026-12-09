package cz.krelox.large_meals.data;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.block.LMBlocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.ModTags;

public class LMBlockTagsProvider extends BlockTagsProvider {
    public LMBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, LargeMeals.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Blocks.FEASTS).add(LMBlocks.OMURICE_BLOCK.get(), LMBlocks.MUSHROOM_POT_PIE_BLOCK.get(), LMBlocks.ROASTED_MUTTON_RACK_BLOCK.get());
        tag(ModTags.Blocks.PIES).add(LMBlocks.MUSHROOM_POT_PIE_BLOCK.get());
    }
}
