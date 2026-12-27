package com.iwaliner.urushi.blockentity;

import com.iwaliner.urushi.BlockEntityRegister;
import com.iwaliner.urushi.ItemAndBlockRegister;
import com.iwaliner.urushi.block.ElementCraftingTableBlock;
import com.iwaliner.urushi.block.VolcanoBlock;
import com.iwaliner.urushi.util.ElementType;
import com.iwaliner.urushi.util.interfaces.ReiryokuImportable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class VolcanoBlockEntity extends AbstractReiryokuStorableBlockEntity implements ReiryokuImportable {
    public int coolTime;

    public VolcanoBlockEntity(BlockPos p_155550_, BlockState p_155551_) {
        super(BlockEntityRegister.Volcano.get(),1000, p_155550_, p_155551_);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.coolTime = tag.getInt("coolTime");

    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("coolTime", this.coolTime);

    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag compoundtag = new CompoundTag();
        compoundtag.putInt("coolTime", this.coolTime);
        this.putBaseTag(compoundtag);
        return compoundtag;
    }
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, VolcanoBlockEntity volcanoBlockEntity) {
        if (!(state.getBlock() instanceof VolcanoBlock)) {
            return;
        }
        volcanoBlockEntity.receiveReiryoku(level, pos);

        if (volcanoBlockEntity.getCoolTime() < volcanoBlockEntity.getMaxCooltime()) {
            volcanoBlockEntity.coolTime++;
            if(volcanoBlockEntity.coolTime==40){
                if (state.getValue(VolcanoBlock.LIT)) {
                    level.setBlock(pos, state.setValue(VolcanoBlock.LIT, false), 2);
                }
            }else if(volcanoBlockEntity.coolTime== volcanoBlockEntity.getMaxCooltime()-10){
                if (!state.getValue(VolcanoBlock.LIT)) {
                    level.setBlock(pos, state.setValue(VolcanoBlock.LIT, true), 2);
                }
            }

        } else if (volcanoBlockEntity.getCoolTime() == volcanoBlockEntity.getMaxCooltime()) {
            int consumeReiryoku = 10;
            if (volcanoBlockEntity.canDecreaseReiryoku(consumeReiryoku)) {
                boolean placeSuccess=volcanoBlockEntity.placeUncooledRock(level,pos,state);
                if(placeSuccess){
                    volcanoBlockEntity.decreaseStoredReiryoku(consumeReiryoku);
                    level.playSound((Player) null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1F, 1F);
                    level.addParticle(ParticleTypes.EXPLOSION, pos.getX()+0.5D, pos.getY()+0.5D, pos.getZ()+0.5D, 0.0D, 0.1D, 0.0D);
                    RandomSource random=level.getRandom();
                    for(int i=0;i<30;i++) {
                        level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, pos.getX()+random.nextDouble(), pos.getY() +random.nextDouble(), pos.getZ()+random.nextDouble(), 0D, 0.1D, 0D);
                    }
                    volcanoBlockEntity.coolTime=0;
                }
            }
        }
    }
    /**岩を設置する。成功でtrue、失敗でfalseを返す。*/
    public boolean placeUncooledRock(Level level,BlockPos volcanoPos,BlockState state){
        if(level.getBlockState(volcanoPos.above()).canBeReplaced()&&level.getBlockState(volcanoPos.below()).canBeReplaced()){
            level.setBlockAndUpdate(volcanoPos.above(), ItemAndBlockRegister.uncooled_volcanic_rock.get().defaultBlockState());
            level.setBlockAndUpdate(volcanoPos.below(), ItemAndBlockRegister.uncooled_plutonic_rock.get().defaultBlockState());
            return true;
        }
        return false;
    }
    @Override
    public ElementType getImportElementType() {
        return this.getStoredElementType();
    }
    private int getMaxCooltime(){
        return 20*10;
    }
    private int getCoolTime(){
        return this.coolTime;
    }
}
