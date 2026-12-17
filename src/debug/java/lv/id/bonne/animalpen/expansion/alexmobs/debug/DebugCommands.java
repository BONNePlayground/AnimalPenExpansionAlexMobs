//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.debug;


import com.github.alexthe666.alexsmobs.AlexsMobs;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.slf4j.Logger;

import lv.id.bonne.animalpen.blocks.entities.AbstractAnimalPenBlockEntity;
import lv.id.bonne.animalpen.items.component.StoredMob;
import lv.id.bonne.animalpen.items.component.StoredMobData;
import lv.id.bonne.animalpen.registries.AnimalPenBlockRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenDataComponentRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import lv.id.bonne.animalpen.registries.AnimalPensItemRegistry;
import lv.id.bonne.animalpen.util.AnimalPenVariantHelper;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.fml.common.Mod;


/**
 * Development-only commands for checking every Alex's Mobs animal in Animal Pen containers.
 * It is its own mod in the {@code debug} source set, which dev runs load and the published jar never contains.
 * <p>
 * {@code /animal_pens_debug alexsmobs fill [all|pen|aquarium|aviary] [count]} places a container for every
 * Alex's Mobs entity in the matching Animal Pen tag, in rows in front of the player.
 * {@code /animal_pens_debug alexsmobs missing} lists Alex's Mobs mobs (not monsters) that are in none of the tags.
 */
@Mod(DebugCommands.MOD_ID)
public final class DebugCommands
{
    public DebugCommands()
    {
        NeoForge.EVENT_BUS.addListener(DebugCommands::onRegisterCommands);
    }


    public static final String MOD_ID = "animal_pen_expansion_alex_mobs_debug";


    private static void onRegisterCommands(RegisterCommandsEvent event)
    {
        register(event.getDispatcher());
    }


    /**
     * Registers {@code /animal_pens_debug alexsmobs}. Other addons can add their own subcommand under the same
     * {@code animal_pens_debug} root.
     */
    private static void register(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        dispatcher.register(Commands.literal("animal_pens_debug").
            requires(Commands.hasPermission(new PermissionCheck.Require(Permissions.COMMANDS_GAMEMASTER))).
            then(Commands.literal("alexsmobs").
                then(Commands.literal("fill").
                    executes(context -> fill(context, "all", DEFAULT_COUNT)).
                    then(Commands.argument("type", StringArgumentType.word()).
                        suggests((context, builder) ->
                            SharedSuggestionProvider.suggest(List.of("all", "pen", "aquarium", "aviary"), builder)).
                        executes(context -> fill(context,
                            StringArgumentType.getString(context, "type"),
                            DEFAULT_COUNT)).
                        then(Commands.argument("count", IntegerArgumentType.integer(MIN_COUNT, 10000)).
                            executes(context -> fill(context,
                                StringArgumentType.getString(context, "type"),
                                IntegerArgumentType.getInteger(context, "count")))))).
                then(Commands.literal("missing").
                    executes(DebugCommands::missing))));
    }


// ---------------------------------------------------------------------
// Section: Commands
// ---------------------------------------------------------------------


    private static int fill(CommandContext<CommandSourceStack> context, String type, int count)
        throws CommandSyntaxException
    {
        ServerPlayer player = context.getSource().getPlayerOrException();
        ServerLevel level = levelOf(player);

        List<ContainerKind> kinds = new ArrayList<>();

        for (ContainerKind kind : ContainerKind.values())
        {
            if (type.equals("all") || type.equals(kind.name))
            {
                kinds.add(kind);
            }
        }

        if (kinds.isEmpty())
        {
            context.getSource().sendFailure(text("Unknown type: " + type + ". Use all, pen, aquarium or aviary."));
            return 0;
        }

        // Rows go away from the player; containers in a row go to the player's right.
        Direction forward = player.getDirection();
        Direction right = forward.getClockWise();
        BlockPos origin = player.blockPosition().relative(forward, 3);

        int row = 0;
        int placed = 0;
        List<String> failed = new ArrayList<>();

        for (ContainerKind kind : kinds)
        {
            List<EntityType<?>> types = alexsMobsInTag(kind.tag);
            BlockState state = kind.block.get().defaultBlockState();

            if (state.hasProperty(HorizontalDirectionalBlock.FACING))
            {
                state = state.setValue(HorizontalDirectionalBlock.FACING, forward.getOpposite());
            }

            for (int i = 0; i < types.size(); i++)
            {
                if (i > 0 && i % ROW_LENGTH == 0)
                {
                    row++;
                }

                BlockPos pos = origin.relative(forward, row * SPACING).relative(right, (i % ROW_LENGTH) * SPACING);

                if (place(level, pos, state, kind.item.get(), types.get(i), count))
                {
                    placed++;
                }
                else
                {
                    failed.add(ENTITY_TYPES.getKey(types.get(i)).getPath());
                }
            }

            // Empty row between container kinds.
            row += 2;
        }

        success(context.getSource(), "Placed " + placed + " containers.");

        if (!failed.isEmpty())
        {
            context.getSource().sendFailure(text("Could not store: " + String.join(", ", failed)));
        }

        return placed;
    }


