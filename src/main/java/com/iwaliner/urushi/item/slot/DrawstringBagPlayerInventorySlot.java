package com.iwaliner.urushi.item.slot;

import com.iwaliner.urushi.item.DrawstringBagItem;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DrawstringBagPlayerInventorySlot extends Slot {


    public DrawstringBagPlayerInventorySlot(Container p_39521_, int p_39522_, int p_39523_, int p_39524_) {
        super(p_39521_, p_39522_, p_39523_, p_39524_);
    }

    @Override
    @NotNull
    public ItemStack remove(int amount)
    {
        //マウスでアイテムをスロットから取り出すときの動作
        ItemStack slotStack=this.getItem().copy();
        if(slotStack.getItem() instanceof DrawstringBagItem){
            return ItemStack.EMPTY;
        }
        return super.remove(amount);
    }



}
