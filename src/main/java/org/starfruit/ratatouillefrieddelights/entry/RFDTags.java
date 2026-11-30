package org.starfruit.ratatouillefrieddelights.entry;

import net.createmod.catnip.lang.Lang;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;
import org.starfruit.ratatouillefrieddelights.RatatouilleFriedDelights;

import static org.starfruit.ratatouillefrieddelights.entry.RFDTags.NameSpace.COMMON;
import static org.starfruit.ratatouillefrieddelights.entry.RFDTags.NameSpace.MOD;

public class RFDTags {
    public static <T> TagKey<T> optionalTag(Registry<T> registry, ResourceLocation id) {
        return TagKey.create(registry.key(), id);
    }

    public enum NameSpace {

        MOD(RatatouilleFriedDelights.MOD_ID, false, true),
        COMMON("c"),
        TIC("tconstruct"),
        QUARK("quark"),
        GS("galosphere"),
        CURIOS("curios");

        public final String id;
        public final boolean optionalDefault;
        public final boolean alwaysDatagenDefault;

        NameSpace(String id) {
            this(id, true, false);
        }

        NameSpace(String id, boolean optionalDefault, boolean alwaysDatagenDefault) {
            this.id = id;
            this.optionalDefault = optionalDefault;
            this.alwaysDatagenDefault = alwaysDatagenDefault;
        }

        public ResourceLocation id(String path) {
            return ResourceLocation.fromNamespaceAndPath(this.id, path);
        }

        public ResourceLocation id(Enum<?> entry, @Nullable String pathOverride) {
            return this.id(pathOverride != null ? pathOverride : Lang.asId(entry.name()));
        }
    }

    public enum AllItemTags {
        BURGER_BASE,
        BURGER_TOPPINGS,
        RATATOUILLE_BURGER_INGREDIENTS,
        RATATOUILLE_TAB_INVISIBLE,
        RATATOUILLE_BURGER_INGREDIENT_RENDERING_HELPER,
        RATATOUILLE_ICE_CREAM,
        COLA_LOGS(MOD, "cola_logs"),
        STRIPPED_LOGS(COMMON, "stripped_logs"),
        STRIPPED_WOODS(COMMON, "stripped_woods"),
        BUTTER(COMMON, "butter"),
        BUTTER_COMPAT(COMMON, "butter_compat"),
        SALT_DOUGH(COMMON, "salt_dough"),
        PASTRY_BASE(COMMON, "pastry_base"),
        SLICED_POTATO(COMMON, "sliced_potato"),
        RAW_APPLE_PIE(COMMON, "raw_apple_pie");

        public final TagKey<Item> tag;
        public final boolean alwaysDatagen;

        AllItemTags() {
            this(NameSpace.MOD);
        }

        AllItemTags(RFDTags.NameSpace namespace) {
            this(namespace, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        AllItemTags(RFDTags.NameSpace namespace, String path) {
            this(namespace, path, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        AllItemTags(RFDTags.NameSpace namespace, boolean optional, boolean alwaysDatagen) {
            this(namespace, null, optional, alwaysDatagen);
        }

        AllItemTags(RFDTags.NameSpace namespace, String path, boolean optional, boolean alwaysDatagen) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace.id, path == null ? Lang.asId(name()) : path);
            if (optional) {
                tag = optionalTag(BuiltInRegistries.ITEM, id);
            } else {
                tag = ItemTags.create(id);
            }
            this.alwaysDatagen = alwaysDatagen;
        }

        @SuppressWarnings("deprecation")
        public boolean matches(Item item) {
            return item.builtInRegistryHolder()
                    .is(tag);
        }

        public boolean matches(ItemStack stack) {
            return stack.is(tag);
        }

        private static void init() {
        }
    }

    public enum AllBlockTags {

        STRIPPED_LOGS(COMMON),
        STRIPPED_WOOD(COMMON),
        STRIPPED_WOODS(COMMON, "stripped_woods"),
        COLA_LOGS(MOD, "cola_logs"),
        ;

        public final TagKey<Block> tag;
        public final boolean alwaysDatagen;

        AllBlockTags() {
            this(NameSpace.MOD);
        }

        AllBlockTags(NameSpace namespace) {
            this(namespace, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        AllBlockTags(NameSpace namespace, String path) {
            this(namespace, path, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        AllBlockTags(NameSpace namespace, boolean optional, boolean alwaysDatagen) {
            this(namespace, null, optional, alwaysDatagen);
        }

        AllBlockTags(NameSpace namespace, String path, boolean optional, boolean alwaysDatagen) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace.id, path == null ? Lang.asId(name()) : path);
            if (optional) {
                tag = optionalTag(BuiltInRegistries.BLOCK, id);
            } else {
                tag = BlockTags.create(id);
            }
            this.alwaysDatagen = alwaysDatagen;
        }

        @SuppressWarnings("deprecation")
        public boolean matches(Block block) {
            return block.builtInRegistryHolder()
                    .is(tag);
        }

        public boolean matches(ItemStack stack) {
            return stack != null && stack.getItem() instanceof BlockItem blockItem && matches(blockItem.getBlock());
        }

        public boolean matches(BlockState state) {
            return state.is(tag);
        }

        private static void init() {
        }

    }


    public enum RFDFluidTags {

        OIL(MOD),
        KETCHUP(COMMON),
        MAYONNAISE(COMMON);

        public final TagKey<Fluid> tag;

        RFDFluidTags() {
            this(MOD);
        }

        RFDFluidTags(RFDTags.NameSpace namespace) {
            this(namespace, null);
        }

        RFDFluidTags(RFDTags.NameSpace namespace, @Nullable String pathOverride) {
            this.tag = TagKey.create(Registries.FLUID, namespace.id(this, pathOverride));
        }

        public boolean matches(FluidState state) {
            return state.is(tag);
        }

    }
}
