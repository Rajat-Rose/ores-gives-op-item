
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
 * Low-slung quadruped model with a plated back, jaw guard,
 * and four independently animated legs.
 */
public final class OreDogModel extends EntityModel<LivingEntityRenderState> {

    private static final float DEG_TO_RAD = (float) Math.PI / 180.0F;
    private static final float WALK_CYCLE = 0.6662F;
    private static final float LEG_SWING = 0.85F;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart tail;

    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart backLeftLeg;
    private final ModelPart backRightLeg;

    public OreDogModel(ModelPart root) {
        super(root);

        head = root.getChild("head");
        body = root.getChild("body");
        tail = root.getChild("tail");

        frontLeftLeg = root.getChild("front_left_leg");
        frontRightLeg = root.getChild("front_right_leg");
        backLeftLeg = root.getChild("back_left_leg");
        backRightLeg = root.getChild("back_right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        CubeDeformation plate = new CubeDeformation(0.3F);
        CubeDeformation edge = new CubeDeformation(0.55F);

        // Main body. Its lower surface is at Y=17.
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 18)
                        .addBox(-4.0F, -3.0F, -6.0F, 8.0F, 7.0F, 12.0F)
                        .texOffs(0, 0)
                        .addBox(-4.5F, -4.0F, -5.5F, 9.0F, 3.0F, 11.0F, plate)
                        .texOffs(40, 0)
                        .addBox(-3.0F, -5.0F, -3.5F, 6.0F, 2.0F, 7.0F, edge)
                        .texOffs(40, 10)
                        .addBox(-4.25F, -1.0F, -5.0F, 1.0F, 3.0F, 10.0F, edge)
                        .texOffs(40, 10)
                        .mirror()
                        .addBox(3.25F, -1.0F, -5.0F, 1.0F, 3.0F, 10.0F, edge),
                PartPose.offset(0.0F, 13.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 40)
                        .addBox(-3.0F, -3.0F, -5.0F, 6.0F, 6.0F, 6.0F)
                        .texOffs(24, 40)
                        .addBox(-2.0F, 0.0F, -7.0F, 4.0F, 3.0F, 3.0F)
                        .texOffs(40, 28)
                        .addBox(-3.5F, -4.0F, -4.5F, 7.0F, 2.0F, 5.0F, plate)
                        .texOffs(48, 36)
                        .addBox(-3.5F, 1.5F, -6.5F, 7.0F, 2.0F, 3.0F, edge),
                PartPose.offset(0.0F, 10.0F, -6.0F)
        );

        root.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(48, 42)
                        .addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 7.0F)
                        .texOffs(48, 52)
                        .addBox(-2.0F, 1.0F, 4.0F, 4.0F, 3.0F, 3.0F, edge),
                PartPose.offset(0.0F, 12.0F, 5.0F)
        );

        /*
         * Each leg pivot is placed one model unit inside the body's
         * lower surface. This creates a small overlap and prevents
         * visible gaps when the legs swing.
         *
         * Positive Z is toward the rear; negative Z is toward the head.
         */

        root.addOrReplaceChild(
                "front_left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
                        .texOffs(12, 54)
                        .addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F, plate),
                PartPose.offset(2.5F, 16.0F, -4.0F)
        );

        root.addOrReplaceChild(
                "front_right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .mirror()
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
                        .texOffs(12, 54)
                        .mirror()
                        .addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F, plate),
                PartPose.offset(-2.5F, 16.0F, -4.0F)
        );

        root.addOrReplaceChild(
                "back_left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
                        .texOffs(12, 54)
                        .addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F, plate),
                PartPose.offset(2.5F, 16.0F, 5.0F)
        );

        root.addOrReplaceChild(
                "back_right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 54)
                        .mirror()
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
                        .texOffs(12, 54)
                        .mirror()
                        .addBox(-2.0F, 4.0F, -2.0F, 4.0F, 3.0F, 4.0F, plate),
                PartPose.offset(-2.5F, 16.0F, 5.0F)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        // Head follows the entity's head rotation relative to its body.
        head.yRot = (state.yRot - state.bodyRot) * DEG_TO_RAD;
        head.xRot = state.xRot * DEG_TO_RAD;

        // Diagonal quadruped gait: front-left/back-right,
        // then front-right/back-left.
        float walk = state.walkAnimationPos * WALK_CYCLE;
        float speed = Math.min(state.walkAnimationSpeed, 1.0F);

        float swing = (float) Math.cos(walk) * LEG_SWING * speed;
        float oppositeSwing = (float) Math.cos(walk + Math.PI)
                * LEG_SWING * speed;

        frontLeftLeg.xRot = swing;
        backRightLeg.xRot = swing;

        frontRightLeg.xRot = oppositeSwing;
        backLeftLeg.xRot = oppositeSwing;

        // Keep the body level and give the tail a restrained idle motion.
        body.xRot = 0.0F;
        body.yRot = 0.0F;
        body.zRot = 0.0F;

        tail.xRot = 0.12F;
        tail.yRot = (float) Math.sin(walk * 0.5F) * 0.18F;
        tail.zRot = 0.0F;
    }
}
