package com.github.minecraftschurlimods.bibliocraft.recipe;

import com.github.minecraftschurlimods.bibliocraft.init.BCRecipeSerializers;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class NBTShapedRecipe extends ShapedRecipe
{

    private final ItemStack result;

    public NBTShapedRecipe(ResourceLocation id, String group, CraftingBookCategory category, int width, int height, NonNullList<Ingredient> ingredients,
            ItemStack result)
    {
        super(id, group, category, width, height, ingredients, result);
        this.result = result.copy();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess)
    {
        return result.copy();
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess)
    {
        return result.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer()
    {
        return BCRecipeSerializers.NBT_SHAPED.get();
    }
}
