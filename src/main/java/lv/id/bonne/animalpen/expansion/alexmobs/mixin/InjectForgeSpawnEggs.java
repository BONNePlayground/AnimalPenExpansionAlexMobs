//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.mixin;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import lv.id.bonne.animalpen.integration.jei.JEIPlugin;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.common.ForgeSpawnEggItem;


@Mixin(value = JEIPlugin.class, remap = false)
public class InjectForgeSpawnEggs
{
    @Redirect(method = "lambda$registerRecipes$0",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/SpawnEggItem;byId(Lnet/minecraft/world/entity/EntityType;)Lnet/minecraft/world/item/SpawnEggItem;"))
    private static SpawnEggItem getByForgeId(EntityType<?> entityType)
    {
        return ForgeSpawnEggItem.fromEntityType(entityType);
    }
}
