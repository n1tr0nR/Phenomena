package dev.rbn.phenomena;

import dev.rbn.phenomena.index.AllBlocks;
import dev.rbn.phenomena.index.AllFeatures;
import dev.rbn.phenomena.index.AllItems;
import dev.rbn.phenomena.index.AllSounds;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Phenomena implements ModInitializer {
	public static final String MOD_ID = "phenomena";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		AllBlocks.register();
		AllItems.register();
		AllFeatures.register();
		AllSounds.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
