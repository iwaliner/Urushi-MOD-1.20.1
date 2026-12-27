package com.iwaliner.urushi.entiity;

import com.iwaliner.urushi.EntityRegister;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class JapaneseRaccoonDogEntity extends AbstractJapaneseRaccoonDogEntity {
    public JapaneseRaccoonDogEntity(EntityType<? extends AbstractJapaneseRaccoonDogEntity> p_28451_, Level p_28452_) {
        super(EntityRegister.JapaneseRaccoonDog.get(), p_28452_);
    }

    public JapaneseRaccoonDogEntity(Level level, double posX, double posY, double posZ) {
        this(EntityRegister.JapaneseRaccoonDog.get(), level);
        this.setPos(posX, posY, posZ);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = posX;
        this.yo = posY;
        this.zo = posZ;
    }
    public JapaneseRaccoonDogEntity(Level level, double posX, double posY, double posZ,float xRot,float yRot) {
        this(EntityRegister.JapaneseRaccoonDog.get(), level);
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
        if(this.ticksSinceMorphed > 20*20) {
            float r = this.random.nextFloat();
            float f1 = 0.01F;
           // if (r < 4F*f1 / 5F) {
            //    this.setSitting(!this.isSitting()); //座らせる
            //} else
                if (r < f1) { //化ける
                JapaneseRaccoonDogMorphedCreeprerEntity morphedCreeprerEntity = new JapaneseRaccoonDogMorphedCreeprerEntity(level(), position().x, position().y, position().z, getXRot(), getYRot());
                morphedCreeprerEntity.setInitTime(10);
                level().addFreshEntity(morphedCreeprerEntity);
                level().playSound(morphedCreeprerEntity,blockPosition(), SoundEvents.WITCH_THROW, SoundSource.BLOCKS,0.2F,1F);
                morphedCreeprerEntity.setCustomName(this.getCustomName());
                //this.level().explode(this, this.getX(), this.getY(), this.getZ(), 0F, Level.ExplosionInteraction.NONE);
                this.discard();
            }
        }
    }
}
