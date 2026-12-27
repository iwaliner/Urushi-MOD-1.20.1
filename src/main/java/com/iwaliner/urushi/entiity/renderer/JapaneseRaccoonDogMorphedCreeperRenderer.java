package com.iwaliner.urushi.entiity.renderer;

import com.iwaliner.urushi.ClientSetUp;
import com.iwaliner.urushi.entiity.JapaneseRaccoonDogEntity;
import com.iwaliner.urushi.entiity.JapaneseRaccoonDogMorphedCreeprerEntity;
import com.iwaliner.urushi.entiity.model.JapaneseRaccoonDogModel;
import com.iwaliner.urushi.entiity.model.JapaneseRaccoonDogMorphedCreeperModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EnderEyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class JapaneseRaccoonDogMorphedCreeperRenderer extends MobRenderer<JapaneseRaccoonDogMorphedCreeprerEntity, JapaneseRaccoonDogMorphedCreeperModel<JapaneseRaccoonDogMorphedCreeprerEntity>>  {
    private static final ResourceLocation TEXTURE_LOCATION_BODY = new ResourceLocation("textures/entity/creeper/creeper.png");
    public JapaneseRaccoonDogMorphedCreeperRenderer(EntityRendererProvider.Context p_174131_) {
        super(p_174131_, new JapaneseRaccoonDogMorphedCreeperModel<>(p_174131_.bakeLayer(ClientSetUp.JAPANESE_RACCOON_DOG_MORPHED_CREEPER)), 0.4F);
        this.addLayer(new JapaneseRacoonDogMorphedCreeperTailLayer(this));
     }
    protected void setupRotations(JapaneseRaccoonDogMorphedCreeprerEntity p_114738_, PoseStack p_114739_, float p_114740_, float p_114741_, float p_114742_) {
        super.setupRotations(p_114738_, p_114739_, p_114740_, p_114741_, p_114742_);
    }

    @Override
    public void render(JapaneseRaccoonDogMorphedCreeprerEntity entity, float p_115456_, float p_115457_, PoseStack p_115458_, MultiBufferSource p_115459_, int p_115460_) {
        super.render(entity, p_115456_, p_115457_, p_115458_, p_115459_, p_115460_);
    }

    @Override
    public ResourceLocation getTextureLocation(JapaneseRaccoonDogMorphedCreeprerEntity entity) {
        return TEXTURE_LOCATION_BODY;
    }


}
