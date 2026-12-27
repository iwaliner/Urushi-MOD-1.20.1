package com.iwaliner.urushi.item;

import com.iwaliner.urushi.util.UrushiUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LeafOfJapaneseRaccoonDogItem extends Item {
    public LeafOfJapaneseRaccoonDogItem(Properties p_41383_) {
        super(p_41383_);
    }
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        if (world.getBlockState(blockpos).getBlock()== Blocks.CARVED_PUMPKIN) { //くり抜かれたカボチャを右クリックしたとき
            world.playSound((Player) null, context.getPlayer().getX(), context.getPlayer().getY(), context.getPlayer().getZ(), SoundEvents.PUMPKIN_CARVE, SoundSource.PLAYERS, 1F, 1F);
            //world.setBlockAndUpdate(blockpos, Blocks.AIR.defaultBlockState());//カボチャを消す
            ItemStack head=new ItemStack(Items.PLAYER_HEAD);
            CompoundTag tag=head.getOrCreateTag();
            tag.putString("SkullOwner",getHeadTag(world,context.getPlayer()));
            ItemEntity itemEntity=new ItemEntity(world,blockpos.getX()+0.5D,blockpos.getY()+1D,blockpos.getZ()+0.5D,head);
            world.addFreshEntity(itemEntity);
            context.getItemInHand().shrink(1);
            return InteractionResult.SUCCESS;
        }
        return  InteractionResult.PASS;

    }
    private String getHeadTag(Level level,Player player){
        RandomSource randomSource=level.getRandom();
        int r=randomSource.nextInt(32);
        switch (r){
            case 0 : return player.getName().getString(); //自分の頭を出す
            case 1: return "mhf_alex";
            case 2: return "mhf_blaze";
            case 3: return "mhf_cavespider";
            case 4: return "mhf_chicken";
            case 5: return "mhf_cow";
            case 6: return "mhf_enderman";
            case 7: return "mhf_ghast";
            case 8: return "mhf_golem";
            case 9: return "mhf_herobrine";
            case 10: return "mhf_lavaslime";
            case 11: return "mhf_mushroomcow";
            case 12: return "mhf_ocelot";
            case 13: return "mhf_pig";
            case 14: return "mhf_pigzombie";
            case 15: return "mhf_sheep";
            case 16: return "mhf_slime";
            case 17: return "mhf_spider";
            case 18: return "mhf_squid";
            case 19: return "mhf_steve";
            case 20 : return "mhf_villager";
            case 21: return "mhf_cactus";
            case 22: return "mhf_cake";
            case 23: return "mhf_chest";
//            case 24: return "mhf_coconutB";
//            case 25: return "mhf_coconutG";
            case 24: return "mhf_melon";
            case 25: return "mhf_oaklog";
            case 26: return "mhf_present1";
            case 27: return "mhf_present2";
            case 28: return "mhf_tnt";
            case 29: return "mhf_tnt2";
            case 30: return "mhf_pumpkin";
            case 31: return "iwaliner"; //イワライナーの頭を出す
//            case 33: return "mhf_arrowup";
//            case 34: return "mhf_arrowdown";
//            case 35: return "mhf_arrowleft";
//            case 36: return "mhf_arrowright";
//            case 37: return "mhf_exclamation";
//            case 38: return "mhf_question";
            default:return player.getName().getString(); //自分の頭を出す
        }
    }
    @Override
    public void appendHoverText(ItemStack p_41421_, @Nullable Level p_41422_, List<Component> list, TooltipFlag p_41424_) {
        UrushiUtils.setInfo(list,"japanese_raccoon_dog_leaf");
        UrushiUtils.setInfo(list,"japanese_raccoon_dog_leaf2");
    }
}
