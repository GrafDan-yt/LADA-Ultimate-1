package com.lada.ultimate.client;

import com.lada.ultimate.entity.NivaEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class NivaRenderer extends EntityRenderer<NivaEntity> {
    private final NivaModel model;

    public NivaRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new NivaModel(context.bakeLayer(NivaModel.LAYER));
        this.shadowRadius = 0.8F;
    }

    @Override
    public void render(NivaEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0D, 1.5D, 0.0D);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        model.setupAnim(entity, 0, 0, entity.tickCount + partialTick, entityYaw, 0);
        model.renderToBuffer(poseStack, buffer.getBuffer(model.renderType(getTextureLocation(entity))),
                packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(NivaEntity entity) {
        return new ResourceLocation("lada", "textures/entity/niva.png");
    }
}
