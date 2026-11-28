package org.starfruit.ratatouillefrieddelights.data.recipe;

import com.google.common.base.Supplier;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.Create;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.foundation.data.recipe.CreateStandardRecipeGen;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import net.createmod.catnip.platform.CatnipServices;
import net.createmod.catnip.platform.services.RegisteredObjectsHelper;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;
import net.minecraftforge.common.crafting.conditions.NotCondition;
import org.forsteri.ratatouille.entry.CRItems;
import org.jetbrains.annotations.NotNull;
import org.starfruit.ratatouillefrieddelights.RatatouilleFriedDelights;
import org.starfruit.ratatouillefrieddelights.data.recipe.RFDRecipeProvider;
import org.starfruit.ratatouillefrieddelights.entry.*;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;



@SuppressWarnings("unused")
public final class RFDStandardRecipeGen extends BaseRecipeProvider {
    final List<GeneratedRecipe> all = new ArrayList<>();

    GeneratedRecipe
            TOP_BURGER_BUN = create(RFDItems.TOP_BURGER_BUN)
            .unlockedBy(RFDItems.BURGER_BUN::asItem) // mandatory
            .viaShapeless(b -> b
                    .requires(RFDItems.BOTTOM_BURGER_BUN.get())
            ),
            BOTTOM_BURGER_BUN = create(RFDItems.BOTTOM_BURGER_BUN)
                    .unlockedBy(RFDItems.BURGER_BUN::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.TOP_BURGER_BUN.get())
            ),
            BREADED_ORIGINAL_DRUMSTICK = create(RFDItems.BREADED_ORIGINAL_DRUMSTICK)
                    .unlockedBy(RFDItems.BATTERED_ORIGINAL_DRUMSTICK::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.BATTERED_ORIGINAL_DRUMSTICK.get())
                            .requires(RFDItems.BREADCRUMB.get())
                    ),
            BREADED_ORIGINAL_KEEL = create(RFDItems.BREADED_ORIGINAL_KEEL)
                    .unlockedBy(RFDItems.BATTERED_ORIGINAL_KEEL::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.BATTERED_ORIGINAL_KEEL.get())
                            .requires(RFDItems.BREADCRUMB.get())
            ),
            SUNFLOWER_SEEDS = create(RFDItems.SUNFLOWER_SEEDS)
                    .unlockedBy(Items.SUNFLOWER::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(Items.SUNFLOWER)
            ),
            COLA_NUTS = create(RFDItems.COLA_NUTS)
                    .unlockedBy(RFDItems.COLA_FRUITS::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.COLA_FRUITS)
            ),
            COLA_PLANKS = create(RFDBlocks.COLA_PLANKS).returns(4)
                    .unlockedByTag(() -> RFDTags.RFDItemTags.COLA_LOGS.tag)
                    .viaShapeless(b -> b
                            .requires(RFDTags.RFDItemTags.COLA_LOGS.tag)
                    ),
            SECRET_SEASONING_POWDER = create(RFDItems.SECRET_SEASONING_POWDER).returns(5)
                    .unlockedBy(Items.DRIED_KELP::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(AllItems.WHEAT_FLOUR.get())
                            .requires(Items.BEETROOT)
                            .requires(Items.DRIED_KELP)
                            .requires(RFDTags.RFDItemTags.SALT.tag)
                            .requires(ModItems.ONION.get())
            ),
            BOXED_FRIES = create(RFDBlocks.BOXED_FRIES).returns(1)
                    .unlockedBy(RFDItems.FRENCH_FRIES::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.FRENCH_FRIES.get())
                            .requires(AllItems.CARDBOARD)
                    ),
            BOXED_CHICKEN_NUGGETS = create(RFDBlocks.BOXED_CHICKEN_NUGGETS).returns(1)
                    .unlockedBy(RFDItems.CHICKEN_NUGGETS::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.CHICKEN_NUGGETS.get())
                            .requires(AllItems.CARDBOARD)
                    ),
            DUO_CHICKEN_BUCKET = create(RFDBlocks.DUO_CHICKEN_BUCKET).returns(1)
                    .unlockedBy(RFDItems.ORIGINAL_CHICKEN_DRUMSTICK::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(RFDItems.ORIGINAL_CHICKEN_DRUMSTICK.get())
                            .requires(RFDItems.ORIGINAL_CHICKEN_DRUMSTICK.get())
                            .requires(RFDItems.ORIGINAL_CHICKEN_KEEL.get())
                            .requires(RFDItems.ORIGINAL_CHICKEN_KEEL.get())
                            .requires(AllItems.CARDBOARD)
                    ),
            HOT_DOG = create(RFDItems.HOT_DOG).returns(1)
                    .unlockedBy(CRItems.SAUSAGE::asItem) // mandatory
                    .viaShapeless(b -> b
                            .requires(Items.BREAD)
                            .requires(CRItems.SAUSAGE.get())
                    ),
            TALL_CUP = create(RFDItems.TALL_CUP).returns(3)
            .unlockedBy(Items.GLASS::asItem) // mandatory
            .viaShaped(b -> b
                    .pattern("Y Y")
                    .pattern("Y Y")
                    .pattern(" Y ")
                    .define('Y', Items.GLASS)
            ),
            CARDBOARD_STRAW = create(RFDItems.CARDBOARD_STRAW).returns(12)
                    .unlockedBy(Items.GLASS::asItem) // mandatory
                    .viaShaped(b -> b
                            .pattern("Y Y")
                            .pattern("Y Y")
                            .pattern("Y Y")
                            .define('Y', AllItems.CARDBOARD)
                    ),
            DRUM_PROCESSOR = create(RFDBlocks.DRUM_PROCESSOR)
                    .unlockedBy(Items.IRON_INGOT::asItem) // mandatory
                    .viaShaped(b -> b
                            .pattern(" X ")
                            .pattern(" Y ")
                            .pattern(" Z ")
                            .define('X', AllBlocks.INDUSTRIAL_IRON_BLOCK)
                            .define('Y', AllBlocks.ANDESITE_CASING)
                            .define('Z', AllBlocks.SHAFT)
                    ),
            CONTINUOUS_FRYER = create(RFDBlocks.CONTINUOUS_FRYER)
                    .unlockedBy(Items.COPPER_INGOT::asItem) // mandatory
                    .viaShaped(b -> b
                            .pattern(" X ")
                            .pattern(" Y ")
                            .pattern(" Z ")
                            .define('X', AllBlocks.ANDESITE_LADDER)
                            .define('Y', AllBlocks.SHAFT)
                            .define('Z', AllBlocks.COPPER_CASING)
                    );
    /*            CHEF_HAT_WITH_GOGGLES = create(CRItems.CHEF_HAT_WITH_GOGGLES)
                        .unlockedBy(CRItems.CHEF_HAT::get)
                        .viaShapeless(b -> b
                                .requires(CRItems.CHEF_HAT.get())
                                .requires(AllItems.GOGGLES.get())
                        ),
                COMPOST_TEA_BOTTLE = create(CRItems.COMPOST_TEA_BOTTLE)
                        .unlockedBy(CRFluids.COMPOST_TEA.getBucket()::get)
                        .viaShapeless(b -> b
                                .requires(CRFluids.COMPOST_TEA.getBucket().get())
                                .requires(Items.GLASS_BOTTLE, 8)
                        ),
                COMPOST_TOWER = create(CRBlocks.COMPOST_TOWER_BLOCK)
                        .unlockedBy(Items.BARREL::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Y ")
                                .pattern(" X ")
                                .pattern(" Y ")
                                .define('Y', AllItems.ZINC_INGOT.get())
                                .define('X', Items.BARREL)
                        ),
                EGG_SHELL_TO_BONE_MEAL = create(Items.BONE_MEAL::asItem)
                        .unlockedBy(Items.EGG::asItem)
                        .viaShapeless(b -> b
                                .requires(CRItems.EGG_SHELL.get())
                        ),
                FROZEN_BLOCK = create(CRBlocks.FROZEN_BLOCK)
                        .unlockedBy(Items.BLUE_ICE::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Y ")
                                .pattern("YXY")
                                .pattern(" Y ")
                                .define('Y', Items.BLUE_ICE)
                                .define('X', Items.POWDER_SNOW_BUCKET)
                        ),
                IRRIGATION_TOWER = create(CRBlocks.IRRIGATION_TOWER_BLOCK)
                        .unlockedBy(AllBlocks.FLUID_TANK::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Z ")
                                .pattern("YXY")
                                .define('X', AllBlocks.FLUID_PIPE)
                                .define('Y', AllItems.COPPER_SHEET)
                                .define('Z', AllBlocks.FLUID_TANK)
                        ),
                MECHANICAL_DEMOLDER = create(CRBlocks.MECHANICAL_DEMOLDER)
                        .unlockedBy(AllBlocks.ANDESITE_CASING::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Z ")
                                .pattern(" Y ")
                                .pattern(" X ")
                                .define('Z', AllItems.ANDESITE_ALLOY)
                                .define('Y', AllBlocks.ANDESITE_CASING)
                                .define('X', Items.SLIME_BALL)
                        ),
                ORGANIC_COMPOST = create(ModItems.ORGANIC_COMPOST::get)
                        .unlockedBy(CRItems.COMPOST_RESIDUE::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Y ")
                                .pattern("YXY")
                                .pattern(" Y ")
                                .define('Y', CRItems.COMPOST_RESIDUE)
                                .define('X', Items.DIRT)
                        ),
                OVEN = create(CRBlocks.OVEN)
                        .unlockedBy(AllItems.ANDESITE_ALLOY::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Y ")
                                .pattern(" X ")
                                .pattern(" Y ")
                                .define('Y', AllItems.ANDESITE_ALLOY)
                                .define('X', Items.BARREL)
                        ),
                OVEN_FAN = create(CRBlocks.OVEN_FAN)
                        .unlockedBy(AllBlocks.ANDESITE_CASING::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Y ")
                                .pattern(" X ")
                                .pattern(" Z ")
                                .define('Y', AllBlocks.COGWHEEL)
                                .define('X', AllBlocks.ANDESITE_CASING)
                                .define('Z', AllItems.PROPELLER)
                        ),
                SPREADER = create(CRBlocks.SPREADER_BLOCK)
                        .unlockedBy(AllItems.ANDESITE_ALLOY::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" X ")
                                .pattern("ZSZ")
                                .pattern(" Y ")
                                .define('Y', AllItems.PROPELLER)
                                .define('S', AllBlocks.ANDESITE_CASING)
                                .define('Z', AllItems.TREE_FERTILIZER)
                                .define('X', AllBlocks.COGWHEEL)
                        ),
                SQUEEZE_BASIN = create(CRBlocks.SQUEEZE_BASIN)
                        .unlockedBy(Items.COPPER_INGOT::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" Z ")
                                .pattern("Y Y")
                                .pattern("YYY")
                                .define('Y', Items.COPPER_INGOT)
                                .define('Z', AllItems.COPPER_SHEET)
                        ),
                THRESHER = create(CRBlocks.THRESHER)
                        .unlockedBy(AllItems.ANDESITE_ALLOY::asItem) // mandatory
                        .viaShaped(b -> b
                                .pattern(" S ")
                                .pattern("ZXZ")
                                .pattern(" Y ")
                                .define('Y', AllBlocks.ANDESITE_CASING)
                                .define('Z', AllBlocks.SHAFT)
                                .define('S', AllItems.ANDESITE_ALLOY)
                                .define('X', AllBlocks.MECHANICAL_HARVESTER)
                        );
*/
        // smoking
        GeneratedRecipe
            PANCAKE_MOLD_BAKED = create(RFDItems.PANCAKE_MOLD_BAKED::get)
                .viaCooking(RFDItems.PANCAKE_MOLD_FILLED::get)
                .forDuration(200)
                .inSmoker(),
            CONE_MOLD_BAKED = create(RFDItems.CONE_MOLD_BAKED::get)
                    .viaCooking(RFDItems.CONE_MOLD_FILLED::get)
                    .forDuration(200)
                    .inSmoker(),
            CHEESE_BAKED = create(RFDItems.CHEESE::get)
                    .viaCooking(RFDItems.RAW_CHEESE::get)
                    .forDuration(200)
                    .inSmoker(),
            BURGER_BUN_MOLD_BAKED = create(RFDItems.BURGER_BUN_MOLD_BAKED::get)
                .viaCooking(RFDItems.BURGER_BUN_MOLD_UNBAKED::get)
                .forDuration(200)
                .inSmoker();

    public RFDStandardRecipeGen(PackOutput output) {
        super(output, RatatouilleFriedDelights.MOD_ID);
    }

    GeneratedRecipeBuilder create(ItemProviderEntry<? extends ItemLike> result) {
        return create(result::get);
    }

    GeneratedRecipeBuilder create(Supplier<ItemLike> result) {
        return new GeneratedRecipeBuilder(result);
    }

    //@Override
    //public @NotNull String getName() {
    //    return "Create: RatatouilleFriedDelights's Processing Recipes";
    //}

    class GeneratedRecipeBuilder {

        private String path;
        private String suffix;
        private Supplier<? extends ItemLike> result;
        private ResourceLocation compatDatagenOutput;
        List<ICondition> recipeConditions;

        private Supplier<ItemPredicate> unlockedBy;
        private int amount;

        private GeneratedRecipeBuilder() {
            this.path = "";
            this.recipeConditions = new ArrayList<>();
            this.suffix = "";
            this.amount = 1;
        }

        public GeneratedRecipeBuilder(Supplier<? extends ItemLike> result) {
            this();
            this.result = result;
        }

        public GeneratedRecipeBuilder(ResourceLocation result) {
            this();
            this.compatDatagenOutput = result;
        }

        GeneratedRecipeBuilder returns(int amount) {
            this.amount = amount;
            return this;
        }

        GeneratedRecipeBuilder unlockedBy(Supplier<? extends ItemLike> item) {
            this.unlockedBy = () -> ItemPredicate.Builder.item()
                    .of(item.get())
                    .build();
            return this;
        }

        GeneratedRecipeBuilder unlockedByTag(Supplier<TagKey<Item>> tag) {
            this.unlockedBy = () -> ItemPredicate.Builder.item()
                    .of(tag.get())
                    .build();
            return this;
        }

        GeneratedRecipeBuilder whenModLoaded(String modid) {
            return withCondition(new ModLoadedCondition(modid));
        }

        GeneratedRecipeBuilder whenModMissing(String modid) {
            return withCondition(new NotCondition(new ModLoadedCondition(modid)));
        }

        GeneratedRecipeBuilder withCondition(ICondition condition) {
            recipeConditions.add(condition);
            return this;
        }

        GeneratedRecipeBuilder withSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }

        // FIXME 5.1 refactor - recipe categories as markers instead of sections?
        GeneratedRecipe viaShaped(UnaryOperator<ShapedRecipeBuilder> builder) {
            return register(consumer -> {
                ShapedRecipeBuilder b =
                        builder.apply(ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result.get(), amount));
                if (unlockedBy != null)
                    b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));
                b.save(consumer, createLocation("crafting"));
            });
        }

        GeneratedRecipe viaShapeless(UnaryOperator<ShapelessRecipeBuilder> builder) {
            return register(consumer -> {
                ShapelessRecipeBuilder b =
                        builder.apply(ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, result.get(), amount));
                if (unlockedBy != null)
                    b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));

                b.save(result -> {
                    consumer.accept(!recipeConditions.isEmpty()
                            ? new ConditionSupportingShapelessRecipeResult(result, recipeConditions)
                            : result);
                }, createLocation("crafting"));
            });
        }

        GeneratedRecipe viaNetheriteSmithing(Supplier<? extends Item> base, Supplier<Ingredient> upgradeMaterial) {
            return register(consumer -> {
                SmithingTransformRecipeBuilder b =
                        SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                                Ingredient.of(base.get()), upgradeMaterial.get(), RecipeCategory.COMBAT, result.get()
                                        .asItem());
                b.unlocks("has_item", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(base.get())
                        .build()));
                b.save(consumer, createLocation("crafting"));
            });
        }

        private ResourceLocation createSimpleLocation(String recipeType) {
            return Create.asResource(recipeType + "/" + getRegistryName().getPath() + suffix);
        }

        private ResourceLocation createLocation(String recipeType) {
            return Create.asResource(recipeType + "/" + path + "/" + getRegistryName().getPath() + suffix);
        }

        private ResourceLocation getRegistryName() {
            return compatDatagenOutput == null ? CatnipServices.REGISTRIES.getKeyOrThrow(result.get()
                    .asItem()) : compatDatagenOutput;
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCooking(Supplier<? extends ItemLike> item) {
            return unlockedBy(item).viaCookingIngredient(() -> Ingredient.of(item.get()));
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCookingTag(Supplier<TagKey<Item>> tag) {
            return unlockedByTag(tag).viaCookingIngredient(() -> Ingredient.of(tag.get()));
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCookingIngredient(Supplier<Ingredient> ingredient) {
            return new GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder(ingredient);
        }

        class GeneratedCookingRecipeBuilder {

            private Supplier<Ingredient> ingredient;
            private float exp;
            private int cookingTime;

            private final RecipeSerializer<? extends AbstractCookingRecipe> FURNACE = RecipeSerializer.SMELTING_RECIPE,
                    SMOKER = RecipeSerializer.SMOKING_RECIPE, BLAST = RecipeSerializer.BLASTING_RECIPE,
                    CAMPFIRE = RecipeSerializer.CAMPFIRE_COOKING_RECIPE;

            GeneratedCookingRecipeBuilder(Supplier<Ingredient> ingredient) {
                this.ingredient = ingredient;
                cookingTime = 200;
                exp = 0;
            }

            GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder forDuration(int duration) {
                cookingTime = duration;
                return this;
            }

            GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder rewardXP(float xp) {
                exp = xp;
                return this;
            }

            GeneratedRecipe inFurnace() {
                return inFurnace(b -> b);
            }

            GeneratedRecipe inFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                return create(FURNACE, builder, 1);
            }

            GeneratedRecipe inSmoker() {
                return inSmoker(b -> b);
            }

            GeneratedRecipe inSmoker(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                create(FURNACE, builder, 1);
                create(CAMPFIRE, builder, 3);
                return create(SMOKER, builder, .5f);
            }

            GeneratedRecipe inBlastFurnace() {
                return inBlastFurnace(b -> b);
            }

            GeneratedRecipe inBlastFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                create(FURNACE, builder, 1);
                return create(BLAST, builder, .5f);
            }

            private GeneratedRecipe create(RecipeSerializer<? extends AbstractCookingRecipe> serializer,
                                           UnaryOperator<SimpleCookingRecipeBuilder> builder, float cookingTimeModifier) {
                return register(consumer -> {
                    boolean isOtherMod = compatDatagenOutput != null;

                    SimpleCookingRecipeBuilder b = builder.apply(SimpleCookingRecipeBuilder.generic(ingredient.get(),
                            RecipeCategory.MISC, isOtherMod ? Items.DIRT : result.get(), exp,
                            (int) (cookingTime * cookingTimeModifier), serializer));

                    if (unlockedBy != null)
                        b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));

                    b.save(result -> {
                        consumer.accept(
                                isOtherMod ? new ModdedCookingRecipeResult(result, compatDatagenOutput, recipeConditions)
                                        : result);
                    }, createSimpleLocation(CatnipServices.REGISTRIES.getKeyOrThrow(serializer)
                            .getPath()));
                });
            }
        }
    }

    private record ModdedCookingRecipeResult(FinishedRecipe wrapped, ResourceLocation outputOverride,
                                             List<ICondition> conditions) implements FinishedRecipe {
        @Override
        public ResourceLocation getId() {
            return wrapped.getId();
        }

        @Override
        public RecipeSerializer<?> getType() {
            return wrapped.getType();
        }

        @Override
        public JsonObject serializeAdvancement() {
            return wrapped.serializeAdvancement();
        }

        @Override
        public ResourceLocation getAdvancementId() {
            return wrapped.getAdvancementId();
        }

        @Override
        public void serializeRecipeData(JsonObject object) {
            wrapped.serializeRecipeData(object);
            object.addProperty("result", outputOverride.toString());

            JsonArray conds = new JsonArray();
            conditions.forEach(c -> conds.add(CraftingHelper.serialize(c)));
            object.add("conditions", conds);
        }
    }

    private record ConditionSupportingShapelessRecipeResult(FinishedRecipe wrapped, List<ICondition> conditions)
            implements FinishedRecipe {
        @Override
        public ResourceLocation getId() {
            return wrapped.getId();
        }

        @Override
        public RecipeSerializer<?> getType() {
            return wrapped.getType();
        }

        @Override
        public JsonObject serializeAdvancement() {
            return wrapped.serializeAdvancement();
        }

        @Override
        public ResourceLocation getAdvancementId() {
            return wrapped.getAdvancementId();
        }

        @Override
        public void serializeRecipeData(@NotNull JsonObject pJson) {
            wrapped.serializeRecipeData(pJson);

            JsonArray conds = new JsonArray();
            conditions.forEach(c -> conds.add(CraftingHelper.serialize(c)));
            pJson.add("conditions", conds);
        }
    }
}
