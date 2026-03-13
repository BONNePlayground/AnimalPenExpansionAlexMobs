package lv.id.bonne.animalpen.expansion.alexmobs.provider.forge;


import com.github.alexthe666.alexsmobs.entity.AMEntityRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ForgeModEntityTypeTagProvider extends EntityTypeTagsProvider
{
    public ForgeModEntityTypeTagProvider(PackOutput arg,
        CompletableFuture<HolderLookup.Provider> completableFuture,
        String modId,
        @Nullable ExistingFileHelper existingFileHelper)
    {
        super(arg, completableFuture, modId, existingFileHelper);
    }


    @Override
    protected void addTags(@NotNull HolderLookup.Provider arg)
    {
        this.tag(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptional(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.getId()).
            addOptional(AMEntityRegistry.ANACONDA.getId()).
            addOptional(AMEntityRegistry.ANTEATER.getId()).
            addOptional(AMEntityRegistry.BISON.getId()).
            addOptional(AMEntityRegistry.CAPUCHIN_MONKEY.getId()).
            addOptional(AMEntityRegistry.COCKROACH.getId()).
            addOptional(AMEntityRegistry.CROCODILE.getId()).
            addOptional(AMEntityRegistry.ELEPHANT.getId()).
            addOptional(AMEntityRegistry.EMU.getId()).
            addOptional(AMEntityRegistry.FLUTTER.getId()).
            addOptional(AMEntityRegistry.ENDERGRADE.getId()).
            addOptional(AMEntityRegistry.ENDERIOPHAGE.getId()).
            addOptional(AMEntityRegistry.FROSTSTALKER.getId()).
            addOptional(AMEntityRegistry.GAZELLE.getId()).
            addOptional(AMEntityRegistry.GELADA_MONKEY.getId()).
            addOptional(AMEntityRegistry.GORILLA.getId()).
            addOptional(AMEntityRegistry.GRIZZLY_BEAR.getId()).
            addOptional(AMEntityRegistry.JERBOA.getId()).
            addOptional(AMEntityRegistry.KANGAROO.getId()).
            addOptional(AMEntityRegistry.KOMODO_DRAGON.getId()).
            addOptional(AMEntityRegistry.LAVIATHAN.getId()).
            addOptional(AMEntityRegistry.LEAFCUTTER_ANT.getId()).
            addOptional(AMEntityRegistry.MANED_WOLF.getId()).
            addOptional(AMEntityRegistry.MOOSE.getId()).
            addOptional(AMEntityRegistry.MUNGUS.getId()).
            addOptional(AMEntityRegistry.PLATYPUS.getId()).
            addOptional(AMEntityRegistry.RACCOON.getId()).
            addOptional(AMEntityRegistry.RATTLESNAKE.getId()).
            addOptional(AMEntityRegistry.ROADRUNNER.getId()).
            addOptional(AMEntityRegistry.SEA_BEAR.getId()).
            addOptional(AMEntityRegistry.SEAL.getId()).
            addOptional(AMEntityRegistry.SHOEBILL.getId()).
            addOptional(AMEntityRegistry.SNOW_LEOPARD.getId()).
            addOptional(AMEntityRegistry.SPECTRE.getId()).
            addOptional(AMEntityRegistry.STRADPOLE.getId()).
            addOptional(AMEntityRegistry.TARANTULA_HAWK.getId()).
            addOptional(AMEntityRegistry.TASMANIAN_DEVIL.getId()).
            addOptional(AMEntityRegistry.TIGER.getId()).
            addOptional(AMEntityRegistry.TUSKLIN.getId()).
            addOptional(AMEntityRegistry.WARPED_TOAD.getId()).
            addOptional(AMEntityRegistry.RAIN_FROG.getId()).
            addOptional(AMEntityRegistry.RHINOCEROS.getId()).
            addOptional(AMEntityRegistry.SUGAR_GLIDER.getId()).
            addOptional(AMEntityRegistry.POTOO.getId()).
            addOptional(AMEntityRegistry.MUDSKIPPER.getId()).
            addOptional(AMEntityRegistry.SKUNK.getId()).
            addOptional(AMEntityRegistry.BANANA_SLUG.getId()).
            addOptional(AMEntityRegistry.CAIMAN.getId());

        this.tag(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptional(AMEntityRegistry.BALD_EAGLE.getId()).
            addOptional(AMEntityRegistry.COSMAW.getId()).
            addOptional(AMEntityRegistry.CROW.getId()).
            addOptional(AMEntityRegistry.COSMIC_COD.getId()).
            addOptional(AMEntityRegistry.FLY.getId()).
            addOptional(AMEntityRegistry.HUMMINGBIRD.getId()).
            addOptional(AMEntityRegistry.SEAGULL.getId()).
            addOptional(AMEntityRegistry.SPECTRE.getId()).
            addOptional(AMEntityRegistry.SUNBIRD.getId()).
            addOptional(AMEntityRegistry.TOUCAN.getId()).
            addOptional(AMEntityRegistry.BLUE_JAY.getId());

        this.tag(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptional(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.getId()).
            addOptional(AMEntityRegistry.ANACONDA.getId()).
            addOptional(AMEntityRegistry.BLOBFISH.getId()).
            addOptional(AMEntityRegistry.CACHALOT_WHALE.getId()).
            addOptional(AMEntityRegistry.CATFISH.getId()).
            addOptional(AMEntityRegistry.COMB_JELLY.getId()).
            addOptional(AMEntityRegistry.CROCODILE.getId()).
            addOptional(AMEntityRegistry.DEVILS_HOLE_PUPFISH.getId()).
            addOptional(AMEntityRegistry.FLYING_FISH.getId()).
            addOptional(AMEntityRegistry.FRILLED_SHARK.getId()).
            addOptional(AMEntityRegistry.GIANT_SQUID.getId()).
            addOptional(AMEntityRegistry.HAMMERHEAD_SHARK.getId()).
            addOptional(AMEntityRegistry.LOBSTER.getId()).
            addOptional(AMEntityRegistry.MANTIS_SHRIMP.getId()).
            addOptional(AMEntityRegistry.MIMIC_OCTOPUS.getId()).
            addOptional(AMEntityRegistry.ORCA.getId()).
            addOptional(AMEntityRegistry.PLATYPUS.getId()).
            addOptional(AMEntityRegistry.SEAL.getId()).
            addOptional(AMEntityRegistry.TERRAPIN.getId()).
            addOptional(AMEntityRegistry.MUDSKIPPER.getId()).
            addOptional(AMEntityRegistry.CAIMAN.getId()).
            addOptional(AMEntityRegistry.TRIOPS.getId());
    }
}