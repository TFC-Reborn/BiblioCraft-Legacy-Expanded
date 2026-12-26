package com.github.minecraftschurlimods.bibliocraft.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.jetbrains.annotations.Nullable;

public class NBTShapedRecipeSerializer implements RecipeSerializer<NBTShapedRecipe>
{

    private static final ShapedRecipe.Serializer VANILLA_SERIALIZER = new ShapedRecipe.Serializer();

    @Override
    public NBTShapedRecipe fromJson(ResourceLocation recipeId, JsonObject json)
    {
        ShapedRecipe recipe = VANILLA_SERIALIZER.fromJson(recipeId, json);

        JsonObject resultJson = GsonHelper.getAsJsonObject(json, "result");

        ItemStack result = recipe.getResultItem(null).copy();

        if (resultJson.has("nbt"))
        {
            try
            {
                CompoundTag tag = TagParser.parseTag(GsonHelper.getAsString(resultJson, "nbt"));

                result.setTag(tag);
            } catch (Exception e)
            {
                throw new JsonParseException("Invalid NBT in recipe " + recipeId, e);
            }
        }

        return new NBTShapedRecipe(recipeId, recipe.getGroup(), recipe.category(), recipe.getWidth(), recipe.getHeight(), recipe.getIngredients(), result);
    }

    @Override
    public @Nullable NBTShapedRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer)
    {
        ShapedRecipe recipe = VANILLA_SERIALIZER.fromNetwork(recipeId, buffer);

        ItemStack result = buffer.readItem();

        return new NBTShapedRecipe(recipeId, recipe.getGroup(), recipe.category(), recipe.getWidth(), recipe.getHeight(), recipe.getIngredients(), result);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, NBTShapedRecipe recipe)
    {
        VANILLA_SERIALIZER.toNetwork(buffer, recipe);

        buffer.writeItem(recipe.getResultItem(null));
    }
}
