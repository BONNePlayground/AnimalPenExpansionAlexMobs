package lv.id.bonne.animalpen.expansion.alexmobs.provider.forge;


import lv.id.bonne.animalpen.expansion.alexmobs.AnimalPenExpansionAlexMobs;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.forge.event.lifecycle.GatherDataEvent;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeModDataGen
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();

        if (event.includeServer())
        {
            generator.addProvider(new ForgeModAnimalInteractionProvider(generator));

            generator.addProvider(new ForgeModEntityTypeTagProvider(generator,
                AnimalPenExpansionAlexMobs.MOD_ID,
                event.getExistingFileHelper()));

            generator.addProvider(new ForgeModLootTableProvider(generator));
        }
    }
}