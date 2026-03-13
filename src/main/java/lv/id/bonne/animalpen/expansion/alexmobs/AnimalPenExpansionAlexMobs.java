package lv.id.bonne.animalpen.expansion.alexmobs;


import com.github.alexthe666.alexsmobs.entity.*;
import com.mojang.logging.LogUtils;
import org.lwjgl.system.CallbackI;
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
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CROCODILE.get(),
            mob -> {
                if (mob instanceof EntityCrocodile crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.LOBSTER.get(),
            mob -> {
                if (mob instanceof EntityLobster lobster)
                {
                    lobster.animationSpeedOld = 0;
                    lobster.animationSpeed = 0.1f;
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.PLATYPUS.get(),
            mob -> {
                if (mob instanceof EntityPlatypus platypus)
                {
                    platypus.prevInWaterProgress = 5;
                    platypus.inWaterProgress = 5;
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.TERRAPIN.get(),
            mob -> {
                if (mob instanceof EntityTerrapin terrapin)
                {
                    terrapin.prevSwimProgress = 5;
                    terrapin.swimProgress = 5;
                }
            });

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

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(AMEntityRegistry.CAIMAN.get(),
            mob -> {
                if (mob instanceof EntityCaiman crocodile)
                {
                    crocodile.prevSwimProgress = 5;
                    crocodile.swimProgress = 5;
                }
            });
    }



    public static final String MOD_ID = "animal_pen_expansion_alex_mobs";


    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
}
