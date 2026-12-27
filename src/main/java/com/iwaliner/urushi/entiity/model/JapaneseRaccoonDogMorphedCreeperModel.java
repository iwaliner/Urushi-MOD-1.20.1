package com.iwaliner.urushi.entiity.model;

import com.google.common.collect.ImmutableList;
import com.iwaliner.urushi.entiity.JapaneseRaccoonDogEntity;
import com.iwaliner.urushi.entiity.JapaneseRaccoonDogMorphedCreeprerEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class JapaneseRaccoonDogMorphedCreeperModel<T extends JapaneseRaccoonDogMorphedCreeprerEntity> extends AgeableListModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private static final int Y_OFFSET = 6;
    private final ModelPart tail;
    private final ModelPart leaf;
    public JapaneseRaccoonDogMorphedCreeperModel(ModelPart modelPart) {
        this.root = modelPart;
        this.head = modelPart.getChild("head");
        this.leftHindLeg = modelPart.getChild("right_hind_leg");
        this.rightHindLeg = modelPart.getChild("left_hind_leg");
        this.leftFrontLeg = modelPart.getChild("right_front_leg");
        this.rightFrontLeg = modelPart.getChild("left_front_leg");
        this.tail = modelPart.getChild("tail");
        this.leaf = head.getChild("leaf");
    }

    public static LayerDefinition createBodyLayer() {
        float h=0F;
        CubeDeformation cubeDeformation=CubeDeformation.NONE;
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition partdefinitionHead =partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, cubeDeformation), PartPose.offset(0.0F, 6.0F, 0.0F));
        partdefinitionHead.addOrReplaceChild("leaf", CubeListBuilder.create().texOffs(41, 11).addBox(-4F, -2.5F-6F, -4.0F, 8.0F, 1.0F, 8F, cubeDeformation), PartPose.offset(-2.0F, 6F, -2.0F));
        partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, cubeDeformation), PartPose.offset(0.0F, 6.0F, 0.0F));
        CubeListBuilder cubelistbuilder = CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, cubeDeformation);
        partdefinition.addOrReplaceChild("right_hind_leg", cubelistbuilder, PartPose.offset(-2.0F, 18.0F, 4.0F));
        partdefinition.addOrReplaceChild("left_hind_leg", cubelistbuilder, PartPose.offset(2.0F, 18.0F, 4.0F));
        partdefinition.addOrReplaceChild("right_front_leg", cubelistbuilder, PartPose.offset(-2.0F, 18.0F, -4.0F));
        partdefinition.addOrReplaceChild("left_front_leg", cubelistbuilder, PartPose.offset(2.0F, 18.0F, -4.0F));
        partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(33, 0).addBox(-2F, 12F, 2F, 4.0F, 4.0F, 7.0F), PartPose.offset(0F, 1F, 0F));
        //partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(33, 0).addBox(2.0F, 0.0F, 0.0F-h, 4.0F, 7.0F, 4.0F), PartPose.offsetAndRotation(-4.0F, 15.0F, -1.0F, -0.05235988F+90F, 0.0F, 0.0F-90F));
        //partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(33, 0).addBox(2.0F, 0.0F, 0.0F-h, 4.0F, 7.0F, 4.0F), PartPose.offsetAndRotation(-4.0F, 15.0F, -1.0F, -0.05235988F, 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 64, 32);
    }


    public ModelPart getTail() {
        return tail;
    }

    public ModelPart getLeaf() {
        return leaf;
    }
    public ModelPart root() {
        return this.root;
    }

    public void setupAnim(T p_102463_, float p_102464_, float p_102465_, float p_102466_, float p_102467_, float p_102468_) {
        this.head.yRot = p_102467_ * ((float)Math.PI / 180F);
        this.head.xRot = p_102468_ * ((float)Math.PI / 180F);
       // this.leaf.yRot = p_102467_ * ((float)Math.PI / 180F);
       // this.leaf.xRot = p_102468_ * ((float)Math.PI / 180F);
        this.rightHindLeg.xRot = Mth.cos(p_102464_ * 0.6662F) * 1.4F * p_102465_;
        this.leftHindLeg.xRot = Mth.cos(p_102464_ * 0.6662F + (float)Math.PI) * 1.4F * p_102465_;
        this.rightFrontLeg.xRot = Mth.cos(p_102464_ * 0.6662F + (float)Math.PI) * 1.4F * p_102465_;
        this.leftFrontLeg.xRot = Mth.cos(p_102464_ * 0.6662F) * 1.4F * p_102465_;
        this.tail.yRot = Mth.cos(p_102464_ * 0.6662F) * 0.4F * p_102465_;
        this.leaf.copyFrom(this.head);
        this.leaf.copyFrom(this.head);
    }

    protected Iterable<ModelPart> headParts() {
        return ImmutableList.of(this.head,this.leaf);
    }

    protected Iterable<ModelPart> bodyParts() {
        return ImmutableList.of(this.root, this.rightHindLeg, this.leftHindLeg, this.rightFrontLeg, this.leftFrontLeg,this.tail);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i1, int i2, float f1, float f2, float f3, float f4) {
        leaf.skipDraw=true; //JapaneseRaccoonDogMorphedCreeperTailLayer.javaで葉を描画するため、ここでは描画スキップ
        tail.skipDraw=true; //JapaneseRaccoonDogMorphedCreeperTailLayer.javaで尻尾を描画するため、ここでは描画スキップ
        super.renderToBuffer(poseStack, vertexConsumer, i1, i2, f1, f2, f3, f4);
        leaf.skipDraw=false; //描画スキップを解除
        tail.skipDraw=false; //描画スキップを解除
    }
}
