//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexmobs.mixin;


import com.github.alexthe666.alexsmobs.entity.EntityAlligatorSnappingTurtle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import lv.id.bonne.animalpen.processing.function.api.ShearStateAccessor;


@Mixin(value = EntityAlligatorSnappingTurtle.class, remap = false)
public abstract class AlligatorSnappingTurtleMixin implements ShearStateAccessor
{
    @Shadow
    public abstract void setMoss(int moss);


    @Override
    public void setShearedState(boolean sheared)
    {
        this.setMoss(sheared ? 0 : 10);
    }
}
