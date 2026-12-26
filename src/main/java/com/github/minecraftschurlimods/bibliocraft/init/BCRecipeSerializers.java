package com.github.minecraftschurlimods.bibliocraft.init;

import com.github.minecraftschurlimods.bibliocraft.recipe.NBTShapedRecipeSerializer;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BCRecipeSerializers
{

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, "bibliocraft");

    public static final RegistryObject<RecipeSerializer<?>> NBT_SHAPED = RECIPE_SERIALIZERS.register("nbt_shaped", NBTShapedRecipeSerializer::new);
}
