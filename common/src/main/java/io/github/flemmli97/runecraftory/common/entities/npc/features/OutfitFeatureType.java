package io.github.flemmli97.runecraftory.common.entities.npc.features;

import com.mojang.serialization.MapCodec;
import io.github.flemmli97.runecraftory.api.registry.NPCFeature;
import io.github.flemmli97.runecraftory.api.registry.NPCFeatureType;
import io.github.flemmli97.runecraftory.common.entities.npc.NPCEntity;
import io.github.flemmli97.runecraftory.common.registry.RuneCraftoryNPCLooks;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record OutfitFeatureType(
        WeightedIndexedTexture outfits) implements NPCFeature.NPCFeatureHolder<OutfitFeatureType.OutfitFeature> {

    public static final MapCodec<OutfitFeatureType> TYPE_CODEC = WeightedIndexedTexture.CODEC.fieldOf("outfits").xmap(OutfitFeatureType::new, OutfitFeatureType::outfits);
    public static MapCodec<OutfitFeature> CODEC = IndexedTexture.CODEC.xmap(OutfitFeature::new, OutfitFeature::outfit);
    public static final StreamCodec<ByteBuf, OutfitFeature> STREAM_CODEC = IndexedTexture.STREAM_CODEC.map(OutfitFeature::new, OutfitFeature::outfit);

    @Override
    public OutfitFeature create(NPCEntity npc) {
        IndexedTexture texture = this.outfits.getRandom(npc.getRandom());
        return new OutfitFeature(texture);
    }

    @Override
    public NPCFeatureType<OutfitFeature> getType() {
        return RuneCraftoryNPCLooks.OUTFIT.get();
    }

    public record OutfitFeature(IndexedTexture outfit) implements NPCFeature {

        @Override
        public NPCFeatureType<OutfitFeature> type() {
            return RuneCraftoryNPCLooks.OUTFIT.get();
        }
    }
}