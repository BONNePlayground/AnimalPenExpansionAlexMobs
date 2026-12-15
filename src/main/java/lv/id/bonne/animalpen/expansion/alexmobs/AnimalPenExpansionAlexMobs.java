package lv.id.bonne.animalpen.expansion.alexmobs;


import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import net.minecraftforge.fml.common.Mod;


// The value here should match an entry in the META-INF/mods.toml file
// Mob animations are registered in AlexsMobsAnimalPenAddon, which Animal Pen finds by its @AnimalPenPlugin annotation.
@Mod(AnimalPenExpansionAlexMobs.MOD_ID)
public class AnimalPenExpansionAlexMobs
{
    public AnimalPenExpansionAlexMobs()
    {
    }


    public static final String MOD_ID = "animal_pen_expansion_alex_mobs";


    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
}
