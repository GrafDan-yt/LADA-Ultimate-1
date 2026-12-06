package com.lada.ultimate.client;

import com.lada.ultimate.LadaUltimate;
import com.lada.ultimate.entity.NivaEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public class NivaModel extends EntityModel<NivaEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(LadaUltimate.MOD_ID, "niva"), "main");

    private final ModelPart body;
    private final ModelPart frontLeftWheel;
    private final ModelPart frontRightWheel;
    private final ModelPart rearLeftWheel;
    private final ModelPart rearRightWheel;

    public NivaModel(ModelPart root) {
        body = root.getChild("body");
        frontLeftWheel = root.getChild("front_left_wheel");
        frontRightWheel = root.getChild("front_right_wheel");
        rearLeftWheel = root.getChild("rear_left_wheel");
        rearRightWheel = root.getChild("rear_right_wheel");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create()
                // Lower chassis and squared-off Niva body
                .texOffs(0, 0).addBox(-7, -5, -12, 14, 5, 24)
                .texOffs(0, 30).addBox(-6, -11, -7, 12, 6, 13)
                // Hood, roof and front/rear details
                .texOffs(0, 50).addBox(-6, -10, -12, 12, 5, 6)
                .texOffs(38, 30).addBox(-5, -16, -5, 10, 5, 10)
                .texOffs(38, 45).addBox(-6, -8, 10, 12, 3, 2),
                PartPose.ZERO);

        CubeListBuilder wheel = CubeListBuilder.create().texOffs(0, 58).addBox(-2, -3, -1.5F, 4, 6, 3);
        root.addOrReplaceChild("front_left_wheel", wheel, PartPose.offset(-7, -3, -8));
        root.addOrReplaceChild("front_right_wheel", wheel, PartPose.offset(7, -3, -8));
        root.addOrReplaceChild("rear_left_wheel", wheel, PartPose.offset(-7, -3, 8));
        root.addOrReplaceChild("rear_right_wheel", wheel, PartPose.offset(7, -3, 8));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(NivaEntity entity, float limbSwing, float limbSwingAmount,
                         float ageInTicks, float netHeadYaw, float headPitch) {
        float wheelRotation = limbSwing * 0.8F;
        frontLeftWheel.xRot = wheelRotation;
        frontRightWheel.xRot = wheelRotation;
        rearLeftWheel.xRot = wheelRotation;
        rearRightWheel.xRot = wheelRotation;
    }
}
