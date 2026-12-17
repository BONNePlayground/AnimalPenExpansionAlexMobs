//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.provider;


import com.github.alexthe666.alexsmobs.AlexsMobs;
import com.github.alexthe666.alexsmobs.block.AMBlockRegistry;
import com.github.alexthe666.alexsmobs.entity.AMEntityRegistry;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import com.github.alexthe666.alexsmobs.misc.AMTagRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;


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

            this.generateAlexsMobs((entityType, interactionName, interactions) ->
                futureList.add(this.generateInteractionsPerInteractionName(cache,
                    entityType,
                    interactionName,
                    interactions,
                    AlexsMobs.MODID)));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }


    /**
     * Generates interactions for all Alex's Mobs animals. Each interaction is written into its own
     * `<entity>/<interaction>.json` file.
     */
    private void generateAlexsMobs(InteractionWriter writer)
    {
        // Meat items for eaters. Food no longer says whether it is meat (1.20.5), so this is the list the
        // isMeat() filter gave before: vanilla and Alex's Mobs meat without rotten flesh.
        Item[] meat = new Item[] {
            Items.BEEF, Items.COOKED_BEEF,
            Items.CHICKEN, Items.COOKED_CHICKEN,
            Items.MUTTON, Items.COOKED_MUTTON,
            Items.PORKCHOP, Items.COOKED_PORKCHOP,
            Items.RABBIT, Items.COOKED_RABBIT,
            AMItemRegistry.BLOBFISH.get(),
            AMItemRegistry.BOILED_EMU_EGG.get(),
            AMItemRegistry.RAW_CATFISH.get(), AMItemRegistry.COOKED_CATFISH.get(),
            AMItemRegistry.FLYING_FISH.get(),
            AMItemRegistry.KANGAROO_MEAT.get(), AMItemRegistry.COOKED_KANGAROO_MEAT.get(),
            AMItemRegistry.KANGAROO_BURGER.get(),
            AMItemRegistry.LOBSTER_TAIL.get(), AMItemRegistry.COOKED_LOBSTER_TAIL.get(),
            AMItemRegistry.MOOSE_RIBS.get(), AMItemRegistry.COOKED_MOOSE_RIBS.get(),
            AMItemRegistry.SOPA_DE_MACACO.get()
        };

        EntityType<?> entity;

        entity = AMEntityRegistry.ALLIGATOR_SNAPPING_TURTLE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.COD));
        writer.write(entity, "shearing", List.of(AnimalInteractionBuilder.create("shearing").
            ingredient(SHEARS).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/snapping_trutle"), 320, true)).
            consume(new ConsumerEntry.Damage(1)).
            cooldown(new CooldownEntry.Static(1200)).
            sound(SoundEvents.SHEEP_SHEAR.location()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                CustomIngredient.of(AMItemRegistry.SPIKED_SCUTE.get(), Items.SEAGRASS))).
            build()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.ALLIGATOR_SNAPPING_TURTLE_IDLE.get());

        entity = AMEntityRegistry.ANACONDA.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.CHICKEN, Items.COOKED_CHICKEN));
        writer.write(entity, "shed", List.of(AnimalInteractionBuilder.create("shed").
            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID + ":animal_interactions/drop/snake_skin")).
            cooldown(new CooldownEntry.Randomized(1000, 3000)).
            ordering(ORDER_EXTRA).
            build()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.ANACONDA_SLITHER.get());

        entity = AMEntityRegistry.ANTEATER.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.LEAFCUTTER_ANT_PUPA.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.BALD_EAGLE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.ROTTEN_FLESH));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.BALD_EAGLE_IDLE.get());

        entity = AMEntityRegistry.BISON.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.WHEAT));
        writer.write(entity, "shearing", List.of(AnimalInteractionBuilder.create("shearing").
            ingredient(SHEARS).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/bison_fur"), 320, true)).
            consume(new ConsumerEntry.Damage(1)).
            cooldown(new CooldownEntry.Static(1200)).
            sound(SoundEvents.SHEEP_SHEAR.location()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                CustomIngredient.of(AMItemRegistry.BISON_FUR.get()))).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.BEEF, Items.COOKED_BEEF, AMItemRegistry.BISON_FUR.get()));
        this.ambient(writer, entity, AMSoundRegistry.BISON_IDLE.get());

        entity = AMEntityRegistry.BLOBFISH.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.BLOBFISH_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.BLOBFISH.get(), Items.BONE_MEAL));

        entity = AMEntityRegistry.CACHALOT_WHALE.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.CACHALOT_WHALE_IDLE.get());

        entity = AMEntityRegistry.CAPUCHIN_MONKEY.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.INSECT_ITEMS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.CAPUCHIN_MONKEY_IDLE.get());

        entity = AMEntityRegistry.CATFISH.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SEA_PICKLE));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.SMALL_CATFISH_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.RAW_CATFISH.get(), AMItemRegistry.COOKED_CATFISH.get()));

        entity = AMEntityRegistry.COCKROACH.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SUGAR));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/cockroach_egg"),
                320,
                true)).
            // Alex's Mobs drops an ootheca every 24000-48000 ticks, like mungal spores.
            cooldown(new CooldownEntry.Linear(24000, -20, 200)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.COCKROACH_OOTHECA.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMItemRegistry.COCKROACH_OOTHECA.get()))).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.COCKROACH_WING_FRAGMENT.get()));

        entity = AMEntityRegistry.COMB_JELLY.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.COMB_JELLY_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.RAINBOW_JELLY.get()));

        entity = AMEntityRegistry.COSMAW.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.COSMIC_COD.get()));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.CHORUS_FRUIT));
        this.ambient(writer, entity, AMSoundRegistry.COSMAW_IDLE.get());

        entity = AMEntityRegistry.COSMIC_COD.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SEAGRASS, Items.KELP));
        this.bucket(writer, entity, Items.BUCKET, AMItemRegistry.COSMIC_COD_BUCKET.get(), 2);
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.COSMIC_COD.get(), Items.BONE_MEAL));

        entity = AMEntityRegistry.CROCODILE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.ROTTEN_FLESH));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/crocodile_egg"),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            sound(SoundEvents.TURTLE_LAY_EGG.location()).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMBlockRegistry.CROCODILE_EGG.get().asItem()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMBlockRegistry.CROCODILE_EGG.get().asItem()))).
            build()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.CROCODILE_SCUTE.get(), AMBlockRegistry.CROCODILE_EGG.get().asItem()));
        this.ambient(writer, entity, AMSoundRegistry.CROCODILE_IDLE.get());

        entity = AMEntityRegistry.CROW.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.PUMPKIN_SEEDS));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.CROW_IDLE.get());

        entity = AMEntityRegistry.DEVILS_HOLE_PUPFISH.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.MOSS_BLOCK,
            Items.MOSS_CARPET,
            Items.MOSSY_COBBLESTONE,
            Items.MOSSY_STONE_BRICKS));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.DEVILS_HOLE_PUPFISH_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.ELEPHANT.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.ACACIA_BLOSSOM.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.ELEPHANT_IDLE.get());

        entity = AMEntityRegistry.EMU.get();
        this.feeding(writer, entity, CustomIngredient.merge(
            CustomIngredient.of(Items.APPLE, Items.SHORT_GRASS),
            CustomIngredient.of(ItemTags.LEAVES)));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/emu_egg"),
                40,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            sound(SoundEvents.CHICKEN_EGG.location()).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.EMU_EGG.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMItemRegistry.EMU_EGG.get()))).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.EMU_FEATHER.get(), Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.EMU_IDLE.get());

        entity = AMEntityRegistry.ENDERGRADE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.CHORUS_FRUIT));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.ENDERGRADE_IDLE.get());

        entity = AMEntityRegistry.ENDERIOPHAGE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.WHEAT));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(AMBlockRegistry.CAPSID.get().asItem()));

        entity = AMEntityRegistry.FLUTTER.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.BONE_MEAL));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.SPORE_BLOSSOM));
        this.ambient(writer, entity, AMSoundRegistry.FLUTTER_IDLE.get());

        entity = AMEntityRegistry.FLY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.ROTTEN_FLESH));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.MAGGOT.get()));
        this.ambient(writer, entity, AMSoundRegistry.FLY_IDLE.get());

        entity = AMEntityRegistry.FLYING_FISH.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.KELP, Items.SEAGRASS));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.FLYING_FISH_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.FLYING_FISH.get(), Items.BONE_MEAL));

        entity = AMEntityRegistry.FRILLED_SHARK.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.FRILLED_SHARK_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.FROSTSTALKER.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.PORKCHOP, Items.COOKED_PORKCHOP));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.FROSTSTALKER_HORN.get()));
        this.ambient(writer, entity, AMSoundRegistry.FROSTSTALKER_IDLE.get());

        entity = AMEntityRegistry.GAZELLE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.WHEAT, AMItemRegistry.ACACIA_BLOSSOM.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.MUTTON, Items.COOKED_MUTTON, AMItemRegistry.GAZELLE_HORN.get()));

        entity = AMEntityRegistry.GELADA_MONKEY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.DEAD_BUSH));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.GELADA_MONKEY_IDLE.get());

        entity = AMEntityRegistry.GIANT_SQUID.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(Items.INK_SAC));

        entity = AMEntityRegistry.GORILLA.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.BANANAS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.GORILLA_IDLE.get());

        entity = AMEntityRegistry.GRIZZLY_BEAR.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SALMON));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.BEAR_FUR.get(), AMItemRegistry.BEAR_DUST.get()));
        this.ambient(writer, entity, AMSoundRegistry.GRIZZLY_BEAR_IDLE.get());

        entity = AMEntityRegistry.HAMMERHEAD_SHARK.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.HUMMINGBIRD.get();
        // The flowers item tag was removed in 1.21.4; bee food holds the same flowers.
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.BEE_FOOD));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.HUMMINGBIRD_IDLE.get());

        entity = AMEntityRegistry.JERBOA.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.INSECT_ITEMS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.JERBOA_IDLE.get());

        entity = AMEntityRegistry.KANGAROO.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.DEAD_BUSH, Items.SHORT_GRASS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.KANGAROO_HIDE.get(),
                AMItemRegistry.KANGAROO_MEAT.get(),
                AMItemRegistry.COOKED_KANGAROO_MEAT.get()));
        this.ambient(writer, entity, AMSoundRegistry.KANGAROO_IDLE.get());

        entity = AMEntityRegistry.KOMODO_DRAGON.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.ROTTEN_FLESH));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.KOMODO_DRAGON_IDLE.get());

        entity = AMEntityRegistry.LAVIATHAN.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.MAGMA_BLOCK, Items.BLACKSTONE));
        this.ambient(writer, entity, AMSoundRegistry.LAVIATHAN_IDLE.get());

        entity = AMEntityRegistry.LEAFCUTTER_ANT.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.GONGYLIDIA.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.LOBSTER.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.LOBSTER_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(), AMItemRegistry.COOKED_LOBSTER_TAIL.get()));

        entity = AMEntityRegistry.MANED_WOLF.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.APPLE, Items.RABBIT, Items.COOKED_RABBIT, Items.CHICKEN, Items.COOKED_CHICKEN));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.MANED_WOLF_IDLE.get());

        entity = AMEntityRegistry.MANTIS_SHRIMP.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(), AMItemRegistry.COOKED_LOBSTER_TAIL.get()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.MIMIC_OCTOPUS.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.TROPICAL_FISH));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.MIMIC_OCTOPUS_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(Items.INK_SAC));
        this.ambient(writer, entity, AMSoundRegistry.MIMIC_OCTOPUS_IDLE.get());

        entity = AMEntityRegistry.MOOSE.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.DANDELION));
        writer.write(entity, "antler_drop", List.of(AnimalInteractionBuilder.create("antler_drop").
            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID + ":animal_interactions/drop/moose_antler")).
            cooldown(new CooldownEntry.Randomized(168000, 240000)).
            ordering(ORDER_EXTRA).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.MOOSE_RIBS.get(), AMItemRegistry.COOKED_MOOSE_RIBS.get()));
        this.ambient(writer, entity, AMSoundRegistry.MOOSE_IDLE.get());

        entity = AMEntityRegistry.MUNGUS.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get()));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/mungal_spores"),
                40,
                true)).
            cooldown(new CooldownEntry.Linear(24000, -20, 200)).
            redstoneBit(2).
            sound(SoundEvents.CHICKEN_EGG.location()).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMItemRegistry.MUNGAL_SPORES.get()))).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.MUNGUS_IDLE.get());

        entity = AMEntityRegistry.ORCA.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SALMON));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.ORCA_IDLE.get());

        entity = AMEntityRegistry.PLATYPUS.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get(), AMItemRegistry.COOKED_LOBSTER_TAIL.get()));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.PLATYPUS_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.PLATYPUS_IDLE.get());

        entity = AMEntityRegistry.RACCOON.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.RACCOON_FOODSTUFFS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.RACCOON_TAIL.get()));
        this.ambient(writer, entity, AMSoundRegistry.RACCOON_IDLE.get());

        entity = AMEntityRegistry.RATTLESNAKE.get();
        this.feeding(writer, entity, CustomIngredient.merge(CustomIngredient.of(meat),
            CustomIngredient.of(Items.COD,
                Items.COOKED_COD,
                Items.SALMON,
                Items.COOKED_SALMON,
                Items.TROPICAL_FISH,
                Items.PUFFERFISH,
                Items.RABBIT_STEW)));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.RATTLESNAKE_RATTLE.get()));
        this.ambient(writer, entity, AMSoundRegistry.RATTLESNAKE_LOOP.get());

        entity = AMEntityRegistry.ROADRUNNER.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.INSECT_ITEMS));
        writer.write(entity, "shearing", List.of(AnimalInteractionBuilder.create("shearing").
            ingredient(SHEARS).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/shear/roadrunner_feather"),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(24000, -20, 200)).
            redstoneBit(2).
            sound(SoundEvents.SHEEP_SHEAR.location()).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMItemRegistry.ROADRUNNER_FEATHER.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                CustomIngredient.of(AMItemRegistry.ROADRUNNER_FEATHER.get()))).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.ROADRUNNER_FEATHER.get(), Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.ROADRUNNER_IDLE.get());

        entity = AMEntityRegistry.SEA_BEAR.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.GRIZZLY_BEAR_DIE.get());

        entity = AMEntityRegistry.SEAGULL.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.COD));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.SEAGULL_IDLE.get());

        entity = AMEntityRegistry.SEAL.get();
        this.feeding(writer, entity, CustomIngredient.of(ItemTags.FISHES));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SEAL_IDLE.get());

        entity = AMEntityRegistry.SHOEBILL.get();
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.SHOEBILL_HURT.get());

        entity = AMEntityRegistry.SNOW_LEOPARD.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.MOOSE_RIBS.get(), AMItemRegistry.COOKED_MOOSE_RIBS.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SNOW_LEOPARD_IDLE.get());

        entity = AMEntityRegistry.SPECTRE.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.SOUL_HEART.get()));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SPECTRE_IDLE.get());

        entity = AMEntityRegistry.STRADPOLE.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get()));
        this.bucket(writer, entity, Items.LAVA_BUCKET, AMItemRegistry.STRADPOLE_BUCKET.get(), 2);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);

        // TODO: sunbird effect could be send to players every X.
        entity = AMEntityRegistry.SUNBIRD.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SUNBIRD_IDLE.get());

        entity = AMEntityRegistry.TARANTULA_HAWK.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.FERMENTED_SPIDER_EYE));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(AMItemRegistry.TARANTULA_HAWK_WING_FRAGMENT.get()));
        this.ambient(writer, entity, AMSoundRegistry.TARANTULA_HAWK_WING.get());

        entity = AMEntityRegistry.TASMANIAN_DEVIL.get();
        this.feeding(writer, entity, CustomIngredient.of(meat));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.TASMANIAN_DEVIL_IDLE.get());

        entity = AMEntityRegistry.TERRAPIN.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SEAGRASS));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.TERRAPIN_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);

        entity = AMEntityRegistry.TIGER.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.TIGER_BREEDABLES));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.TIGER_IDLE.get());

        entity = AMEntityRegistry.TOUCAN.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.EGG));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.TOUCAN_IDLE.get());

        entity = AMEntityRegistry.TUSKLIN.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.RED_MUSHROOM));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.PORKCHOP, Items.COOKED_PORKCHOP, Items.SNOWBALL));
        this.ambient(writer, entity, AMSoundRegistry.TUSKLIN_IDLE.get());

        entity = AMEntityRegistry.WARPED_TOAD.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.SHROOMLIGHT, Items.NETHER_WART));
        this.ambient(writer, entity, AMSoundRegistry.WARPED_TOAD_IDLE.get());

        entity = AMEntityRegistry.RAIN_FROG.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.INSECT_ITEMS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.RAIN_FROG_IDLE.get());

        entity = AMEntityRegistry.POTOO.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.INSECT_ITEMS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));

        entity = AMEntityRegistry.SUGAR_GLIDER.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.HONEYCOMB));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SUGAR_GLIDER_IDLE.get());

        entity = AMEntityRegistry.RHINOCEROS.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.DEAD_BUSH, Items.SHORT_GRASS));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.RHINOCEROS_IDLE.get());

        entity = AMEntityRegistry.MUDSKIPPER.get();
        this.feeding(writer, entity, CustomIngredient.merge(
            CustomIngredient.of(AMTagRegistry.INSECT_ITEMS),
            CustomIngredient.of(AMItemRegistry.LOBSTER_TAIL.get())));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.MUDSKIPPER_BUCKET.get(), 2);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(Items.TROPICAL_FISH));
        this.ambient(writer, entity, AMSoundRegistry.MUDSKIPPER_WALK.get());

        entity = AMEntityRegistry.SKUNK.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.SWEET_BERRIES));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.SKUNK_IDLE.get());

        entity = AMEntityRegistry.BANANA_SLUG.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.BROWN_MUSHROOM));
        writer.write(entity, "slug_slime_drop", List.of(AnimalInteractionBuilder.create("slug_slime_drop").
            finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(), "loot_table", AlexsMobs.MODID + ":animal_interactions/drop/slug_slime")).
            // Alex's Mobs drops slime every 24000-36000 ticks.
            cooldown(new CooldownEntry.Randomized(24000, 36000)).
            ordering(ORDER_EXTRA).
            build()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(AMItemRegistry.BANANA_SLUG_SLIME.get()));

        entity = AMEntityRegistry.BLUE_JAY.get();
        this.feeding(writer, entity, CustomIngredient.of(AMTagRegistry.BLUE_JAY_FOODSTUFFS));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
        this.ambient(writer, entity, AMSoundRegistry.BLUE_JAY_IDLE.get());

        entity = AMEntityRegistry.CAIMAN.get();
        this.feeding(writer, entity, CustomIngredient.of(AMItemRegistry.RAW_CATFISH.get(), AMItemRegistry.COOKED_CATFISH.get()));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/caiman_egg"),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMBlockRegistry.CAIMAN_EGG.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMBlockRegistry.CAIMAN_EGG.get()))).
            build()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, AMSoundRegistry.CAIMAN_IDLE.get());

        entity = AMEntityRegistry.TRIOPS.get();
        this.feeding(writer, entity, CustomIngredient.merge(
            CustomIngredient.of(Items.CARROT),
            CustomIngredient.of(AMItemRegistry.MOSQUITO_LARVA.get())));
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(AlexsMobs.MODID, "animal_interactions/bucket/triops_egg"),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(AMBlockRegistry.TRIOPS_EGGS.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                CustomIngredient.of(AMBlockRegistry.TRIOPS_EGGS.get()))).
            build()));
        this.bucket(writer, entity, Items.WATER_BUCKET, AMItemRegistry.TRIOPS_BUCKET.get(), 3);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.EMPTY);
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    private void feeding(InteractionWriter writer, EntityType<?> entity, CustomIngredient food)
    {
        writer.write(entity, "feeding", this.generateFood(food));
    }


    private void bucket(InteractionWriter writer, EntityType<?> entity, Item bucket, Item result, int redstoneSignal)
    {
        writer.write(entity, "bucket", List.of(this.generateBucketable(bucket, result, redstoneSignal)));
    }


    private void attack(InteractionWriter writer, EntityType<?> entity, CustomIngredient tools, CustomIngredient drops)
    {
        writer.write(entity, "attack", List.of(this.generateAttackTextDisplays(tools, drops)));
    }


    private void ambient(InteractionWriter writer, EntityType<?> entity, SoundEvent sound)
    {
        writer.write(entity, "ambient", List.of(this.generateAmbientSound(sound)));
    }


    /**
     * Writes interactions into `<entity>/<interactionName>.json`.
     */
    @FunctionalInterface
    private interface InteractionWriter
    {
        void write(EntityType<?> entity, String interactionName, List<AnimalInteraction> interactions);
    }


// ---------------------------------------------------------------------
// Section: Variables
// ---------------------------------------------------------------------


    private static final CustomIngredient SHEARS = CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
        CustomIngredient.of(AnimalPenTags.COMMON_SHEARS));
}
