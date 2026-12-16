//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.neoforge;


import java.util.List;
import java.util.Set;

import lv.id.bonne.animalpen.expansion.alexmobs.provider.AlexsMobsAnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.alexmobs.provider.loottable.AlexsMobsGiftLootProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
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

        // Since 26.3 loot tables are reloadable registry entries, written from a registry bootstrap.
        LootTableProvider lootTables = new LootTableProvider(Set.of(),
            List.of(new LootTableProvider.SubProviderEntry(
                context -> () -> new AlexsMobsGiftLootProvider().generate(context::accept),
                LootContextParamSets.GIFT)));

        event.getDefaultPackGenerator().createReloadableRegistryObjects(
            new RegistrySetBuilder().add(Registries.LOOT_TABLE, lootTables::run),
            Set.of("alexsmobs"));
    }
}
