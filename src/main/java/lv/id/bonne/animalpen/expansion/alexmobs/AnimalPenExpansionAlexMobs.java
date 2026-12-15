package lv.id.bonne.animalpen.expansion.alexmobs;


import lv.id.bonne.animalpen.expansion.alexmobs.provider.neoforge.AlexsMobsNeoForgeDataGen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;


// Mob animations are registered in AlexsMobsAnimalPenAddon, which Animal Pen finds by its @AnimalPenPlugin annotation.
@Mod(AnimalPenExpansionAlexMobs.MOD_ID)
public class AnimalPenExpansionAlexMobs
{
    public AnimalPenExpansionAlexMobs(IEventBus modEventBus)
    {
        modEventBus.addListener(AlexsMobsNeoForgeDataGen::gatherData);
    }


    public static final String MOD_ID = "animal_pen_expansion_alex_mobs";
}
