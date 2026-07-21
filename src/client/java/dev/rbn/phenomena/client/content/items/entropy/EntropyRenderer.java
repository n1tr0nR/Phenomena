package dev.rbn.phenomena.client.content.items.entropy;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.rbn.phenomena.content.items.entropy.EntropyEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class EntropyRenderer extends EntityRenderer<EntropyEntity, EntropyRenderer.EntropyState> {
    public EntropyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public EntropyState createRenderState() {
        return new EntropyState();
    }

    @Override
    public void extractRenderState(EntropyEntity entity, EntropyState entityRenderState, float f) {
        super.extractRenderState(entity, entityRenderState, f);
        entityRenderState.stack = entity.getPickupItemStackOrigin();
        entityRenderState.velocity = (float) entity.getDeltaMovement().lengthSqr() / 3;
    }

    @Override
    public void submit(EntropyState entityRenderState, @NonNull PoseStack poseStack, @NonNull SubmitNodeCollector submitNodeCollector, @NonNull CameraRenderState cameraRenderState) {
        if (entityRenderState.stack != null && !entityRenderState.stack.isEmpty()){
            poseStack.pushPose();

            poseStack.translate(-0.6, 0.5, 0);

            poseStack.rotateAround(Axis.ZP.rotationDegrees(90), 0.5F, 0.5F, 0.5F);
            poseStack.translate(0, 0.3F, 0);
            poseStack.mulPose(Axis.XP.rotationDegrees(entityRenderState.ageInTicks * entityRenderState.velocity * 60));
            poseStack.translate(0, -0.3F, 0);

            poseStack.scale(2, 2, 2);

            ItemStackRenderState state = new ItemStackRenderState();
            Minecraft.getInstance().getItemModelResolver().updateForTopItem(state, entityRenderState.stack.copy(), ItemDisplayContext.FIRST_PERSON_LEFT_HAND, Minecraft.getInstance().level, null, 0);
            state.submit(poseStack, submitNodeCollector, entityRenderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);

            poseStack.popPose();
        }
    }

    public static class EntropyState extends EntityRenderState {
        ItemStack stack = ItemStack.EMPTY;
        float velocity = 1;
    }
}
