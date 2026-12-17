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
 * Animal Pen addon entry point. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 */
@AnimalPenPlugin
public class AlexsMobsAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void registerClient(AnimalPenClientRegistrar registrar)
    {
        registrar.registerAquariumAnimation(AMEntityRegistry.CROCODILE.get(),
            mob -> {
                if (mob instanceof EntityCrocodile crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });

        registrar.registerAquariumAnimation(AMEntityRegistry.LOBSTER.get(),
            mob -> {
                if (mob instanceof EntityLobster lobster)
                {
                    lobster.animationSpeedOld = 0;
                    lobster.animationSpeed = 0.1f;
                }
            },
            -8 / 16F);

        // Bottom dwellers: no animation, only lowered to the aquarium floor.
        registrar.registerAquariumAnimation(AMEntityRegistry.MANTIS_SHRIMP.get(),
            mob -> {},
            -8 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.MIMIC_OCTOPUS.get(),
            mob -> {},
            -8 / 16F);

        // Whales: only lowered, so they fit the aquarium.
        registrar.registerAquariumAnimation(AMEntityRegistry.CACHALOT_WHALE.get(),
            mob -> {},
            -4 / 16F);
        registrar.registerAquariumAnimation(AMEntityRegistry.ORCA.get(),
            mob -> {},
            -4 / 16F);

        registrar.registerAquariumAnimation(AMEntityRegistry.PLATYPUS.get(),
            mob -> {
                if (mob instanceof EntityPlatypus platypus)
                {
                    platypus.prevInWaterProgress = 5;
                    platypus.inWaterProgress = 5;
                }
            });

        registrar.registerAquariumAnimation(AMEntityRegistry.TERRAPIN.get(),
            mob -> {
                if (mob instanceof EntityTerrapin terrapin)
                {
                    terrapin.prevSwimProgress = 5;
                    terrapin.swimProgress = 5;
                }
            });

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

        registrar.registerAquariumAnimation(AMEntityRegistry.CAIMAN.get(),
            mob -> {
                if (mob instanceof EntityCaiman crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
    }
}
