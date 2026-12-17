package lv.id.bonne.animalpen.expansion.alexmobs.provider.loottable.forge;


import com.github.alexthe666.alexsmobs.AlexsMobs;
import com.github.alexthe666.alexsmobs.block.AMBlockRegistry;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import java.util.function.BiConsumer;

import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;


public class AlexsMobsGiftLootProvider implements LootTableSubProvider
{
    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer)
    {
        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/cockroach_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.COCKROACH_OOTHECA.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/crocodile_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(UniformGenerator.between(1, 2)).
                add(LootItem.lootTableItem(AMBlockRegistry.CROCODILE_EGG.get().asItem())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/emu_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.EMU_EGG.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/bison_fur"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                // Alex's Mobs drops 2-3 fur per shear.
                setRolls(UniformGenerator.between(2, 3)).
                add(LootItem.lootTableItem(AMItemRegistry.BISON_FUR.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/snapping_trutle"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                // Alex's Mobs gives a 5% scute chance per moss level; pens have no moss, so a fixed 5% is used.
                add(LootItem.lootTableItem(AMItemRegistry.SPIKED_SCUTE.get()).setWeight(1)).
                add(LootItem.lootTableItem(Items.SEAGRASS).setWeight(19)))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/drop/snake_skin"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.SHED_SNAKE_SKIN.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/drop/moose_antler"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.MOOSE_ANTLER.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/mungal_spores"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.MUNGAL_SPORES.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/roadrunner_feather"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.ROADRUNNER_FEATHER.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/drop/slug_slime"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMItemRegistry.BANANA_SLUG_SLIME.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/caiman_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(UniformGenerator.between(1, 4)).
                add(LootItem.lootTableItem(AMBlockRegistry.CAIMAN_EGG.get().asItem())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/triops_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(AMBlockRegistry.TRIOPS_EGGS.get().asItem())))
        );
    }
}