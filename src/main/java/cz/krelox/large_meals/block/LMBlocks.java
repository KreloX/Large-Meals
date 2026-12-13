package cz.krelox.large_meals.block;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.item.LMItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.BlockShapes;
import vectorwing.farmersdelight.common.block.RotatedFeastBlock;

public class LMBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LargeMeals.MOD_ID);

    public static final VoxelShape[] OMURICE_SHAPES = {
            Block.box(4, 1, 8, 8, 9, 12),
            Block.box(4, 1, 8, 12, 9, 12),
            Shapes.or(Block.box(8, 1, 4, 12, 9, 8), Block.box(4, 1, 8, 12, 9, 12)),
            Block.box(4, 1, 4, 12, 9, 12)
    };
    public static final VoxelShape[] MUSHROOM_POT_PIE_SHAPES = {
            Block.box(2, 1, 8, 8, 5, 14),
            Block.box(2, 1, 8, 14, 5, 14),
            Shapes.or(Block.box(8, 1, 2, 14, 5, 8), Block.box(2, 1, 8, 14, 5, 14)),
            Block.box(2, 1, 2, 14, 5, 14)
    };
    public static final VoxelShape[] ROASTED_MUTTON_RACK_SHAPES = {
            Block.box(4, 1, 6, 12, 4, 14),
            Block.box(4, 1, 8, 12, 9, 14),
            Block.box(4, 2, 5, 12, 10, 14),
            Block.box(4, 2, 2, 12, 10, 14)
    };

    private static BlockBehaviour.Properties feastProperties() {
        return BlockBehaviour.Properties.of().forceSolidOn().strength(0.5F).mapColor(MapColor.WOOD).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY);
    }

    // Feasts
    public static final DeferredBlock<RotatedFeastBlock> OMURICE_BLOCK = BLOCKS.register("omurice_block",
            () -> new RotatedFeastBlock(feastProperties(), LMItems.OMURICE::get, true, OMURICE_SHAPES, BlockShapes.TRAY_SHAPE));
    public static final DeferredBlock<RotatedFeastBlock> MUSHROOM_POT_PIE_BLOCK = BLOCKS.register("mushroom_pot_pie_block",
            () -> new RotatedFeastBlock(feastProperties(), LMItems.MUSHROOM_POT_PIE::get, true, MUSHROOM_POT_PIE_SHAPES, BlockShapes.TRAY_SHAPE));
    public static final DeferredBlock<RotatedFeastBlock> ROASTED_MUTTON_RACK_BLOCK = BLOCKS.register("roasted_mutton_rack_block",
            () -> new RotatedFeastBlock(feastProperties(), LMItems.ROASTED_MUTTON_RACK::get, true, ROASTED_MUTTON_RACK_SHAPES, BlockShapes.TRAY_SHAPE));

    private LMBlocks() {
    }
}
