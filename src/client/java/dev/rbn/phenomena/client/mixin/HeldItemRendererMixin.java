package dev.rbn.phenomena.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.rbn.phenomena.content.items.entropy.EntropyItem;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandRenderer.class)
public abstract class HeldItemRendererMixin {
    @WrapOperation(method = "renderHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    private void spinItemInHand(ItemInHandRenderer instance, AbstractClientPlayer abstractClientPlayer, float f, float g, InteractionHand interactionHand, float h, ItemStack itemStack, float i, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int j, Operation<Void> original){
        boolean usingItem = abstractClientPlayer.isUsingItem() && abstractClientPlayer.getUsedItemHand() == interactionHand;

        poseStack.pushPose();

        if (usingItem && itemStack.getItem() instanceof EntropyItem){

            float time = abstractClientPlayer.getTicksUsingItem() + f;
            float speedMultiplier = 1.0f + 4.0f * Math.min(time / 40.0f, 1.0f);
            float angle = time * speedMultiplier * 20.0f;

            poseStack.rotateAround(Axis.XN.rotationDegrees(angle), 0, -0.3F, -0.75F);

        }

        original.call(instance, abstractClientPlayer, f, g, interactionHand, h, itemStack, i, poseStack, submitNodeCollector, j);

        poseStack.popPose();
    }
}