    private static int missing(CommandContext<CommandSourceStack> context)
    {
        ServerLevel level = context.getSource().getLevel();
        List<String> missing = new ArrayList<>();

        for (EntityType<?> entityType : ENTITY_TYPES)
        {
            if (!AlexsMobs.MODID.equals(ENTITY_TYPES.getKey(entityType).getNamespace()))
            {
                continue;
            }

            boolean tagged = false;

            for (ContainerKind kind : ContainerKind.values())
            {
                tagged |= entityType.builtInRegistryHolder().is(kind.tag);
            }

            if (tagged)
            {
                continue;
            }

            Entity entity = entityType.create(level, EntitySpawnReason.COMMAND);

            // Monsters are not meant to be stored; animals that only implement Enemy still count.
            if (entity instanceof Mob && !(entity instanceof Monster))
            {
                missing.add(ENTITY_TYPES.getKey(entityType).getPath());
            }

            if (entity != null)
            {
                entity.discard();
            }
        }

        if (missing.isEmpty())
        {
            success(context.getSource(), "Every Alex's Mobs mob is in a tag.");
        }
        else
        {
            success(context.getSource(), "Not in any tag (" + missing.size() + "): " + String.join(", ", missing));
        }

        return missing.size();
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    private static boolean place(ServerLevel level,
        BlockPos pos,
        BlockState state,
        Item storageItem,
        EntityType<?> entityType,
        int count)
    {
        Entity entity = entityType.create(level, EntitySpawnReason.COMMAND);

        if (!(entity instanceof Mob mob))
        {
            if (entity != null)
            {
                entity.discard();
            }

            return false;
        }

        CompoundTag animal;

        try
        {
            mob.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
            // Randomizes variants, like a natural spawn would.
            mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), EntitySpawnReason.COMMAND, null);

            // Saved the way storage items save a captured mob, without UUID and position.
            animal = AnimalPenVariantHelper.saveMob(mob);
        }
        catch (RuntimeException exception)
        {
            LOGGER.warn("Could not create {} for the pen check", entityType, exception);
            return false;
        }
        finally
        {
            mob.discard();
        }

        level.setBlock(pos, state, Block.UPDATE_ALL);
        level.setBlock(pos.above(), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);

        if (!(level.getBlockEntity(pos) instanceof AbstractAnimalPenBlockEntity pen))
        {
            return false;
        }

        pen.getInventory().setItem(0, storageStack(storageItem, entityType, animal, count));
        pen.triggerUpdate();
        return true;
    }


    /**
     * The same item data that an Animal Pen storage item writes when it captures a mob.
     */
    private static ItemStack storageStack(Item storageItem, EntityType<?> entityType, CompoundTag animal, int count)
    {
        ItemStack stack = new ItemStack(storageItem);
        stack.set(AnimalPenDataComponentRegistry.MOB_COMPONENT.get(), StoredMob.of(entityType, animal));
        stack.set(AnimalPenDataComponentRegistry.MOB_DATA_COMPONENT.get(), StoredMobData.of(count, Map.of(), Map.of()));
        return stack;
    }


    private static List<EntityType<?>> alexsMobsInTag(TagKey<EntityType<?>> tag)
    {
        List<EntityType<?>> types = new ArrayList<>();

        for (Holder<EntityType<?>> holder : ENTITY_TYPES.getTagOrEmpty(tag))
        {
            if (AlexsMobs.MODID.equals(ENTITY_TYPES.getKey(holder.value()).getNamespace()))
            {
                types.add(holder.value());
            }
        }

        types.sort((a, b) -> ENTITY_TYPES.getKey(a).compareTo(ENTITY_TYPES.getKey(b)));
        return types;
    }


    private static ServerLevel levelOf(ServerPlayer player)
    {
        return player.level();
    }


    private static Component text(String message)
    {
        return Component.literal(message);
    }


    private static void success(CommandSourceStack source, String message)
    {
        source.sendSuccess(() -> text(message), false);
    }


// ---------------------------------------------------------------------
// Section: Variables
// ---------------------------------------------------------------------


    private enum ContainerKind
    {
        PEN("pen",
            AnimalPenTags.ANIMAL_CAGE_PICKABLE,
            () -> AnimalPenBlockRegistry.ANIMAL_PENS.get(WoodType.OAK).get(),
            () -> AnimalPensItemRegistry.ANIMAL_CAGE.get()),
        AQUARIUM("aquarium",
            AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE,
            () -> AnimalPenBlockRegistry.AQUARIUM.get(),
            () -> AnimalPensItemRegistry.ANIMAL_CONTAINER.get()),
        AVIARY("aviary",
            AnimalPenTags.BIRD_CATCHER_PICKABLE,
            () -> AnimalPenBlockRegistry.AVIARY.get(),
            () -> AnimalPensItemRegistry.BIRD_CATCHER.get());


        ContainerKind(String name, TagKey<EntityType<?>> tag, Supplier<Block> block, Supplier<Item> item)
        {
            this.name = name;
            this.tag = tag;
            this.block = block;
            this.item = item;
        }


        private final String name;

        private final TagKey<EntityType<?>> tag;

        private final Supplier<Block> block;

        private final Supplier<Item> item;
    }


    private static final Registry<EntityType<?>> ENTITY_TYPES = BuiltInRegistries.ENTITY_TYPE;

    private static final Logger LOGGER = LogUtils.getLogger();

    /**
     * Fewest animals per container, so breeding and other multi-animal interactions can be checked.
     */
    private static final int MIN_COUNT = 4;

    private static final int DEFAULT_COUNT = 10;

    private static final int ROW_LENGTH = 8;

    private static final int SPACING = 2;
}
