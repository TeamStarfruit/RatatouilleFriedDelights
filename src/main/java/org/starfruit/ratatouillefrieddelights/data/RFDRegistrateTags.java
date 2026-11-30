package org.starfruit.ratatouillefrieddelights.data;

import com.pyzpre.createbitterballen.index.FluidRegistry;
import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.TagGen;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import org.forsteri.ratatouille.entry.CRTags;
import org.forsteri.ratatouille.entry.CRItems;
import org.starfruit.ratatouillefrieddelights.entry.RFDBlocks;
import org.starfruit.ratatouillefrieddelights.entry.RFDFluids;
import org.starfruit.ratatouillefrieddelights.entry.RFDItems;
import org.starfruit.ratatouillefrieddelights.RatatouilleFriedDelights;
import org.starfruit.ratatouillefrieddelights.entry.RFDTags;
import vectorwing.farmersdelight.common.registry.ModItems;

public class RFDRegistrateTags {
    public static void addGenerators() {
        RatatouilleFriedDelights.REGISTRATE.addDataGenerator(ProviderType.BLOCK_TAGS, RFDRegistrateTags::genBlockTags);
        RatatouilleFriedDelights.REGISTRATE.addDataGenerator(ProviderType.ITEM_TAGS, RFDRegistrateTags::genItemTags);
        RatatouilleFriedDelights.REGISTRATE.addDataGenerator(ProviderType.FLUID_TAGS, RFDRegistrateTags::genFluidTags);
        RatatouilleFriedDelights.REGISTRATE.addDataGenerator(ProviderType.ENTITY_TAGS, RFDRegistrateTags::genEntityTags);
    }

    @SuppressWarnings("deprecated")
    private static void genBlockTags(RegistrateTagsProvider<Block> provIn) {
        TagGen.CreateTagsProvider<Block> prov = new TagGen.CreateTagsProvider<>(provIn, Block::builtInRegistryHolder);

        prov.tag(BlockTags.LOGS)
                .addTag(RFDTags.AllBlockTags.COLA_LOGS.tag);
        prov.tag(BlockTags.LOGS_THAT_BURN)
                .addTag(RFDTags.AllBlockTags.COLA_LOGS.tag);
        prov.tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .addTag(RFDTags.AllBlockTags.COLA_LOGS.tag);
    }

    @SuppressWarnings("deprecated")
    private static void genItemTags(RegistrateTagsProvider<Item> provIn) {
        TagGen.CreateTagsProvider<Item> prov = new TagGen.CreateTagsProvider<>(provIn, Item::builtInRegistryHolder);

        prov.tag(CRTags.MOLD)
                .add(
                        RFDItems.PANCAKE_MOLD.get(),
                        RFDItems.BURGER_BUN_MOLD.get(),
                        RFDItems.TOP_BURGER_BUN.get(),
                        RFDItems.CONE_MOLD.get()
                );

        prov.tag(RFDTags.AllItemTags.RATATOUILLE_ICE_CREAM.tag)
                .add(
                        RFDItems.ICE_CREAM.get(),
                        RFDItems.VANILLA_CONE.get(),
                        RFDItems.ICE_CUBES.get(),
                        RFDItems.CHOCOLATE_SUNDAE.get()
                );

        prov.tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag)
                .add(
                        RFDItems.ICE_CREAM.get(),
                        RFDItems.VANILLA_CONE.get(),
                        RFDItems.CHOCOLATE_SUNDAE.get(),
                        RFDItems.COLA.get(),
                        RFDBlocks.BOXED_CHICKEN_NUGGETS.asItem(),
                        RFDBlocks.BOXED_FRIES.asItem(),
                        RFDBlocks.DUO_CHICKEN_BUCKET.asItem()
                );

        prov.tag(RFDTags.AllItemTags.BURGER_BASE.tag)
                .addTag(RFDTags.AllItemTags.RATATOUILLE_BURGER_INGREDIENTS.tag);

        prov.tag(RFDTags.AllItemTags.BURGER_TOPPINGS.tag) //TODO
                .add(ModItems.BEEF_PATTY.get())
                .add(ModItems.CABBAGE_LEAF.get())
                .addTag(RFDTags.AllItemTags.RATATOUILLE_BURGER_INGREDIENTS.tag);

        prov.tag(RFDTags.AllItemTags.RATATOUILLE_BURGER_INGREDIENTS.tag)
                .add(ModItems.BEEF_PATTY.get())
                .add(ModItems.CABBAGE_LEAF.get());

        prov.tag(RFDTags.AllItemTags.RATATOUILLE_TAB_INVISIBLE.tag)
                .addTag(RFDTags.AllItemTags.RATATOUILLE_BURGER_INGREDIENT_RENDERING_HELPER.tag);

        prov.tag(ItemTags.LOGS)
                .addTag(RFDTags.AllItemTags.COLA_LOGS.tag);
        prov.tag(ItemTags.LOGS_THAT_BURN)
                .addTag(RFDTags.AllItemTags.COLA_LOGS.tag);

        prov.tag(RFDTags.AllItemTags.SALT_DOUGH.tag)
                .add(CRItems.SALTY_DOUGH.get())
                .addOptional(ResourceLocation.fromNamespaceAndPath("createfood", "salt_dough"));

        for (RFDTags.AllItemTags tag : RFDTags.AllItemTags.values()) {
            if (tag.alwaysDatagen) {
                prov.getOrCreateRawBuilder(tag.tag);
            }
        }
    }

    @SuppressWarnings("deprecated")
    private static void genFluidTags(RegistrateTagsProvider<Fluid> provIn) {
        TagGen.CreateTagsProvider<Fluid> prov = new TagGen.CreateTagsProvider<>(provIn, Fluid::builtInRegistryHolder);

        prov.tag(RFDTags.RFDFluidTags.OIL.tag)
                .add(RFDFluids.SUNFLOWER_OIL.get().getSource())
                .addOptional(BuiltInRegistries.FLUID.getKey(FluidRegistry.FRYING_OIL.get().getSource()))
                .addOptional(ResourceLocation.fromNamespaceAndPath("createfood", "vegetable_oil"));

        prov.tag(RFDTags.RFDFluidTags.KETCHUP.tag)
                .add(RFDFluids.KETCHUP.get().getSource())
                .addOptional(ResourceLocation.fromNamespaceAndPath("create_bic_bit", "ketchup"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("createfood", "ketchup"));

        prov.tag(RFDTags.RFDFluidTags.MAYONNAISE.tag)
                .add(RFDFluids.MAYONNAISE.get().getSource())
                .addOptional(ResourceLocation.fromNamespaceAndPath("create_bic_bit", "mayonnaise"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("createfood", "mayonnaise"));
    }
    private static void genEntityTags(RegistrateTagsProvider<EntityType<?>> provIn) {}
}
