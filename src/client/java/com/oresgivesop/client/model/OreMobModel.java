
package com.oresgivesop.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/**
 * Shared custom armored humanoid silhouette for the hostile Ore Mobs.
 * Each entity keeps its own texture; this model supplies the common heavy-armor geometry.
 */
public final class OreMobModel extends EntityModel<LivingEntityRenderState> {
    private static final float DEG_TO_RAD = (float) (Math.PI / 180.0D);

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public OreMobModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation armor = new CubeDeformation(0.35F);
        CubeDeformation trim = new CubeDeformation(0.65F);

        root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .texOffs(28, 0).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 9.0F, armor)
                        .texOffs(0, 18).addBox(-1.5F, -10.0F, -4.0F, 3.0F, 2.0F, 2.0F, trim)
                        .texOffs(10, 18).addBox(-1.5F, -10.0F, 2.0F, 3.0F, 2.0F, 2.0F, trim),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F)
                        .texOffs(24, 20).addBox(-4.75F, 1.0F, -2.75F, 9.5F, 7.0F, 5.5F, armor)
                        .texOffs(24, 34).addBox(-5.0F, 1.0F, -3.0F, 2.0F, 5.0F, 6.0F, trim)
                        .texOffs(40, 34).addBox(3.0F, 1.0F, -3.0F, 2.0F, 5.0F, 6.0F, trim)
                        .texOffs(0, 38).addBox(-3.0F, 8.0F, -2.5F, 6.0F, 3.0F, 5.0F, armor),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(48, 20).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F)
                        .texOffs(44, 36).addBox(-3.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, armor)
                        .texOffs(0, 48).addBox(-3.25F, 5.0F, -2.25F, 4.5F, 4.0F, 4.5F, trim),
                PartPose.offset(-5.0F, 2.0F, 0.0F));

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(48, 20).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F)
                        .texOffs(44, 36).mirror().addBox(-1.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, armor)
                        .texOffs(0, 48).mirror().addBox(-1.25F, 5.0F, -2.25F, 4.5F, 4.0F, 4.5F, trim),
                PartPose.offset(5.0F, 2.0F, 0.0F));

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F)
                        .texOffs(32, 48).addBox(-2.5F, 5.0F, -2.5F, 5.0F, 6.0F, 5.0F, armor),
                PartPose.offset(-2.0F, 12.0F, 0.0F));

        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(16, 48).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F)
                        .texOffs(32, 48).mirror().addBox(-2.5F, 5.0F, -2.5F, 5.0F, 6.0F, 5.0F, armor),
                PartPose.offset(2.0F, 12.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float walk = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        float headYaw = (state.yRot - state.bodyRot) * DEG_TO_RAD;

        head.yRot = headYaw;
        head.xRot = state.xRot * DEG_TO_RAD;

        rightArm.xRot = (float) Math.cos(walk * 0.6662F + Math.PI) * 2.0F * speed * 0.5F;
        leftArm.xRot = (float) Math.cos(walk * 0.6662F) * 2.0F * speed * 0.5F;
        rightArm.zRot = 0.08F;
        leftArm.zRot = -0.08F;
        rightLeg.xRot = (float) Math.cos(walk * 0.6662F) * 1.4F * speed;
        leftLeg.xRot = (float) Math.cos(walk * 0.6662F + Math.PI) * 1.4F * speed;
        body.yRot = 0.0F;
    }
}
