package dev.flarelog.vstuff.content.physics.ships.nails;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.flarelog.vstuff.internal.utility.FixedConstraintUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.joml.Matrix4f;
import org.joml.Quaterniond;

import static dev.flarelog.vstuff.internal.utility.FixedConstraintUtils.*;


public class NailHeadRenderer extends BlockEntityWithoutLevelRenderer {

    private static final ResourceLocation OVERLAY_TEXTURE = ResourceLocation.fromNamespaceAndPath("vstuff", "textures/item/nail.png");

    public NailHeadRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }



    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {

        Nail nail = Nail.grabThatNailOerThereSonny(stack.getItem() instanceof NailItem nailItem? NailItem.blockToBeNailedTo : null);
        poseStack.pushPose();
        System.out.println("yap");
        assert nail != null;
        poseStack.mulPose(Axis.ZP.rotationDegrees(nail.rotation.floatValue()));

        poseStack.translate(0.5f, 0.5f, 0.5f);
        setupFaceRotation(poseStack, nail.direction);
        float zOffset = 0.5f + 0.001f;
        poseStack.translate(0.0f, 0.0f, zOffset);

        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutout(OVERLAY_TEXTURE));
        Matrix4f ts = poseStack.last().pose();

        drawVertex(consumer, ts, -0.5f, -0.5f, 0, 0, 1, packedLight);
        drawVertex(consumer, ts,  0.5f, -0.5f, 1, 0, 1, packedLight);
        drawVertex(consumer, ts,  0.5f,  0.5f, 1, 1, 1, packedLight);
        drawVertex(consumer, ts, -0.5f,  0.5f, 0, 1, 1, packedLight);



        poseStack.popPose();



    }

    private void drawVertex(VertexConsumer iHateRendering, Matrix4f yapper, float x, float y, float u, float v, float alpha, int light) {
        iHateRendering.vertex(yapper, x, y, 0.0f)
                .color(1.0f, 1.0f, 1.0f, alpha)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(0.0f, 0.0f, 1.0f)
                .endVertex();
    }

    private void setupFaceRotation(PoseStack poseStack, Direction face) {
        switch (face) {
            case DOWN ->  poseStack.mulPose(Axis.XP.rotationDegrees(90f));
            case UP ->    poseStack.mulPose(Axis.XP.rotationDegrees(-90f));
            case NORTH -> poseStack.mulPose(Axis.YP.rotationDegrees(180f));
            case SOUTH -> {}
            case WEST ->  poseStack.mulPose(Axis.YP.rotationDegrees(90f));
            case EAST ->  poseStack.mulPose(Axis.YP.rotationDegrees(-90f));
        }
    }

}
