package lv.id.bonne.animalpen.expansion.alexmobs;


import com.github.alexthe666.alexsmobs.entity.*;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import lv.id.bonne.animalpen.registries.AnimalPenMobAnimationsRegistry;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(AnimalPenExpansionAlexMobs.MOD_ID)
public class AnimalPenExpansionAlexMobs
{
    public AnimalPenExpansionAlexMobs()
    {
        IEventBus modBusEvent = FMLJavaModLoadingContext.get().getModEventBus();
        modBusEvent.addListener(this::registerCustomAnimations);
    }


    public void registerCustomAnimations(FMLClientSetupEvent event)
    {
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.ANACONDA.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.BLOBFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CACHALOT_WHALE.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CATFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.COMB_JELLY.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CROCODILE.get(),
            mob -> {
                mob.walkAnimation.update(0.6F, 0.4F);

                if (mob instanceof EntityCrocodile crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.DEVILS_HOLE_PUPFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.FLYING_FISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.FRILLED_SHARK.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.GIANT_SQUID.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.HAMMERHEAD_SHARK.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
         AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.MANTIS_SHRIMP.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.ORCA.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.PLATYPUS.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F);

                if (mob instanceof EntityPlatypus platypus)
                {
                    platypus.prevInWaterProgress = 5;
                    platypus.inWaterProgress = 5;
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.SEAL.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.TERRAPIN.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F);

                if (mob instanceof EntityTerrapin terrapin)
                {
                    terrapin.prevSwimProgress = 5;
                    terrapin.swimProgress = 5;
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.MUDSKIPPER.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CAIMAN.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F);

                if (mob instanceof EntityCaiman crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.TRIOPS.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F));


        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.TOUCAN.get(),
            mob -> {
                if (mob instanceof EntityToucan bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.SEAGULL.get(),
            mob -> {
                if (mob instanceof EntitySeagull bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                    bird.prevFlapAmount = 1f;
                    bird.flapAmount = 1f;
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.HUMMINGBIRD.get(),
            mob -> {
                if (mob instanceof EntityHummingbird bird)
                {
                    bird.setFlying(true);
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.CROW.get(),
            mob -> {
                if (mob instanceof EntityCrow bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.COSMAW.get(),
            mob -> {
                if (mob instanceof EntityCosmaw bird)
                {
                    bird.setFlying(true);
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.BALD_EAGLE.get(),
            mob -> {
                if (mob instanceof EntityBaldEagle bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                    bird.prevFlapAmount = 1f;
                    bird.flapAmount = 1f;
                }
            });


        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(AMEntityRegistry.BLUE_JAY.get(),
            mob -> {
                if (mob instanceof EntityBlueJay bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                    bird.prevFlapAmount = 1f;
                    bird.flapAmount = 1f;
                }
            });
    }



    public static final String MOD_ID = "animal_pen_expansion_alex_mobs";


    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
}
