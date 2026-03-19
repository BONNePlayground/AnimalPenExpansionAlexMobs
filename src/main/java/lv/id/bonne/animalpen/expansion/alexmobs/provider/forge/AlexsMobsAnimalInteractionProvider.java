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

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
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
import net.minecraft.data.DataProvider;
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
        this.registry = lookupProvider;
    }


    @Override
    public CompletableFuture<?> run(CachedOutput cache)
    {
        this.injectCustomOrder();

        CompletableFuture<?> future = this.registry.thenCompose(provider ->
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
                List.of(this.generateFood(CustomIngredient.of(Items.COD)),
                    AnimalInteractionBuilder.create("shearing").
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
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
                        textLines(TextEntry.ready("display.animal_pen.full_ready",
                            CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
                        textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                            CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
                        build(),
                    this.generateAmbientSound(AMSoundRegistry.ALLIGATOR_SNAPPING_TURTLE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ANACONDA.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.CHICKEN, Items.COOKED_CHICKEN)),
                    AnimalInteractionBuilder.create("shed").
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID +
                            ":animal_interactions/drop/snake_skin")).
                        cooldown(new CooldownEntry.Randomized(1000, 3000)).
                        build(),
                    this.generateAmbientSound(AMSoundRegistry.ANACONDA_SLITHER.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ANTEATER.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.LEAFCUTTER_ANT_PUPA.get()))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BALD_EAGLE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)),
                    this.generateAmbientSound(AMSoundRegistry.BALD_EAGLE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BISON.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.WHEAT)),
                    AnimalInteractionBuilder.create("shearing").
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
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
                        textLines(TextEntry.ready("display.animal_pen.full_ready",
                            CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
                        textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                            CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
                        build(),
                    this.generateAmbientSound(AMSoundRegistry.BISON_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BLOBFISH.get(),
                List.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.BLOBFISH_BUCKET.get(), 1)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CACHALOT_WHALE.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                    this.generateAmbientSound(AMSoundRegistry.CACHALOT_WHALE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CAPUCHIN_MONKEY.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)),
                    this.generateAmbientSound(AMSoundRegistry.CAPUCHIN_MONKEY_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CATFISH.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SEA_PICKLE)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.SMALL_CATFISH_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COCKROACH.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SUGAR)),
                    AnimalInteractionBuilder.create("eggs").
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
                        build()),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COMB_JELLY.get(),
                List.of(this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.COMB_JELLY_BUCKET.get(), 1)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COSMAW.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.COSMIC_COD.get())),
                    this.generateAmbientSound(AMSoundRegistry.COSMAW_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.COSMIC_COD.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SEAGRASS, Items.KELP)),
                    this.generateBucketable(Items.BUCKET, AMItemRegistry.COSMIC_COD_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CROCODILE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)),
                    AnimalInteractionBuilder.create("eggs").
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
                    this.generateAmbientSound(AMSoundRegistry.CROCODILE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CROW.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.PUMPKIN_SEEDS)),
                    this.generateAmbientSound(AMSoundRegistry.CROW_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.DEVILS_HOLE_PUPFISH.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.MOSS_BLOCK,
                        Items.MOSS_CARPET,
                        Items.MOSSY_COBBLESTONE,
                        Items.MOSSY_STONE_BRICKS)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.DEVILS_HOLE_PUPFISH_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ELEPHANT.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.ACACIA_BLOSSOM.get())),
                    this.generateAmbientSound(AMSoundRegistry.ELEPHANT_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.EMU.get(),
                List.of(this.generateFood(CustomIngredient.merge(
                        CustomIngredient.of(Items.APPLE, Items.GRASS),
                        CustomIngredient.of(ItemTags.LEAVES))),
                    AnimalInteractionBuilder.create("eggs").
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
                    this.generateAmbientSound(AMSoundRegistry.EMU_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ENDERGRADE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.CHORUS_FRUIT)),
                    this.generateAmbientSound(AMSoundRegistry.ENDERGRADE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ENDERIOPHAGE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.WHEAT))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLUTTER.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.BONE_MEAL)),
                    this.generateAmbientSound(AMSoundRegistry.FLUTTER_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLY.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)),
                    this.generateAmbientSound(AMSoundRegistry.FLY_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FLYING_FISH.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.KELP, Items.SEAGRASS)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.FLYING_FISH_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FRILLED_SHARK.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.FRILLED_SHARK_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.FROSTSTALKER.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.PORKCHOP, Items.COOKED_PORKCHOP)),
                    this.generateAmbientSound(AMSoundRegistry.FROSTSTALKER_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GAZELLE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.WHEAT, AMItemRegistry.ACACIA_BLOSSOM.get()))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GELADA_MONKEY.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH)),
                    this.generateAmbientSound(AMSoundRegistry.GELADA_MONKEY_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GIANT_SQUID.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GORILLA.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.BANANAS)),
                    this.generateAmbientSound(AMSoundRegistry.GORILLA_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.GRIZZLY_BEAR.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SALMON)),
                    this.generateAmbientSound(AMSoundRegistry.GRIZZLY_BEAR_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.HAMMERHEAD_SHARK.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.HUMMINGBIRD.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FLOWERS)),
                    this.generateAmbientSound(AMSoundRegistry.HUMMINGBIRD_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.JERBOA.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)),
                    this.generateAmbientSound(AMSoundRegistry.JERBOA_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.KANGAROO.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH, Items.GRASS)),
                    this.generateAmbientSound(AMSoundRegistry.KANGAROO_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.KOMODO_DRAGON.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.ROTTEN_FLESH)),
                    this.generateAmbientSound(AMSoundRegistry.KOMODO_DRAGON_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LAVIATHAN.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())),
                    this.generateAmbientSound(AMSoundRegistry.LAVIATHAN_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LEAFCUTTER_ANT.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.GONGYLIDIA.get()))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.LOBSTER.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.LOBSTER_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MANED_WOLF.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.APPLE,
                        Items.RABBIT,
                        Items.COOKED_RABBIT,
                        Items.CHICKEN,
                        Items.COOKED_CHICKEN)),
                    this.generateAmbientSound(AMSoundRegistry.MANED_WOLF_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MANTIS_SHRIMP.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(),
                    AMItemRegistry.COOKED_LOBSTER_TAIL.get()))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MIMIC_OCTOPUS.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.TROPICAL_FISH)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.MIMIC_OCTOPUS_BUCKET.get(), 2),
                    this.generateAmbientSound(AMSoundRegistry.MIMIC_OCTOPUS_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MOOSE.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.DANDELION)),
                    AnimalInteractionBuilder.create("antler_drop").
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID +
                            "animal_interactions/drop/moose_antler")).
                        cooldown(new CooldownEntry.Randomized(168000, 240000)).
                        build(),
                    this.generateAmbientSound(AMSoundRegistry.MOOSE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MUNGUS.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get())),
                    AnimalInteractionBuilder.create("eggs").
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
                    this.generateAmbientSound(AMSoundRegistry.MUNGUS_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ORCA.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SALMON)),
                    this.generateAmbientSound(AMSoundRegistry.ORCA_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.PLATYPUS.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(),
                        AMItemRegistry.COOKED_LOBSTER_TAIL.get())),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.PLATYPUS_BUCKET.get(), 2),
                    this.generateAmbientSound(AMSoundRegistry.PLATYPUS_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RACCOON.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.RACCOON_FOODSTUFFS)),
                    this.generateAmbientSound(AMSoundRegistry.RACCOON_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RATTLESNAKE.get(),
                List.of(this.generateFood(CustomIngredient.merge(CustomIngredient.of(meat),
                        CustomIngredient.of(Items.COD,
                            Items.COOKED_COD,
                            Items.SALMON,
                            Items.COOKED_SALMON,
                            Items.TROPICAL_FISH,
                            Items.PUFFERFISH,
                            Items.RABBIT_STEW))),
                    this.generateAmbientSound(AMSoundRegistry.RATTLESNAKE_LOOP.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.ROADRUNNER.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)),
                    AnimalInteractionBuilder.create("shearing").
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
                    this.generateAmbientSound(AMSoundRegistry.ROADRUNNER_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEA_BEAR.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                    this.generateAmbientSound(AMSoundRegistry.GRIZZLY_BEAR_DIE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEAGULL.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.COD)),
                    this.generateAmbientSound(AMSoundRegistry.SEAGULL_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SEAL.get(),
                List.of(this.generateFood(CustomIngredient.of(ItemTags.FISHES)),
                    this.generateAmbientSound(AMSoundRegistry.SEAL_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SHOEBILL.get(),
                List.of(this.generateAmbientSound(AMSoundRegistry.SHOEBILL_HURT.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SNOW_LEOPARD.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.MOOSE_RIBS.get(),
                        AMItemRegistry.COOKED_MOOSE_RIBS.get())),
                    this.generateAmbientSound(AMSoundRegistry.SNOW_LEOPARD_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SPECTRE.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.SOUL_HEART.get())),
                    this.generateAmbientSound(AMSoundRegistry.SPECTRE_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.STRADPOLE.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())),
                    this.generateBucketable(Items.LAVA_BUCKET, AMItemRegistry.TERRAPIN_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            // TODO: sunbird effect could be send to players every X.
            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SUNBIRD.get(),
                List.of(this.generateAmbientSound(AMSoundRegistry.SUNBIRD_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TARANTULA_HAWK.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.FERMENTED_SPIDER_EYE)),
                    this.generateAmbientSound(AMSoundRegistry.TARANTULA_HAWK_WING.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TASMANIAN_DEVIL.get(),
                List.of(this.generateFood(CustomIngredient.of(meat)),
                    this.generateAmbientSound(AMSoundRegistry.TASMANIAN_DEVIL_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TERRAPIN.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SEAGRASS)),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.TERRAPIN_BUCKET.get(), 2)),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TIGER.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.TIGER_BREEDABLES)),
                    this.generateAmbientSound(AMSoundRegistry.TIGER_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TOUCAN.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.EGG)),
                    this.generateAmbientSound(AMSoundRegistry.TOUCAN_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TUSKLIN.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.RED_MUSHROOM)),
                    this.generateAmbientSound(AMSoundRegistry.TUSKLIN_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.WARPED_TOAD.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())),
                    this.generateAmbientSound(AMSoundRegistry.WARPED_TOAD_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RAIN_FROG.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS)),
                    this.generateAmbientSound(AMSoundRegistry.RAIN_FROG_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.POTOO.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.INSECT_ITEMS))),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SUGAR_GLIDER.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.HONEYCOMB)),
                    this.generateAmbientSound(AMSoundRegistry.SUGAR_GLIDER_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.RHINOCEROS.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.DEAD_BUSH, Items.GRASS)),
                    this.generateAmbientSound(AMSoundRegistry.RHINOCEROS_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.MUDSKIPPER.get(),
                List.of(this.generateFood(CustomIngredient.merge(
                        CustomIngredient.of(AMTagRegistry.INSECT_ITEMS),
                        CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get()))),
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.MUDSKIPPER_BUCKET.get(), 2),
                    this.generateAmbientSound(AMSoundRegistry.MUDSKIPPER_WALK.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.SKUNK.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.SWEET_BERRIES)),
                    this.generateAmbientSound(AMSoundRegistry.SKUNK_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BANANA_SLUG.get(),
                List.of(this.generateFood(CustomIngredient.of(Items.BROWN_MUSHROOM)),
                    AnimalInteractionBuilder.create("slug_slime_drop").
                        finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID +
                            "animal_interactions/drop/slug_slime")).
                        cooldown(new CooldownEntry.Randomized(12000, 24000)).
                        build()),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.BLUE_JAY.get(),
                List.of(this.generateFood(CustomIngredient.of(AMTagRegistry.BLUE_JAY_FOODSTUFFS)),
                    this.generateAmbientSound(AMSoundRegistry.BLUE_JAY_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.CAIMAN.get(),
                List.of(this.generateFood(CustomIngredient.of(AMItemRegistry.RAW_CATFISH.get(), AMItemRegistry.COOKED_CATFISH.get())),
                    AnimalInteractionBuilder.create("eggs").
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
                    this.generateAmbientSound(AMSoundRegistry.CAIMAN_IDLE.get())),
                AlexsMobs.MODID));

            futureList.add(this.generateWithInteractions(cache,
                AMEntityRegistry.TRIOPS.get(),
                List.of(this.generateFood(CustomIngredient.merge(CustomIngredient.of(Tags.Items.CROPS_CARROT),
                        CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get()))),
                    AnimalInteractionBuilder.create("eggs").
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
                    this.generateBucketable(Items.WATER_BUCKET, AMItemRegistry.TRIOPS_BUCKET.get(), 3)),
                AlexsMobs.MODID));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });

        return future.whenComplete(((o, throwable) -> this.removeCustomOrder()));
    }


    private void injectCustomOrder()
    {
        Object2IntOpenHashMap<String> map =
            (Object2IntOpenHashMap<String>) DataProvider.FIXED_ORDER_FIELDS;

        map.put("id", 2);
        map.put("items", 3);
        map.put("conditions", 4);
        map.put("even_entity_count", 5);
        map.put("consumer", 6);
        map.put("loot", 7);
        map.put("cooldown", 8);
        map.put("run_functions", 9);
        map.put("finish_functions", 10);
        map.put("text_lines", 11);
        map.put("sound", 12);
        map.put("redstone_signal", 13);
        map.put("entity", 14);
        map.put("required_mods", 15);
        map.put("interactions", 16);
    }

    private void removeCustomOrder()
    {
        Object2IntOpenHashMap<String> map =
            (Object2IntOpenHashMap<String>) DataProvider.FIXED_ORDER_FIELDS;

        map.remove("id", 2);
        map.remove("items", 3);
        map.remove("conditions", 4);
        map.remove("even_entity_count", 5);
        map.remove("consumer", 6);
        map.remove("loot", 7);
        map.remove("cooldown", 8);
        map.remove("run_functions", 9);
        map.remove("finish_functions", 10);
        map.remove("text_lines", 11);
        map.remove("sound", 12);
        map.remove("redstone_signal", 13);
        map.remove("entity", 14);
        map.remove("required_mods", 15);
        map.remove("interactions", 16);
    }


    private final CompletableFuture<HolderLookup.Provider> registry;
}
