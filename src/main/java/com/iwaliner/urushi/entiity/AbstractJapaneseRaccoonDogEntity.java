package com.iwaliner.urushi.entiity;

import com.iwaliner.urushi.EntityRegister;
import com.iwaliner.urushi.ItemAndBlockRegister;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AbstractJapaneseRaccoonDogEntity extends Animal {
    private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(AbstractJapaneseRaccoonDogEntity.class, EntityDataSerializers.BYTE);
    private static final int FLAG_SITTING = 1;
    public static final int FLAG_INTERESTED = 8;
    private static final int FLAG_SLEEPING = 32;
    private static final int FLAG_DEFENDING = 128;
    public int ticksSinceMorphed;
    private int initTime;
    private static final Ingredient FOOD_ITEMS = Ingredient.of(ItemAndBlockRegister.mandarin.get(),  ItemAndBlockRegister.mandarin_slice.get());
    public AbstractJapaneseRaccoonDogEntity(EntityType<? extends AbstractJapaneseRaccoonDogEntity> p_28451_, Level p_28452_) {
        super(p_28451_, p_28452_);
        this.setPathfindingMalus(BlockPathTypes.DANGER_OTHER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 0.0F);
        this.setCanPickUpLoot(true);
    }
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLAGS_ID, (byte)0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.25D));
        this.goalSelector.addGoal(3, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.2D, FOOD_ITEMS, false));
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        //this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.goalSelector.addGoal(0, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(10, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(11, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(9, new RaccoonStrollThroughVillageGoal(32, 200));
    }
    public void aiStep() {
        if(initTime>0){
            --initTime;
        }

        if (this.isSleeping() || this.isImmobile()) {
            this.jumping = false;
            this.xxa = 0.0F;
            this.zza = 0.0F;
        }
        if(canGenParticle()) {
            if (this.level().isClientSide) {
                for(int i=0;i<10;i++) {
                    double d0 = (double) position().x+random.nextDouble();
                    double d1 = (double) position().y+random.nextDouble();
                    double d2 = (double) position().z+random.nextDouble();

                    level().addParticle(ParticleTypes.EXPLOSION, d0,d1,d2,0F,0F,0F);
                }
            }
        }
        super.aiStep();
        if (this.isDefending() && this.random.nextFloat() < 0.05F) {
            this.playSound(SoundEvents.FOX_AGGRO, 1.0F, 1.0F);
        }

    }

    protected boolean isImmobile() {
        return this.isDeadOrDying();
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, (double)0.15F).add(Attributes.MAX_HEALTH, 10.0D);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob p_146744_) {
        JapaneseRaccoonDogEntity raccoonDog = EntityRegister.JapaneseRaccoonDog.get().create(serverLevel);
        return raccoonDog;
    }
    public static boolean checkRaccoonSpawnRules(EntityType<JapaneseRaccoonDogEntity> p_218176_, LevelAccessor p_218177_, MobSpawnType p_218178_, BlockPos p_218179_, RandomSource p_218180_) {
        return p_218177_.getBlockState(p_218179_.below()).is(BlockTags.FOXES_SPAWNABLE_ON) && isBrightEnoughToSpawn(p_218177_, p_218179_);
    }
    public void addAdditionalSaveData(CompoundTag p_28518_) {
        super.addAdditionalSaveData(p_28518_);
        p_28518_.putBoolean("Sleeping", this.isSleeping());
        p_28518_.putBoolean("Sitting", this.isSitting());
        p_28518_.putInt("initTime", this.initTime);
    }

    public void readAdditionalSaveData(CompoundTag p_28493_) {
        super.readAdditionalSaveData(p_28493_);

        this.setSleeping(p_28493_.getBoolean("Sleeping"));
        this.setSitting(p_28493_.getBoolean("Sitting"));
        this.initTime = p_28493_.getInt("initTime");
    }

    public boolean isSitting() {
        return this.getFlag(1);
    }

    public void setSitting(boolean p_28611_) {
        this.setFlag(1, p_28611_);
    }


    boolean isDefending() {
        return this.getFlag(128);
    }

    void setDefending(boolean p_28623_) {
        this.setFlag(128, p_28623_);
    }

    public boolean isSleeping() {
        return this.getFlag(32);
    }

    void setSleeping(boolean p_28627_) {
        this.setFlag(32, p_28627_);
    }

    private void setFlag(int p_28533_, boolean p_28534_) {
        if (p_28534_) {
            this.entityData.set(DATA_FLAGS_ID, (byte)(this.entityData.get(DATA_FLAGS_ID) | p_28533_));
        } else {
            this.entityData.set(DATA_FLAGS_ID, (byte)(this.entityData.get(DATA_FLAGS_ID) & ~p_28533_));
        }

    }
    private boolean getFlag(int p_28609_) {
        return (this.entityData.get(DATA_FLAGS_ID) & p_28609_) != 0;
    }
    public void tick() {
        super.tick();

        if (this.isEffectiveAi()) {
            ++ticksSinceMorphed;


            boolean flag = this.isInWater();
            if (flag || this.getTarget() != null || this.level().isThundering()) {
                this.wakeUp();
            }

            if (flag || this.isSleeping()) {
                this.setSitting(false);
            }


        }




    }
    public boolean canGenParticle(){
        return getInitTime()>0;
    }

    public void setInitTime(int initTime) {
        this.initTime = initTime;
    }

    public int getInitTime() {
        return initTime;
    }

    void wakeUp() {
        this.setSleeping(false);
    }

    void clearStates() {
        this.setSitting(false);
        this.setSleeping(false);
        this.setDefending(false);
    }
    boolean canMove() {
        return !this.isSleeping() && !this.isSitting() ;
    }
    @javax.annotation.Nullable
    protected SoundEvent getAmbientSound() {
            return SoundEvents.FOX_AMBIENT;
    }

    @javax.annotation.Nullable
    protected SoundEvent getHurtSound(DamageSource p_28548_) {
        return SoundEvents.FOX_HURT;
    }

    @javax.annotation.Nullable
    protected SoundEvent getDeathSound() {
        return SoundEvents.FOX_DEATH;
    }
    public Vec3 getLeashOffset() {
        return new Vec3(0.0D, (double)(0.55F * this.getEyeHeight()), (double)(this.getBbWidth() * 0.4F));
    }
    public boolean isFood(ItemStack p_28271_) {
        return FOOD_ITEMS.test(p_28271_);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack=player.getItemInHand(hand);
        if(stack.getItem()==ItemAndBlockRegister.tanuki_udon.get()){
            ItemEntity itemEntity=new ItemEntity(this.level(),this.position().x,this.position().y+1D,this.position().z,new ItemStack(ItemAndBlockRegister.japanese_raccoon_dog_leaf.get()));
            level().addFreshEntity(itemEntity);
            stack.shrink(1);
            level().playSound((Player) null, blockPosition(), SoundEvents.FOX_EAT, SoundSource.BLOCKS, 1F, 1F);
            //level().addParticle(ParticleTypes.EXPLOSION, position().x, position().y+1D, position().z, 0.0D, 0.0D, 0.0D);
            for(int i=0;i<30;i++) {
                level().addParticle(ParticleTypes.HAPPY_VILLAGER, position().x-0.5D+random.nextDouble(), position().y +random.nextDouble(), position().z-0.5D+random.nextDouble(), 0D, 0D, 0D);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }


    class RaccoonStrollThroughVillageGoal extends StrollThroughVillageGoal {
        public RaccoonStrollThroughVillageGoal(int p_28754_, int p_28755_) {
            super(AbstractJapaneseRaccoonDogEntity.this, p_28755_);
        }

        public void start() {
            AbstractJapaneseRaccoonDogEntity.this.clearStates();
            super.start();
        }

        public boolean canUse() {
            return super.canUse() && this.canFoxMove();
        }

        public boolean canContinueToUse() {
            return super.canContinueToUse() && this.canFoxMove();
        }

        private boolean canFoxMove() {
            return !AbstractJapaneseRaccoonDogEntity.this.isSleeping() && !AbstractJapaneseRaccoonDogEntity.this.isSitting();
        }
    }


}
