//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.neoforge;


import lv.id.bonne.animalpen.expansion.alexmobs.provider.AlexsMobsAnimalInteractionProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;


/**
 * NeoForge data generation. Run with `gradlew runServerData`.
 */
public class AlexsMobsNeoForgeDataGen
{
    public static void gatherData(GatherDataEvent.Server event)
    {
        event.createProvider(AlexsMobsAnimalInteractionProvider::new);
        event.createProvider(NeoForgeModEntityTypeTagProvider::new);
        event.createProvider(NeoForgeModLootTableProvider::new);
    }
}
