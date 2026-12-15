//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.fabric;


import com.github.alexthe666.alexsmobs.entity.AMEntityRegistry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;


public class FabricModEntityTypeTagProvider extends FabricTagsProvider.EntityTypeTagsProvider
{
    public FabricModEntityTypeTagProvider(FabricPackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.builder(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptional(key(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptional(key(AMEntityRegistry.ANACONDA)).
            addOptional(key(AMEntityRegistry.ANTEATER)).
            addOptional(key(AMEntityRegistry.BISON)).
            addOptional(key(AMEntityRegistry.CAPUCHIN_MONKEY)).
            addOptional(key(AMEntityRegistry.COCKROACH)).
            addOptional(key(AMEntityRegistry.CROCODILE)).
            addOptional(key(AMEntityRegistry.ELEPHANT)).
            addOptional(key(AMEntityRegistry.EMU)).
            addOptional(key(AMEntityRegistry.FLUTTER)).
            addOptional(key(AMEntityRegistry.ENDERGRADE)).
            addOptional(key(AMEntityRegistry.ENDERIOPHAGE)).
            addOptional(key(AMEntityRegistry.FROSTSTALKER)).
            addOptional(key(AMEntityRegistry.GAZELLE)).
            addOptional(key(AMEntityRegistry.GELADA_MONKEY)).
            addOptional(key(AMEntityRegistry.GORILLA)).
            addOptional(key(AMEntityRegistry.GRIZZLY_BEAR)).
            addOptional(key(AMEntityRegistry.JERBOA)).
            addOptional(key(AMEntityRegistry.KANGAROO)).
            addOptional(key(AMEntityRegistry.KOMODO_DRAGON)).
            addOptional(key(AMEntityRegistry.LAVIATHAN)).
            addOptional(key(AMEntityRegistry.LEAFCUTTER_ANT)).
            addOptional(key(AMEntityRegistry.MANED_WOLF)).
            addOptional(key(AMEntityRegistry.MOOSE)).
            addOptional(key(AMEntityRegistry.MUNGUS)).
            addOptional(key(AMEntityRegistry.PLATYPUS)).
            addOptional(key(AMEntityRegistry.RACCOON)).
            addOptional(key(AMEntityRegistry.RATTLESNAKE)).
            addOptional(key(AMEntityRegistry.ROADRUNNER)).
            addOptional(key(AMEntityRegistry.SEA_BEAR)).
            addOptional(key(AMEntityRegistry.SEAL)).
            addOptional(key(AMEntityRegistry.SHOEBILL)).
            addOptional(key(AMEntityRegistry.SNOW_LEOPARD)).
            addOptional(key(AMEntityRegistry.SPECTRE)).
            addOptional(key(AMEntityRegistry.STRADPOLE)).
            addOptional(key(AMEntityRegistry.TARANTULA_HAWK)).
            addOptional(key(AMEntityRegistry.TASMANIAN_DEVIL)).
            addOptional(key(AMEntityRegistry.TIGER)).
            addOptional(key(AMEntityRegistry.TUSKLIN)).
            addOptional(key(AMEntityRegistry.WARPED_TOAD)).
            addOptional(key(AMEntityRegistry.RAIN_FROG)).
            addOptional(key(AMEntityRegistry.RHINOCEROS)).
            addOptional(key(AMEntityRegistry.SUGAR_GLIDER)).
            addOptional(key(AMEntityRegistry.POTOO)).
            addOptional(key(AMEntityRegistry.MUDSKIPPER)).
            addOptional(key(AMEntityRegistry.SKUNK)).
            addOptional(key(AMEntityRegistry.BANANA_SLUG)).
            addOptional(key(AMEntityRegistry.CAIMAN));

        this.builder(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptional(key(AMEntityRegistry.BALD_EAGLE)).
            addOptional(key(AMEntityRegistry.COSMAW)).
            addOptional(key(AMEntityRegistry.CROW)).
            addOptional(key(AMEntityRegistry.COSMIC_COD)).
            addOptional(key(AMEntityRegistry.FLY)).
            addOptional(key(AMEntityRegistry.HUMMINGBIRD)).
            addOptional(key(AMEntityRegistry.SEAGULL)).
            addOptional(key(AMEntityRegistry.SPECTRE)).
            addOptional(key(AMEntityRegistry.SUNBIRD)).
            addOptional(key(AMEntityRegistry.TOUCAN)).
            addOptional(key(AMEntityRegistry.BLUE_JAY));

        this.builder(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptional(key(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptional(key(AMEntityRegistry.ANACONDA)).
            addOptional(key(AMEntityRegistry.BLOBFISH)).
            addOptional(key(AMEntityRegistry.CACHALOT_WHALE)).
            addOptional(key(AMEntityRegistry.CATFISH)).
            addOptional(key(AMEntityRegistry.COMB_JELLY)).
            addOptional(key(AMEntityRegistry.CROCODILE)).
            addOptional(key(AMEntityRegistry.DEVILS_HOLE_PUPFISH)).
            addOptional(key(AMEntityRegistry.FLYING_FISH)).
            addOptional(key(AMEntityRegistry.FRILLED_SHARK)).
            addOptional(key(AMEntityRegistry.GIANT_SQUID)).
            addOptional(key(AMEntityRegistry.HAMMERHEAD_SHARK)).
            addOptional(key(AMEntityRegistry.LOBSTER)).
            addOptional(key(AMEntityRegistry.MANTIS_SHRIMP)).
            addOptional(key(AMEntityRegistry.MIMIC_OCTOPUS)).
            addOptional(key(AMEntityRegistry.ORCA)).
            addOptional(key(AMEntityRegistry.PLATYPUS)).
            addOptional(key(AMEntityRegistry.SEAL)).
            addOptional(key(AMEntityRegistry.TERRAPIN)).
            addOptional(key(AMEntityRegistry.MUDSKIPPER)).
            addOptional(key(AMEntityRegistry.CAIMAN)).
            addOptional(key(AMEntityRegistry.TRIOPS));
    }


    /**
     * Returns the registry key of an Alex's Mobs entity type.
     */
    private static ResourceKey<EntityType<?>> key(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getResourceKey(entityType.get()).orElseThrow();
    }
}
