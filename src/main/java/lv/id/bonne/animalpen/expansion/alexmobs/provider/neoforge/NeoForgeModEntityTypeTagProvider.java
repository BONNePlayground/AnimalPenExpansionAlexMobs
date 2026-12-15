//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.neoforge;


import com.github.alexthe666.alexsmobs.entity.AMEntityRegistry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.registries.AnimalPenTags;
import lv.id.bonne.animalpen.expansion.alexmobs.AnimalPenExpansionAlexMobs;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;


public class NeoForgeModEntityTypeTagProvider extends EntityTypeTagsProvider
{
    public NeoForgeModEntityTypeTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture, AnimalPenExpansionAlexMobs.MOD_ID);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.getOrCreateRawBuilder(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptionalElement(id(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptionalElement(id(AMEntityRegistry.ANACONDA)).
            addOptionalElement(id(AMEntityRegistry.ANTEATER)).
            addOptionalElement(id(AMEntityRegistry.BISON)).
            addOptionalElement(id(AMEntityRegistry.CAPUCHIN_MONKEY)).
            addOptionalElement(id(AMEntityRegistry.COCKROACH)).
            addOptionalElement(id(AMEntityRegistry.CROCODILE)).
            addOptionalElement(id(AMEntityRegistry.ELEPHANT)).
            addOptionalElement(id(AMEntityRegistry.EMU)).
            addOptionalElement(id(AMEntityRegistry.FLUTTER)).
            addOptionalElement(id(AMEntityRegistry.ENDERGRADE)).
            addOptionalElement(id(AMEntityRegistry.ENDERIOPHAGE)).
            addOptionalElement(id(AMEntityRegistry.FROSTSTALKER)).
            addOptionalElement(id(AMEntityRegistry.GAZELLE)).
            addOptionalElement(id(AMEntityRegistry.GELADA_MONKEY)).
            addOptionalElement(id(AMEntityRegistry.GORILLA)).
            addOptionalElement(id(AMEntityRegistry.GRIZZLY_BEAR)).
            addOptionalElement(id(AMEntityRegistry.JERBOA)).
            addOptionalElement(id(AMEntityRegistry.KANGAROO)).
            addOptionalElement(id(AMEntityRegistry.KOMODO_DRAGON)).
            addOptionalElement(id(AMEntityRegistry.LAVIATHAN)).
            addOptionalElement(id(AMEntityRegistry.LEAFCUTTER_ANT)).
            addOptionalElement(id(AMEntityRegistry.MANED_WOLF)).
            addOptionalElement(id(AMEntityRegistry.MOOSE)).
            addOptionalElement(id(AMEntityRegistry.MUNGUS)).
            addOptionalElement(id(AMEntityRegistry.PLATYPUS)).
            addOptionalElement(id(AMEntityRegistry.RACCOON)).
            addOptionalElement(id(AMEntityRegistry.RATTLESNAKE)).
            addOptionalElement(id(AMEntityRegistry.ROADRUNNER)).
            addOptionalElement(id(AMEntityRegistry.SEA_BEAR)).
            addOptionalElement(id(AMEntityRegistry.SEAL)).
            addOptionalElement(id(AMEntityRegistry.SHOEBILL)).
            addOptionalElement(id(AMEntityRegistry.SNOW_LEOPARD)).
            addOptionalElement(id(AMEntityRegistry.SPECTRE)).
            addOptionalElement(id(AMEntityRegistry.STRADPOLE)).
            addOptionalElement(id(AMEntityRegistry.TARANTULA_HAWK)).
            addOptionalElement(id(AMEntityRegistry.TASMANIAN_DEVIL)).
            addOptionalElement(id(AMEntityRegistry.TIGER)).
            addOptionalElement(id(AMEntityRegistry.TUSKLIN)).
            addOptionalElement(id(AMEntityRegistry.WARPED_TOAD)).
            addOptionalElement(id(AMEntityRegistry.RAIN_FROG)).
            addOptionalElement(id(AMEntityRegistry.RHINOCEROS)).
            addOptionalElement(id(AMEntityRegistry.SUGAR_GLIDER)).
            addOptionalElement(id(AMEntityRegistry.POTOO)).
            addOptionalElement(id(AMEntityRegistry.MUDSKIPPER)).
            addOptionalElement(id(AMEntityRegistry.SKUNK)).
            addOptionalElement(id(AMEntityRegistry.BANANA_SLUG)).
            addOptionalElement(id(AMEntityRegistry.CAIMAN));

        this.getOrCreateRawBuilder(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptionalElement(id(AMEntityRegistry.BALD_EAGLE)).
            addOptionalElement(id(AMEntityRegistry.COSMAW)).
            addOptionalElement(id(AMEntityRegistry.CROW)).
            addOptionalElement(id(AMEntityRegistry.COSMIC_COD)).
            addOptionalElement(id(AMEntityRegistry.FLY)).
            addOptionalElement(id(AMEntityRegistry.HUMMINGBIRD)).
            addOptionalElement(id(AMEntityRegistry.SEAGULL)).
            addOptionalElement(id(AMEntityRegistry.SPECTRE)).
            addOptionalElement(id(AMEntityRegistry.SUNBIRD)).
            addOptionalElement(id(AMEntityRegistry.TOUCAN)).
            addOptionalElement(id(AMEntityRegistry.BLUE_JAY));

        this.getOrCreateRawBuilder(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptionalElement(id(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptionalElement(id(AMEntityRegistry.ANACONDA)).
            addOptionalElement(id(AMEntityRegistry.BLOBFISH)).
            addOptionalElement(id(AMEntityRegistry.CACHALOT_WHALE)).
            addOptionalElement(id(AMEntityRegistry.CATFISH)).
            addOptionalElement(id(AMEntityRegistry.COMB_JELLY)).
            addOptionalElement(id(AMEntityRegistry.CROCODILE)).
            addOptionalElement(id(AMEntityRegistry.DEVILS_HOLE_PUPFISH)).
            addOptionalElement(id(AMEntityRegistry.FLYING_FISH)).
            addOptionalElement(id(AMEntityRegistry.FRILLED_SHARK)).
            addOptionalElement(id(AMEntityRegistry.GIANT_SQUID)).
            addOptionalElement(id(AMEntityRegistry.HAMMERHEAD_SHARK)).
            addOptionalElement(id(AMEntityRegistry.LOBSTER)).
            addOptionalElement(id(AMEntityRegistry.MANTIS_SHRIMP)).
            addOptionalElement(id(AMEntityRegistry.MIMIC_OCTOPUS)).
            addOptionalElement(id(AMEntityRegistry.ORCA)).
            addOptionalElement(id(AMEntityRegistry.PLATYPUS)).
            addOptionalElement(id(AMEntityRegistry.SEAL)).
            addOptionalElement(id(AMEntityRegistry.TERRAPIN)).
            addOptionalElement(id(AMEntityRegistry.MUDSKIPPER)).
            addOptionalElement(id(AMEntityRegistry.CAIMAN)).
            addOptionalElement(id(AMEntityRegistry.TRIOPS));
    }


    /**
     * Returns registry id of an Alex's Mobs entity type.
     */
    private static ResourceLocation id(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType.get());
    }
}
