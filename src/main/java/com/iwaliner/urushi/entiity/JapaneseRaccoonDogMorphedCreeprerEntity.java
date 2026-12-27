package com.iwaliner.urushi.entiity;

import com.iwaliner.urushi.EntityRegister;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class JapaneseRaccoonDogMorphedCreeprerEntity extends AbstractJapaneseRaccoonDogEntity {
    public JapaneseRaccoonDogMorphedCreeprerEntity(EntityType<? extends AbstractJapaneseRaccoonDogEntity> p_28451_, Level p_28452_) {
        super(EntityRegister.JapaneseRaccoonDogMorphedCreeper.get(), p_28452_);
    }
    public JapaneseRaccoonDogMorphedCreeprerEntity(Level level, double posX, double posY, double posZ) {
        this(EntityRegister.JapaneseRaccoonDogMorphedCreeper.get(), level);
        this.setPos(posX, posY, posZ);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = posX;
        this.yo = posY;
        this.zo = posZ;
    }
    public JapaneseRaccoonDogMorphedCreeprerEntity(Level level, double posX, double posY, double posZ,float xRot,float yRot) {
        this(EntityRegister.JapaneseRaccoonDogMorphedCreeper.get(), level);
        this.setPos(posX, posY, posZ);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = posX;
        this.yo = posY;
        this.zo = posZ;
        this.setXRot(xRot);
        this.setYRot(yRot);
    }
    @Override
    public void tick() {
        super.tick();
        if(this.ticksSinceMorphed > 20*10) {
            float r = this.random.nextFloat();
            float f1 = 0.01F;
            if (r < f1) { //元の姿に戻る
                JapaneseRaccoonDogEntity japaneseRaccoonDogEntity = new JapaneseRaccoonDogEntity(level(), position().x, position().y, position().z, getXRot(), getYRot());
                level().addFreshEntity(japaneseRaccoonDogEntity);
                japaneseRaccoonDogEntity.setInitTime(10);
                level().playSound(japaneseRaccoonDogEntity,blockPosition(), SoundEvents.WITCH_THROW, SoundSource.BLOCKS,0.2F,1F);
                //this.level().explode(this, this.getX(), this.getY(), this.getZ(), 0F, Level.ExplosionInteraction.NONE);
                japaneseRaccoonDogEntity.setCustomName(this.getCustomName());

                this.discard();
            }
        }
    }
    protected SoundEvent getHurtSound(DamageSource p_32309_) {
        return SoundEvents.CREEPER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.CREEPER_DEATH;
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.CREEPER_PRIMED;
    }
}
