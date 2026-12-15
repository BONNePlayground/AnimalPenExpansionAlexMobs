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
import net.neoforged.neoforge.common.data.ExistingFileHelper;


public class NeoForgeModEntityTypeTagProvider extends EntityTypeTagsProvider
{
    public NeoForgeModEntityTypeTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture,
        ExistingFileHelper existingFileHelper)
    {
        super(output, registriesFuture, AnimalPenExpansionAlexMobs.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.tag(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptional(id(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptional(id(AMEntityRegistry.ANACONDA)).
            addOptional(id(AMEntityRegistry.ANTEATER)).
            addOptional(id(AMEntityRegistry.BISON)).
            addOptional(id(AMEntityRegistry.CAPUCHIN_MONKEY)).
            addOptional(id(AMEntityRegistry.COCKROACH)).
            addOptional(id(AMEntityRegistry.CROCODILE)).
            addOptional(id(AMEntityRegistry.ELEPHANT)).
            addOptional(id(AMEntityRegistry.EMU)).
            addOptional(id(AMEntityRegistry.FLUTTER)).
            addOptional(id(AMEntityRegistry.ENDERGRADE)).
            addOptional(id(AMEntityRegistry.ENDERIOPHAGE)).
            addOptional(id(AMEntityRegistry.FROSTSTALKER)).
            addOptional(id(AMEntityRegistry.GAZELLE)).
            addOptional(id(AMEntityRegistry.GELADA_MONKEY)).
            addOptional(id(AMEntityRegistry.GORILLA)).
            addOptional(id(AMEntityRegistry.GRIZZLY_BEAR)).
            addOptional(id(AMEntityRegistry.JERBOA)).
            addOptional(id(AMEntityRegistry.KANGAROO)).
            addOptional(id(AMEntityRegistry.KOMODO_DRAGON)).
            addOptional(id(AMEntityRegistry.LAVIATHAN)).
            addOptional(id(AMEntityRegistry.LEAFCUTTER_ANT)).
            addOptional(id(AMEntityRegistry.MANED_WOLF)).
            addOptional(id(AMEntityRegistry.MOOSE)).
            addOptional(id(AMEntityRegistry.MUNGUS)).
            addOptional(id(AMEntityRegistry.PLATYPUS)).
            addOptional(id(AMEntityRegistry.RACCOON)).
            addOptional(id(AMEntityRegistry.RATTLESNAKE)).
            addOptional(id(AMEntityRegistry.ROADRUNNER)).
            addOptional(id(AMEntityRegistry.SEA_BEAR)).
            addOptional(id(AMEntityRegistry.SEAL)).
            addOptional(id(AMEntityRegistry.SHOEBILL)).
            addOptional(id(AMEntityRegistry.SNOW_LEOPARD)).
            addOptional(id(AMEntityRegistry.SPECTRE)).
            addOptional(id(AMEntityRegistry.STRADPOLE)).
            addOptional(id(AMEntityRegistry.TARANTULA_HAWK)).
            addOptional(id(AMEntityRegistry.TASMANIAN_DEVIL)).
            addOptional(id(AMEntityRegistry.TIGER)).
            addOptional(id(AMEntityRegistry.TUSKLIN)).
            addOptional(id(AMEntityRegistry.WARPED_TOAD)).
            addOptional(id(AMEntityRegistry.RAIN_FROG)).
            addOptional(id(AMEntityRegistry.RHINOCEROS)).
            addOptional(id(AMEntityRegistry.SUGAR_GLIDER)).
            addOptional(id(AMEntityRegistry.POTOO)).
            addOptional(id(AMEntityRegistry.MUDSKIPPER)).
            addOptional(id(AMEntityRegistry.SKUNK)).
            addOptional(id(AMEntityRegistry.BANANA_SLUG)).
            addOptional(id(AMEntityRegistry.CAIMAN));

        this.tag(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptional(id(AMEntityRegistry.BALD_EAGLE)).
            addOptional(id(AMEntityRegistry.COSMAW)).
            addOptional(id(AMEntityRegistry.CROW)).
            addOptional(id(AMEntityRegistry.COSMIC_COD)).
            addOptional(id(AMEntityRegistry.FLY)).
            addOptional(id(AMEntityRegistry.HUMMINGBIRD)).
            addOptional(id(AMEntityRegistry.SEAGULL)).
            addOptional(id(AMEntityRegistry.SPECTRE)).
            addOptional(id(AMEntityRegistry.SUNBIRD)).
            addOptional(id(AMEntityRegistry.TOUCAN)).
            addOptional(id(AMEntityRegistry.BLUE_JAY));

        this.tag(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptional(id(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE)).
            addOptional(id(AMEntityRegistry.ANACONDA)).
            addOptional(id(AMEntityRegistry.BLOBFISH)).
            addOptional(id(AMEntityRegistry.CACHALOT_WHALE)).
            addOptional(id(AMEntityRegistry.CATFISH)).
            addOptional(id(AMEntityRegistry.COMB_JELLY)).
            addOptional(id(AMEntityRegistry.CROCODILE)).
            addOptional(id(AMEntityRegistry.DEVILS_HOLE_PUPFISH)).
            addOptional(id(AMEntityRegistry.FLYING_FISH)).
            addOptional(id(AMEntityRegistry.FRILLED_SHARK)).
            addOptional(id(AMEntityRegistry.GIANT_SQUID)).
            addOptional(id(AMEntityRegistry.HAMMERHEAD_SHARK)).
            addOptional(id(AMEntityRegistry.LOBSTER)).
            addOptional(id(AMEntityRegistry.MANTIS_SHRIMP)).
            addOptional(id(AMEntityRegistry.MIMIC_OCTOPUS)).
            addOptional(id(AMEntityRegistry.ORCA)).
            addOptional(id(AMEntityRegistry.PLATYPUS)).
            addOptional(id(AMEntityRegistry.SEAL)).
            addOptional(id(AMEntityRegistry.TERRAPIN)).
            addOptional(id(AMEntityRegistry.MUDSKIPPER)).
            addOptional(id(AMEntityRegistry.CAIMAN)).
            addOptional(id(AMEntityRegistry.TRIOPS));
    }


    /**
     * Returns registry id of an Alex's Mobs entity type.
     */
    private static ResourceLocation id(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType.get());
    }
}
