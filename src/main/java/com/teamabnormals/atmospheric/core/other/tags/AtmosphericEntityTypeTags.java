package com.teamabnormals.atmospheric.core.other.tags;

import com.teamabnormals.atmospheric.core.Atmospheric;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class AtmosphericEntityTypeTags {
	public static final TagKey<EntityType<?>> IMMUNE_TO_YUCCA = entityTypeTag("immune_to_yucca");
	public static final TagKey<EntityType<?>> IMMUNE_TO_CACTUS = entityTypeTag("immune_to_cactus");
	public static final TagKey<EntityType<?>> IMMUNE_TO_ALOE = entityTypeTag("immune_to_aloe");
	public static final TagKey<EntityType<?>> IMMUNE_TO_DUNES_PLANTS = entityTypeTag("immune_to_dunes_plants");

	private static TagKey<EntityType<?>> entityTypeTag(String name) {
		return TagUtil.entityTypeTag(Atmospheric.MOD_ID, name);
	}
}
