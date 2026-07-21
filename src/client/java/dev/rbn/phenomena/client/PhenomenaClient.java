package dev.rbn.phenomena.client;

import com.meekdev.amnetic.Amnetic;
import com.meekdev.amnetic.client.AmneticClient;
import com.meekdev.amnetic.client.post.PostEffectHandle;
import com.meekdev.amnetic.client.post.PostEffects;
import com.meekdev.amnetic.client.post.RenderPhase;
import com.meekdev.amnetic.client.post.internal.PostEffectRegistry;
import dev.rbn.phenomena.client.content.items.entropy.EntropyRenderer;
import dev.rbn.phenomena.client.render.model.TopWarpingBlockstateModel;
import dev.rbn.phenomena.client.render.model.WarpingBlockstateModel;
import dev.rbn.phenomena.index.AllBlocks;
import dev.rbn.phenomena.index.AllEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelModifier;
import net.fabricmc.fabric.impl.client.rendering.BlockRenderLayerMapImpl;
import net.fabricmc.fabric.impl.client.rendering.EntityRendererRegistryImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;

public class PhenomenaClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModelLoadingPlugin.register(ctx -> {
			ctx.modifyBlockModelAfterBake().register(ModelModifier.WRAP_PHASE, (model, context) -> {
				if (context.state().is(AllBlocks.MOULD)){
					return new WarpingBlockstateModel(model);
				}
				if (context.state().is(AllBlocks.MOULD_SURFACE)){
					return new TopWarpingBlockstateModel(model);
				}
				return model;
			});
		});
		BlockRenderLayerMapImpl.putBlock(AllBlocks.FUNGI_MOULD, ChunkSectionLayer.CUTOUT);

		EntityRendererRegistryImpl.register(AllEntities.ENTROPY, EntropyRenderer::new);
	}
}