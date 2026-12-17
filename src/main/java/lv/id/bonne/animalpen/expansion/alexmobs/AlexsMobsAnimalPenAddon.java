//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs;


import com.github.alexthe666.alexsmobs.entity.*;

import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenClientRegistrar;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;


/**
 * Animal Pen addon entry point. On Fabric Animal Pen finds it through the `animal_pen` entry point in fabric.mod.json.
 */
@AnimalPenPlugin
public class AlexsMobsAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void registerClient(AnimalPenClientRegistrar registrar)
    {
        registrar.registerAquariumAnimation(AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.ANACONDA.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.BLOBFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.CACHALOT_WHALE.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F),
            -4 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.CATFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.COMB_JELLY.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.CROCODILE.get(),
            mob -> {
                mob.walkAnimation.update(0.6F, 0.4F, 1.0F);

                if (mob instanceof EntityCrocodile crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
        registrar.registerAquariumAnimation(AMEntityRegistry.DEVILS_HOLE_PUPFISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.FLYING_FISH.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.FRILLED_SHARK.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.GIANT_SQUID.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.HAMMERHEAD_SHARK.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.MANTIS_SHRIMP.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F),
            -8 / 16F);
        // Bottom dwellers: no animation, only lowered to the aquarium floor.
        registrar.registerAquariumAnimation(AMEntityRegistry.LOBSTER.get(),
            mob -> {},
            -8 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.MIMIC_OCTOPUS.get(),
            mob -> {},
            -8 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.ORCA.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F),
            -4 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.PLATYPUS.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F, 1.0F);

                if (mob instanceof EntityPlatypus platypus)
                {
                    platypus.prevInWaterProgress = 5;
                    platypus.inWaterProgress = 5;
                }
            });
        registrar.registerAquariumAnimation(AMEntityRegistry.SEAL.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.TERRAPIN.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F, 1.0F);

                if (mob instanceof EntityTerrapin terrapin)
                {
                    terrapin.prevSwimProgress = 5;
                    terrapin.swimProgress = 5;
                }
            });
        registrar.registerAquariumAnimation(AMEntityRegistry.MUDSKIPPER.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));
        registrar.registerAquariumAnimation(AMEntityRegistry.CAIMAN.get(),
            mob ->
            {
                mob.walkAnimation.update(0.6F, 0.4F, 1.0F);

                if (mob instanceof EntityCaiman crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
        registrar.registerAquariumAnimation(AMEntityRegistry.TRIOPS.get(),
            mob -> mob.walkAnimation.update(0.6F, 0.4F, 1.0F));

        registrar.registerAviaryAnimation(AMEntityRegistry.TOUCAN.get(),
            mob -> {
                if (mob instanceof EntityToucan bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                }
            });

        registrar.registerAviaryAnimation(AMEntityRegistry.SEAGULL.get(),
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

        registrar.registerAviaryAnimation(AMEntityRegistry.HUMMINGBIRD.get(),
            mob -> {
                if (mob instanceof EntityHummingbird bird)
                {
                    bird.setFlying(true);
                }
            });

        registrar.registerAviaryAnimation(AMEntityRegistry.CROW.get(),
            mob -> {
                if (mob instanceof EntityCrow bird)
                {
                    bird.setFlying(true);

                    bird.prevFlyProgress = 5;
                    bird.flyProgress = 5;
                }
            });

        registrar.registerAviaryAnimation(AMEntityRegistry.COSMAW.get(),
            mob -> {
                if (mob instanceof EntityCosmaw bird)
                {
                    bird.setFlying(true);
                }
            });

        registrar.registerAviaryAnimation(AMEntityRegistry.BALD_EAGLE.get(),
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

        registrar.registerAviaryAnimation(AMEntityRegistry.BLUE_JAY.get(),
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
}
