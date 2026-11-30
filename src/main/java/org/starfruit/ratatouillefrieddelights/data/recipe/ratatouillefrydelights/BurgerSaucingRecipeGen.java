package org.starfruit.ratatouillefrieddelights.data.recipe.ratatouillefrydelights;

import com.simibubi.create.api.data.recipe.StandardProcessingRecipeGen;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import org.starfruit.ratatouillefrieddelights.RatatouilleFriedDelights;
import org.starfruit.ratatouillefrieddelights.content.burger.BurgerSaucingRecipe;
import org.starfruit.ratatouillefrieddelights.entry.RFDItems;
import org.starfruit.ratatouillefrieddelights.entry.RFDRecipeTypes;
import org.starfruit.ratatouillefrieddelights.entry.RFDTags;

import java.util.concurrent.CompletableFuture;

public class BurgerSaucingRecipeGen extends StandardProcessingRecipeGen<BurgerSaucingRecipe> {
    GeneratedRecipe
            KETCHUP_SAUCE = this.create("ketchup_sauce", b -> b
                    .require(RFDTags.AllItemTags.BURGER_BASE.tag)
                    .require(RFDTags.RFDFluidTags.KETCHUP.tag, 100)
                    .output(RFDItems.KETCHUP_TOPPING.get())
            ),

    MAYONNAISE_SAUCE = this.create("mayonnaise_sauce", b -> b
            .require(RFDTags.AllItemTags.BURGER_BASE.tag)
            .require(RFDTags.RFDFluidTags.MAYONNAISE.tag, 100)
            .output(RFDItems.MAYONNAISE_TOPPING.get())
    );

    public BurgerSaucingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, RatatouilleFriedDelights.MOD_ID);
    }

    @Override
    protected IRecipeTypeInfo getRecipeType() {
        return RFDRecipeTypes.BURGER_SAUCING;
    }
}
