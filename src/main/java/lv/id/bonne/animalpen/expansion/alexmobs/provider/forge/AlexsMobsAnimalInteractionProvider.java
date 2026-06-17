//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider.forge;


import com.github.alexthe666.alexsmobs.AlexsMobs;
import com.github.alexthe666.alexsmobs.block.AMBlockRegistry;
import com.github.alexthe666.alexsmobs.entity.AMEntityRegistry;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import com.github.alexthe666.alexsmobs.misc.AMTagRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;


public class AlexsMobsAnimalInteractionProvider extends AnimalInteractionProvider
{
    public AlexsMobsAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
    }


    @Override
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        return this.registries.thenCompose(provider ->
        {
            List<CompletableFuture<?>> futureList = new ArrayList<>();

            // Meat items for eaters.
            Item[] meat = ForgeRegistries.ITEMS.getValues().stream().
                filter(Item::isEdible).
                filter(item -> item.getFoodProperties() != null).
                filter(item -> item.getFoodProperties().isMeat()).
                filter(item -> item != Items.ROTTEN_FLESH).
                toArray(Item[]::new);

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.COD)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("shearing").
                            ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                                CustomIngredient.of(AnimalPenTags.FORGE_SHEARS),
                                CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                "animal_interactions/shear/snapping_trutle"), 320, true)).
                            consume(new ConsumerEntry.Damage(1)).
                            cooldown(new CooldownEntry.Static(1200)).
                            sound(SoundEvents.SHEEP_SHEAR.getLocation()).
                            redstoneBit(2).
                            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
                            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(),
                                null,
                                false)).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
                            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                                CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.ALLIGATOR_SNAPPING_TURTLE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ANACONDA.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.CHICKEN, Items.COOKED_CHICKEN)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("shed").
                            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(),
                                "loot_table",
                                AlexsMobs.MODID +
                                    ":animal_interactions/drop/snake_skin")).
                            cooldown(new CooldownEntry.Randomized(1000, 3000)).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.ANACONDA_SLITHER.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ANTEATER.get(),
                this.generateFood(CustomIngredient.of(AMItemRegistry.LEAFCUTTER_ANT_PUPA.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BALD_EAGLE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.BALD_EAGLE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BISON.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("shearing").
                            ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                                CustomIngredient.of(AnimalPenTags.FORGE_SHEARS),
                                CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                "animal_interactions/shear/bison_fur"), 320, true)).
                            consume(new ConsumerEntry.Damage(1)).
                            cooldown(new CooldownEntry.Static(1200)).
                            sound(SoundEvents.SHEEP_SHEAR.getLocation()).
                            redstoneBit(2).
                            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
                            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(),
                                null,
                                false)).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                                CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.BISON_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BLOBFISH.get(),
                List.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.BLOBFISH_BUCKET.get(), 1)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CACHALOT_WHALE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.CACHALOT_WHALE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CAPUCHIN_MONKEY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.CAPUCHIN_MONKEY_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CATFISH.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SEA_PICKLE)).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                        AMItemRegistry.SMALL_CATFISH_BUCKET.get(),
                        2))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COCKROACH.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SUGAR)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("eggs").
                        ingredient(CustomIngredient.of(Items.BUCKET)).
                        lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                "animal_interactions/bucket/cockroach_egg"),
                            320,
                            true)).
                        cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                        redstoneBit(2).
                        textLines(TextEntry.ready("display.animal_pen.full_ready",
                            CustomIngredient.of(AMItemRegistry.COCKROACH_OOTHECA.get()))).
                        textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                            CustomIngredient.of(AMItemRegistry.COCKROACH_OOTHECA.get()))).
                        build())).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COMB_JELLY.get(),
                List.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.COMB_JELLY_BUCKET.get(), 1)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COSMAW.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.COSMIC_COD.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.COSMAW_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COSMIC_COD.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SEAGRASS, Items.KELP)).stream(),
                        Stream.of(this.generateBucketable(Items.BUCKET, AMItemRegistry.COSMIC_COD_BUCKET.get(), 2)))
                    .toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CROCODILE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                    "animal_interactions/bucket/crocodile_egg"),
                                320,
                                true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            redstoneBit(2).
                            sound(SoundEvents.TURTLE_LAY_EGG.getLocation()).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMBlockRegistry.CROCODILE_EGG.get().asItem()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(AMBlockRegistry.CROCODILE_EGG.get().asItem()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.CROCODILE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CROW.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.PUMPKIN_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.CROW_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.DEVILS_HOLE_PUPFISH.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.MOSS_BLOCK,
                        Items.MOSS_CARPET,
                        Items.MOSSY_COBBLESTONE,
                        Items.MOSSY_STONE_BRICKS)).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                        AMItemRegistry.DEVILS_HOLE_PUPFISH_BUCKET.get(),
                        2))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ELEPHANT.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.ACACIA_BLOSSOM.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.ELEPHANT_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.EMU.get(),
                Stream.concat(this.generateFood(CustomIngredient.merge(
                        CustomIngredient.of(Items.APPLE, Items.GRASS),
                        CustomIngredient.of(ItemTags.LEAVES))).stream(),
                    Stream.of(AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                    "animal_interactions/bucket/emu_egg"),
                                40,
                                true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            redstoneBit(2).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMItemRegistry.EMU_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(AMItemRegistry.EMU_EGG.get()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.EMU_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ENDERGRADE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.CHORUS_FRUIT)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.ENDERGRADE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ENDERIOPHAGE.get(),
                this.generateFood(CustomIngredient.of(Items.WHEAT)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLUTTER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.BONE_MEAL)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.FLUTTER_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.FLY_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLYING_FISH.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.KELP, Items.SEAGRASS)).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                        AMItemRegistry.FLYING_FISH_BUCKET.get(),
                        2))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FRILLED_SHARK.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                        AMItemRegistry.FRILLED_SHARK_BUCKET.get(),
                        2))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FROSTSTALKER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.PORKCHOP, Items.COOKED_PORKCHOP))
                        .stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.FROSTSTALKER_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GAZELLE.get(),
                this.generateFood(CustomIngredient.of(Items.WHEAT, AMItemRegistry.ACACIA_BLOSSOM.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GELADA_MONKEY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.GELADA_MONKEY_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GIANT_SQUID.get(),
                this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GORILLA.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.BANANAS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.GORILLA_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GRIZZLY_BEAR.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SALMON)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.GRIZZLY_BEAR_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.HAMMERHEAD_SHARK.get(),
                this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.HUMMINGBIRD.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FLOWERS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.HUMMINGBIRD_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.JERBOA.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.JERBOA_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.KANGAROO.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH, Items.GRASS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.KANGAROO_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.KOMODO_DRAGON.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.KOMODO_DRAGON_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LAVIATHAN.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.LAVIATHAN_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LEAFCUTTER_ANT.get(),
                this.generateFood(CustomIngredient.of(AMItemRegistry.GONGYLIDIA.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LOBSTER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                        Stream.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.LOBSTER_BUCKET.get(), 2)))
                    .toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MANED_WOLF.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.APPLE,
                        Items.RABBIT,
                        Items.COOKED_RABBIT,
                        Items.CHICKEN,
                        Items.COOKED_CHICKEN)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.MANED_WOLF_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MANTIS_SHRIMP.get(),
                this.generateFood(CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(),
                    AMItemRegistry.COOKED_LOBSTER_TAIL.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MIMIC_OCTOPUS.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.TROPICAL_FISH)).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                            AMItemRegistry.MIMIC_OCTOPUS_BUCKET.get(),
                            2),
                        this.generateAmbientSound(AMSoundRegistry.MIMIC_OCTOPUS_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MOOSE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.DANDELION)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("antler_drop").
                            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(),
                                "loot_table",
                                AlexsMobs.MODID +
                                    "animal_interactions/drop/moose_antler")).
                            cooldown(new CooldownEntry.Randomized(168000, 240000)).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.MOOSE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MUNGUS.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get())).stream(),
                    Stream.of(AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                    "animal_interactions/bucket/mungal_spores"),
                                40,
                                true)).
                            cooldown(new CooldownEntry.Linear(24000, -20, 200)).
                            redstoneBit(2).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.MUNGUS_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ORCA.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SALMON)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.ORCA_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.PLATYPUS.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(),
                        AMItemRegistry.COOKED_LOBSTER_TAIL.get())).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.PLATYPUS_BUCKET.get(), 2),
                        this.generateAmbientSound(AMSoundRegistry.PLATYPUS_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RACCOON.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.RACCOON_FOODSTUFFS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.RACCOON_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RATTLESNAKE.get(),
                Stream.concat(this.generateFood(CustomIngredient.merge(CustomIngredient.of(meat),
                        CustomIngredient.of(Items.COD,
                            Items.COOKED_COD,
                            Items.SALMON,
                            Items.COOKED_SALMON,
                            Items.TROPICAL_FISH,
                            Items.PUFFERFISH,
                            Items.RABBIT_STEW))).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.RATTLESNAKE_LOOP.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ROADRUNNER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("shearing").
                            ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                                CustomIngredient.of(AnimalPenTags.FORGE_SHEARS),
                                CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                    "animal_interactions/shear/roadrunner_feather"),
                                320,
                                true)).
                            cooldown(new CooldownEntry.Linear(24000, -20, 200)).
                            redstoneBit(2).
                            sound(SoundEvents.SHEEP_SHEAR.getLocation()).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMItemRegistry.ROADRUNNER_FEATHER.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                                CustomIngredient.of(AMItemRegistry.ROADRUNNER_FEATHER.get()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.ROADRUNNER_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEA_BEAR.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.GRIZZLY_BEAR_DIE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEAGULL.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.COD)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SEAGULL_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEAL.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SEAL_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SHOEBILL.get(),
                List.of(this.generateAmbientSound(AMSoundRegistry.SHOEBILL_HURT.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SNOW_LEOPARD.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.MOOSE_RIBS.get(),
                        AMItemRegistry.COOKED_MOOSE_RIBS.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SNOW_LEOPARD_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SPECTRE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.SOUL_HEART.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SPECTRE_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.STRADPOLE.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())).stream(),
                        Stream.of(this.generateBucketable(Items.LAVA_BUCKET, AMItemRegistry.TERRAPIN_BUCKET.get(), 2)))
                    .toList(),
                AlexsMobs.MODID));

            // TODO: sunbird effect could be send to players every X.
            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SUNBIRD.get(),
                List.of(this.generateAmbientSound(AMSoundRegistry.SUNBIRD_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TARANTULA_HAWK.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.FERMENTED_SPIDER_EYE)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.TARANTULA_HAWK_WING.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TASMANIAN_DEVIL.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(meat)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.TASMANIAN_DEVIL_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TERRAPIN.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SEAGRASS)).stream(),
                        Stream.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.TERRAPIN_BUCKET.get(), 2)))
                    .toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TIGER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.TIGER_BREEDABLES)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.TIGER_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TOUCAN.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.EGG)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.TOUCAN_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TUSKLIN.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.RED_MUSHROOM)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.TUSKLIN_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.WARPED_TOAD.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.WARPED_TOAD_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RAIN_FROG.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.RAIN_FROG_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.POTOO.get(),
                this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SUGAR_GLIDER.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.HONEYCOMB)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SUGAR_GLIDER_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RHINOCEROS.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH, Items.GRASS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.RHINOCEROS_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MUDSKIPPER.get(),
                Stream.concat(this.generateFood(CustomIngredient.merge(
                        CustomIngredient.of(AMTagRegistry.INSECT_ITEMS),
                        CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get()))).stream(),
                    Stream.of(this.generateBucketable(Items.WATER_BUCKET,
                            AMItemRegistry.MUDSKIPPER_BUCKET.get(),
                            2),
                        this.generateAmbientSound(AMSoundRegistry.MUDSKIPPER_WALK.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SKUNK.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.SWEET_BERRIES)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.SKUNK_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BANANA_SLUG.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.BROWN_MUSHROOM)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("slug_slime_drop").
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(),
                            "loot_table",
                            AlexsMobs.MODID +
                                "animal_interactions/drop/slug_slime")).
                        cooldown(new CooldownEntry.Randomized(12000, 24000)).
                        build())).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BLUE_JAY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMTagRegistry.BLUE_JAY_FOODSTUFFS)).stream(),
                    Stream.of(this.generateAmbientSound(AMSoundRegistry.BLUE_JAY_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CAIMAN.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(AMItemRegistry.RAW_CATFISH.get(),
                        AMItemRegistry.COOKED_CATFISH.get())).stream(),
                    Stream.of(AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                    "animal_interactions/bucket/caiman_egg"),
                                320,
                                true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(AMBlockRegistry.CAIMAN_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(AMBlockRegistry.CAIMAN_EGG.get()))).
                            build(),
                        this.generateAmbientSound(AMSoundRegistry.CAIMAN_IDLE.get()))).toList(),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TRIOPS.get(),
                Stream.concat(this.generateFood(CustomIngredient.merge(CustomIngredient.of(Tags.Items.CROPS_CARROT),
                            CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get()))).stream(),
                        Stream.of(AnimalInteractionBuilder.create("eggs").
                                ingredient(CustomIngredient.of(Items.BUCKET)).
                                lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID,
                                        "animal_interactions/bucket/triops_egg"),
                                    320,
                                    true)).
                                cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                                redstoneBit(2).
                                textLines(TextEntry.ready("display.animal_pen.full_ready",
                                    CustomIngredient.of(AMBlockRegistry.TRIOPS_EGGS.get()))).
                                textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                    CustomIngredient.of(AMBlockRegistry.TRIOPS_EGGS.get()))).
                                build(),
                            this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.TRIOPS_BUCKET.get(), 3)))
                    .toList(),
                AlexsMobs.MODID));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }
}