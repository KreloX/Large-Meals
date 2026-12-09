package cz.krelox.large_meals.data;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.item.LMItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class LMLanguageProvider extends LanguageProvider {
    public LMLanguageProvider(PackOutput output) {
        super(output, LargeMeals.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(LMItems.RAW_MUTTON_RACK, "Raw Rack of Mutton");
        addItem(LMItems.COOKED_MUTTON_RACK, "Cooked Rack of Mutton");

        addItem(LMItems.PUFFERFISH_BROTH, "Pufferfish Broth");
        addItem(LMItems.POTATO_SOUP, "Potato Soup");
        addItem(LMItems.RED_SOUP, "Red Soup");
        addItem(LMItems.TOMATO_EGG_SOUP, "Tomato Egg Soup");

        addItem(LMItems.COD_DELUXE, "Cod Deluxe");
        addItem(LMItems.HEARTY_LUNCH, "Hearty Lunch");
        addItem(LMItems.CHICKEN_CURRY, "Chicken Curry");
        addItem(LMItems.PASTA_WITH_MUSHROOM_SAUCE, "Pasta with Mushroom Sauce");

        addItem(LMItems.OMURICE_BLOCK, "Omurice");
        addItem(LMItems.OMURICE, "Bowl of Omurice");
        addItem(LMItems.MUSHROOM_POT_PIE_BLOCK, "Mushroom Pot Pie");
        addItem(LMItems.MUSHROOM_POT_PIE, "Plate of Mushroom Pot Pie");
        addItem(LMItems.ROASTED_MUTTON_RACK_BLOCK, "Roasted Rack of Mutton");
        addItem(LMItems.ROASTED_MUTTON_RACK, "Plate of Roasted Rack of Mutton");

        addItem(LMItems.SWEET_BERRY_CUSTARD, "Sweet Berry Custard");
        addItem(LMItems.RICE_PUDDING, "Rice Pudding");

        add("large_meals.advancement.get_mutton_rack", "Sheep Butcher");
        add("large_meals.advancement.get_mutton_rack.desc", "Use a Knife to extract Rack from Sheep");

        add("pack.large_meals.mod.description", "Large Meals resources");
    }
}
