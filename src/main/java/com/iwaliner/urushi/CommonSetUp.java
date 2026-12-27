package com.iwaliner.urushi;

import com.iwaliner.urushi.block.ChiseledLacquerLogBlock;
import com.iwaliner.urushi.block.SenbakokiBlock;
import com.iwaliner.urushi.item.CushionItem;
import com.iwaliner.urushi.item.PlaceableFoodItem;
import com.iwaliner.urushi.item.SakuraHeadItem;
import com.iwaliner.urushi.item.VisualizationGogglesItem;
import com.iwaliner.urushi.item.WearableItem;
import com.iwaliner.urushi.entiity.AbstractJapaneseRaccoonDogEntity;
import com.iwaliner.urushi.network.NetworkAccess;
import com.iwaliner.urushi.recipe.SenbakokiRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Optional;

@Mod.EventBusSubscriber(modid = ModCoreUrushi.ModID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonSetUp {

    private static final DefaultDispenseItemBehavior DEFAULT_DISPENSE_ITEM_BEHAVIOR = new DefaultDispenseItemBehavior();

    @SubscribeEvent
    public static void commonSetUp(FMLCommonSetupEvent event) {
    public static void CommonSetUpEvent(FMLCommonSetupEvent event) {
        SpawnPlacements.register(EntityRegister.Ghost.get(),SpawnPlacements.Type.ON_GROUND, Heightmap.Types.WORLD_SURFACE, Monster::checkMonsterSpawnRules);
        SpawnPlacements.register(EntityRegister.JapaneseRaccoonDog.get(),SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractJapaneseRaccoonDogEntity::checkRaccoonSpawnRules);
        NetworkAccess.register();

        event.enqueueWork(() -> { // thread-safe implement
            SpawnPlacements.register(EntityRegister.Ghost.get(), SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.WORLD_SURFACE, Monster::checkMonsterSpawnRules);
            NetworkAccess.register();
            registerDispenserBehaviors();
        });
    }

    private static void registerDispenserBehaviors() {
        registerEmptyBambooCupBehavior();
        registerBowlBehavior();
        registerRiceCropBehavior();
        registerItemClassBehaviors();
    }

    private static void registerEmptyBambooCupBehavior() {
        DispenserBlock.registerBehavior(ItemAndBlockRegister.empty_bamboo_cup.get().asItem(),
            new OptionalDispenseItemBehavior() {
                private ItemStack takeLiquid(BlockSource source, ItemStack input, ItemStack result) {
                    input.shrink(1);
                    if (input.isEmpty()) {
                        source.getLevel().gameEvent(null, GameEvent.FLUID_PICKUP, source.getPos());
                        return result.copy();
                    }
                    if (source.<DispenserBlockEntity>getEntity().addItem(result.copy()) < 0) {
                        DEFAULT_DISPENSE_ITEM_BEHAVIOR.dispense(source, result.copy());
                    }
                    return input;
                }

                @Override
                protected ItemStack execute(BlockSource source, ItemStack stack) {
                    setSuccess(false);
                    ServerLevel level = source.getLevel();
                    BlockPos targetPos = source.getPos()
                            .relative(source.getBlockState().getValue(DispenserBlock.FACING));
                    if (level.getFluidState(targetPos).is(FluidTags.WATER)) {
                        setSuccess(true);
                        return takeLiquid(source, stack,
                                new ItemStack(ItemAndBlockRegister.water_bamboo_cup.get()));
                    }
                    return super.execute(source, stack);
                }
            });
    }

    private static void registerBowlBehavior() {
        DispenserBlock.registerBehavior(Items.BOWL, new OptionalDispenseItemBehavior() {
            @Override
            }
        });
        /*DispenserBlock.registerBehavior(Items.BOWL, new OptionalDispenseItemBehavior() {
            DefaultDispenseItemBehavior defaultDispenseItemBehavior = new DefaultDispenseItemBehavior();
            protected ItemStack execute(BlockSource source, ItemStack stack) {
                Level level = source.getLevel();
                BlockPos targetPos = source.getPos()
                        .relative(source.getBlockState().getValue(DispenserBlock.FACING));
                BlockState targetState = level.getBlockState(targetPos);
                if (targetState.getBlock() instanceof ChiseledLacquerLogBlock) {
                    if (targetState.getValue(ChiseledLacquerLogBlock.FILLED)) {
                        setSuccess(true);
                        stack.shrink(1);
                        level.setBlockAndUpdate(targetPos,
                                ItemAndBlockRegister.chiseled_lacquer_log.get().defaultBlockState()
                                        .setValue(ChiseledLacquerLogBlock.FILLED, false)
                                        .setValue(ChiseledLacquerLogBlock.FACING,
                                                targetState.getValue(ChiseledLacquerLogBlock.FACING)));
                        level.gameEvent(null, GameEvent.BLOCK_PLACE, targetPos);
                        DEFAULT_DISPENSE_ITEM_BEHAVIOR.dispense(source,
                                new ItemStack(ItemAndBlockRegister.raw_urushi_ball.get()));
                    }
                    return stack;
                }
                return super.execute(source, stack);
            }
        });
    }

    private static void registerRiceCropBehavior() {
*/

        DispenserBlock.registerBehavior(ItemAndBlockRegister.rice_crop.get(), new OptionalDispenseItemBehavior() {
            @Override
            protected ItemStack execute(BlockSource source, ItemStack stack) {
                Level level = source.getLevel();
                BlockPos targetPos = source.getPos()
                        .relative(source.getBlockState().getValue(DispenserBlock.FACING));
                BlockState targetState = level.getBlockState(targetPos);
                if (targetState.getBlock() instanceof SenbakokiBlock) {
                    Optional<SenbakokiRecipe> recipe = Optional.of(level.getRecipeManager())
                            .flatMap(manager -> manager.getRecipeFor(
                                    RecipeTypeRegister.SenbakokiRecipe, new SimpleContainer(stack), level));
               Level level = source.getLevel();
                Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
                BlockPos blockpos = source.getPos().relative(direction);
                BlockState blockstate = level.getBlockState(blockpos);
                if (blockstate.getBlock() instanceof SenbakokiBlock) {
                    Optional<SenbakokiRecipe> recipe = Optional.of(level.getRecipeManager() )
                            .flatMap(manager -> manager.getRecipeFor(RecipeTypeRegister.SenbakokiRecipe, new SimpleContainer(stack), level));
                    if (recipe.isPresent()) {
                        setSuccess(true);
                        stack.shrink(1);
                        DEFAULT_DISPENSE_ITEM_BEHAVIOR.dispense(source, recipe.get().getResultItem().copy());
                        for (ItemStack subResult : recipe.get().getSubResultItems()) {
                            DEFAULT_DISPENSE_ITEM_BEHAVIOR.dispense(source, subResult.copy());
                        dispense(source, recipe.get().getResultItem().copy());
                        for(int i=0;i<recipe.get().getSubResultItems().size();i++) {
                            dispense(source, recipe.get().getSubResultItems().get(i).copy());
                        }
                        return stack;
                    }
                }
                return super.execute(source, stack);
            }
        });
    }

    private static void registerItemClassBehaviors() {
        for (Item item : ForgeRegistries.ITEMS) {
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            if (id == null || !ModCoreUrushi.ModID.equals(id.getNamespace())) {
                continue;
            }
            if (item instanceof CushionItem) {
                DispenserBlock.registerBehavior(item, CushionItem.DISPENSE_ITEM_BEHAVIOR);
            } else if (item instanceof PlaceableFoodItem) {
                DispenserBlock.registerBehavior(item, PlaceableFoodItem.DISPENSE_ITEM_BEHAVIOR);
            } else if (item instanceof WearableItem) {
                DispenserBlock.registerBehavior(item, WearableItem.DISPENSE_ITEM_BEHAVIOR);
            } else if (item instanceof VisualizationGogglesItem) {
                DispenserBlock.registerBehavior(item, VisualizationGogglesItem.DISPENSE_ITEM_BEHAVIOR);
            } else if (item instanceof SakuraHeadItem) {
                DispenserBlock.registerBehavior(item, SakuraHeadItem.DISPENSE_ITEM_BEHAVIOR);
            }
        }
    }
}
