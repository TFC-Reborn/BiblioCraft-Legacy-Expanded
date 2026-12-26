package com.github.minecraftschurlimods.bibliocraft.recipe;

import com.github.minecraftschurlimods.bibliocraft.init.BCRecipeSerializers;
import com.google.gson.JsonObject;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.data.recipes.CraftingRecipeBuilder;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class NBTShapedRecipeBuilder extends CraftingRecipeBuilder implements RecipeBuilder
{

    private final ShapedRecipeBuilder builder;
    private final ItemStack result;

    private NBTShapedRecipeBuilder(RecipeCategory category, ItemStack result)
    {
        if (result.isEmpty())
        {
            throw new IllegalArgumentException("Recipe result cannot be empty");
        }

        this.result = result.copy();

        this.builder = ShapedRecipeBuilder.shaped(category, result.getItem(), result.getCount());
    }

    public static NBTShapedRecipeBuilder shaped(RecipeCategory category, ItemStack result)
    {
        return new NBTShapedRecipeBuilder(category, result);
    }

    public NBTShapedRecipeBuilder pattern(String pattern)
    {
        builder.pattern(pattern);
        return this;
    }

    public NBTShapedRecipeBuilder define(Character symbol, ItemLike ingredient)
    {
        builder.define(symbol, ingredient);
        return this;
    }

    public NBTShapedRecipeBuilder define(Character symbol, TagKey<Item> ingredient)
    {
        builder.define(symbol, ingredient);
        return this;
    }

    @Override
    public NBTShapedRecipeBuilder group(@Nullable String group)
    {
        builder.group(group);
        return this;
    }

    @Override
    public NBTShapedRecipeBuilder unlockedBy(String name, CriterionTriggerInstance criterion)
    {
        builder.unlockedBy(name, criterion);
        return this;
    }

    @Override
    public Item getResult()
    {
        return result.getItem();
    }

    @Override
    public void save(Consumer<FinishedRecipe> output, ResourceLocation id)
    {
        builder.save(recipe -> output.accept(new NBTFinishedRecipe(recipe, result)), id);
    }

    private record NBTFinishedRecipe(FinishedRecipe original, ItemStack result) implements FinishedRecipe {

        @Override
        public void serializeRecipeData(JsonObject json)
        {
            original.serializeRecipeData(json);

            JsonObject resultJson = json.getAsJsonObject("result");

            if (result.hasTag())
            {
                resultJson.addProperty("nbt", result.getTag().toString());
            }
        }

        @Override
        public RecipeSerializer<?> getType()
        {
            return BCRecipeSerializers.NBT_SHAPED.get();
        }

        @Override
        public ResourceLocation getId()
        {
            return original.getId();
        }

        @Override
        @Nullable
        public JsonObject serializeAdvancement()
        {
            return original.serializeAdvancement();
        }

        @Override
        @Nullable
        public ResourceLocation getAdvancementId()
        {
            return original.getAdvancementId();
        }
    }
}
