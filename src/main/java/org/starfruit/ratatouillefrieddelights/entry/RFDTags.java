package org.starfruit.ratatouillefrieddelights.entry;

import static com.simibubi.create.AllTags.NameSpace.FORGE;
import static org.starfruit.ratatouillefrieddelights.entry.RFDTags.NameSpace.MOD;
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

public class RFDTags {
    public static <T> TagKey<T> optionalTag(Registry<T> registry, ResourceLocation id) {
        return TagKey.create(registry.key(), id);
    }

    public enum NameSpace {

        MOD(RatatouilleFriedDelights.MOD_ID, false, true),
        FORGE("forge"),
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
            return new ResourceLocation(this.id, path);
        }

        public ResourceLocation id(Enum<?> entry, @Nullable String pathOverride) {
            return this.id(pathOverride != null ? pathOverride : Lang.asId(entry.name()));
        }
    }

    public enum RFDItemTags {
        BURGER_BASE,
        BURGER_TOPPINGS,
        RATATOUILLE_BURGER_INGREDIENTS,
        RATATOUILLE_TAB_INVISIBLE,
        RATATOUILLE_BURGER_INGREDIENT_RENDERING_HELPER,
        RATATOUILLE_ICE_CREAM,
        CONCRETES,
        COLA_LOGS(NameSpace.MOD, "cola_logs"),
        STRIPPED_LOGS(NameSpace.FORGE, "stripped_logs"),
        STRIPPED_WOOD(NameSpace.FORGE, "stripped_wood"),
        BUTTER(NameSpace.COMMON, "butter"),
        BUTTER_COMPAT(NameSpace.COMMON, "butter_compat"),
        SALT_DOUGH(NameSpace.COMMON, "salt_dough"),
        PASTRY_BASE(NameSpace.COMMON, "pastry_base"),
        SLICED_POTATO(NameSpace.COMMON, "sliced_potato"),
        RAW_APPLE_PIE(NameSpace.COMMON, "raw_apple_pie"),
        SALT(NameSpace.COMMON, "salt"),
        CHEESES(NameSpace.COMMON, "cheeses"),
        CHEESE_SLICE(NameSpace.COMMON, "cheese_slice");

        public final TagKey<Item> tag;
        public final boolean alwaysDatagen;

        RFDItemTags() {
            this(NameSpace.MOD);
        }

        RFDItemTags(RFDTags.NameSpace namespace) {
            this(namespace, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        RFDItemTags(RFDTags.NameSpace namespace, String path) {
            this(namespace, path, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        RFDItemTags(RFDTags.NameSpace namespace, boolean optional, boolean alwaysDatagen) {
            this(namespace, null, optional, alwaysDatagen);
        }

        RFDItemTags(RFDTags.NameSpace namespace, String path, boolean optional, boolean alwaysDatagen) {
            ResourceLocation id = new ResourceLocation(namespace.id, path == null ? Lang.asId(name()) : path);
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

    public enum RFDBlockTags {
        STRIPPED_LOGS(NameSpace.FORGE),
        STRIPPED_WOOD(NameSpace.FORGE),
        COLA_LOGS(NameSpace.MOD, "cola_logs"),
        ;

        public final TagKey<Block> tag;
        public final boolean alwaysDatagen;

        RFDBlockTags() {
            this(NameSpace.MOD);
        }

        RFDBlockTags(NameSpace namespace) {
            this(namespace, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        RFDBlockTags(NameSpace namespace, String path) {
            this(namespace, path, namespace.optionalDefault, namespace.alwaysDatagenDefault);
        }

        RFDBlockTags(NameSpace namespace, boolean optional, boolean alwaysDatagen) {
            this(namespace, null, optional, alwaysDatagen);
        }

        RFDBlockTags(NameSpace namespace, String path, boolean optional, boolean alwaysDatagen) {
            ResourceLocation id = new ResourceLocation(namespace.id, path == null ? Lang.asId(name()) : path);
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
        KETCHUP(NameSpace.COMMON),
        MAYONNAISE(NameSpace.COMMON);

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
