//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.mixin;


import com.github.alexthe666.alexsmobs.entity.EntityBison;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import lv.id.bonne.animalpen.processing.function.api.ShearStateAccessor;


@Mixin(value = EntityBison.class, remap = false)
public abstract class BisonMixin implements ShearStateAccessor
{
    @Shadow
    public abstract void setSheared(boolean b);


    @Override
    public void setShearedState(boolean sheared)
    {
        this.setSheared(sheared);
    }
}
