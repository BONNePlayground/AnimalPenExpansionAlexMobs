package lv.id.bonne.animalpen.expansion.alexmobs.provider.forge;


import lv.id.bonne.animalpen.expansion.alexmobs.AnimalPenExpansionAlexMobs;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeModDataGen
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();

        generator.addProvider(event.includeServer(),
            new ForgeModAnimalInteractionProvider(generator));

        generator.addProvider(event.includeServer(),
            new ForgeModEntityTypeTagProvider(generator,
                AnimalPenExpansionAlexMobs.MOD_ID,
                event.getExistingFileHelper()));

        generator.addProvider(event.includeServer(),
            new ForgeModLootTableProvider(generator));
    }
}