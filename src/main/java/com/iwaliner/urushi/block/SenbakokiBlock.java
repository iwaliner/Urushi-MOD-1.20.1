package com.iwaliner.urushi.block;


import com.iwaliner.urushi.ItemAndBlockRegister;
import com.iwaliner.urushi.ModCoreUrushi;
import com.iwaliner.urushi.RecipeTypeRegister;
import com.iwaliner.urushi.recipe.SenbakokiRecipe;
import com.iwaliner.urushi.util.UrushiUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class SenbakokiBlock extends HorizonalRotateBlock{
    protected static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2D, 14.0D, 9.0D, 14.0D);


    public SenbakokiBlock(Properties p_i48377_1_) {
        super(p_i48377_1_);
        //DispenserBlock.registerBehavior(Item.byBlock(ItemAndBlockRegister.rice_crop.get()), DISPENSE_ITEM_BEHAVIOR);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter p_60556_, BlockPos p_60557_, CollisionContext p_60558_) {
      return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        ItemStack stack = player.getItemInHand(hand);

        Optional<SenbakokiRecipe> recipe = Optional.ofNullable(level.getRecipeManager())
                .flatMap(manager -> manager.getRecipeFor(RecipeTypeRegister.SenbakokiRecipe, new SimpleContainer(stack), level));
        if (recipe.isPresent()) {
             stack.shrink(1);
                if (!player.getInventory().add(recipe.get().getResultItem().copy())) {
                    player.drop(recipe.get().getResultItem().copy(), false);
                }
                for(int i=0;i<recipe.get().getSubResultItems().size();i++) {
                    if (!player.getInventory().add(recipe.get().getSubResultItems().get(i).copy())) {
                        player.drop(recipe.get().getSubResultItems().get(i).copy(), false);
                    }
                }

            level.playSound((Player) null, (double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1.5F, 1F);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 60;
    }
    @Override
    public void appendHoverText(ItemStack p_49816_, @org.jetbrains.annotations.Nullable BlockGetter p_49817_, List<Component> list, TooltipFlag p_49819_) {
        UrushiUtils.setInfo(list,"senbakoki");
    }
//    public static final DispenseItemBehavior DISPENSE_ITEM_BEHAVIOR = new OptionalDispenseItemBehavior() {
//        protected ItemStack execute(BlockSource source, ItemStack stack) {
//            ModCoreUrushi.logger.info("execute");
//            /*Level level = source.getLevel();
//            Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
//            BlockPos blockpos = source.getPos().relative(direction);
//            BlockState blockstate = level.getBlockState(blockpos);
//            if (blockstate.getBlock() instanceof SenbakokiBlock) {
//                Optional<SenbakokiRecipe> recipe = Optional.of(level.getRecipeManager() )
//                        .flatMap(manager -> manager.getRecipeFor(RecipeTypeRegister.SenbakokiRecipe, new SimpleContainer(stack), level));
//                if (recipe.isPresent()) {
//                    ModCoreUrushi.logger.info("Recipe is present");
//                    this.setSuccess(true);
//                    stack.shrink(1);
//                    dispense(source, recipe.get().getResultItem().copy());
//                    for(int i=0;i<recipe.get().getSubResultItems().size();i++) {
//                        dispense(source, recipe.get().getSubResultItems().get(i).copy());
//                    }
//                    return stack;
//                }
//            }*/
//            ModCoreUrushi.logger.info("Recipe is NOT present");
//            return super.execute(source, stack);
//        }
//    };
}
