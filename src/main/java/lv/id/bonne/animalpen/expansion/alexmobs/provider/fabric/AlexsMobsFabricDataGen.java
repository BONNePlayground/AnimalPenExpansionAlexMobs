//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.fabric;


import lv.id.bonne.animalpen.expansion.alexmobs.provider.AlexsMobsAnimalInteractionProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Fabric data generation entry point (`fabric-datagen` in fabric.mod.json). Run with `gradlew runDatagen`.
 */
public class AlexsMobsFabricDataGen implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(AlexsMobsAnimalInteractionProvider::new);
        pack.addProvider(FabricModEntityTypeTagProvider::new);
        pack.addProvider(FabricModGiftLootProvider::new);
    }
}
