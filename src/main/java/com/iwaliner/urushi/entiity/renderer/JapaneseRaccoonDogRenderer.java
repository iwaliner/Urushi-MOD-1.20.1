package com.iwaliner.urushi.entiity.renderer;

import com.iwaliner.urushi.ClientSetUp;
import com.iwaliner.urushi.entiity.JapaneseRaccoonDogEntity;
import com.iwaliner.urushi.entiity.model.JapaneseRaccoonDogModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class JapaneseRaccoonDogRenderer extends MobRenderer<JapaneseRaccoonDogEntity, JapaneseRaccoonDogModel<JapaneseRaccoonDogEntity>>  {
    private static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("urushi:textures/entity/japanese_raccoon_dog/japanese_raccoon_dog.png");
    public JapaneseRaccoonDogRenderer(EntityRendererProvider.Context p_174131_) {
        super(p_174131_, new JapaneseRaccoonDogModel(p_174131_.bakeLayer(ClientSetUp.JAPANESE_RACCOON_DOG)), 0.5F);
     }

    @Override
    public ResourceLocation getTextureLocation(JapaneseRaccoonDogEntity p_114482_) {
        return TEXTURE_LOCATION;
    }


}
