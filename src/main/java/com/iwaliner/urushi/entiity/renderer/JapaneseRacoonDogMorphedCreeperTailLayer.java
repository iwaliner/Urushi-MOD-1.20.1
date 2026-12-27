package com.iwaliner.urushi.entiity.renderer;

import com.iwaliner.urushi.entiity.JapaneseRaccoonDogMorphedCreeprerEntity;
import com.iwaliner.urushi.entiity.model.JapaneseRaccoonDogMorphedCreeperModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class JapaneseRacoonDogMorphedCreeperTailLayer  extends RenderLayer<JapaneseRaccoonDogMorphedCreeprerEntity, JapaneseRaccoonDogMorphedCreeperModel<JapaneseRaccoonDogMorphedCreeprerEntity>> {
    private static final ResourceLocation TEXTURE_LOCATION_TAIL = new ResourceLocation("urushi:textures/entity/japanese_raccoon_dog/japanese_raccoon_dog_morphed_creeper.png");

    public JapaneseRacoonDogMorphedCreeperTailLayer(RenderLayerParent<JapaneseRaccoonDogMorphedCreeprerEntity, JapaneseRaccoonDogMorphedCreeperModel<JapaneseRaccoonDogMorphedCreeprerEntity>> p_117346_) {
        super(p_117346_);
    }
    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int i1, JapaneseRaccoonDogMorphedCreeprerEntity entity, float p_117724_, float p_117725_, float p_117726_, float p_117727_, float p_117728_, float p_117729_) {
        if (!entity.isInvisible()) {
            VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE_LOCATION_TAIL));
            this.getParentModel().getTail().render(
                    poseStack,
                    vertexconsumer,
                    i1,
                    LivingEntityRenderer.getOverlayCoords(entity, 0.0F),
                    1.0F, 1.0F, 1.0F, 1.0F
            );
            this.getParentModel().getLeaf().render(
                    poseStack,
                    vertexconsumer,
                    i1,
                    LivingEntityRenderer.getOverlayCoords(entity, 0.0F),
                    1.0F, 1.0F, 1.0F, 1.0F
            );
        }
    }
}
