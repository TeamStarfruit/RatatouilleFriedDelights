package org.starfruit.ratatouillefrieddelights.content.drumprocessor;

import net.createmod.catnip.data.Pair;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;

public final class DrumIngredients {
    private DrumIngredients() {}

    public static List<Pair<Ingredient, Integer>> condense(List<Ingredient> recipeIngredients) {
        List<Pair<Ingredient, Integer>> actual = new ArrayList<>();
        for (Ingredient ingredient : recipeIngredients) {
            int add = stackCount(ingredient);
            int index = findMatch(actual, ingredient);
            if (index >= 0) {
                Pair<Ingredient, Integer> existing = actual.get(index);
                actual.set(index, Pair.of(existing.getFirst(), existing.getSecond() + add));
            } else {
                actual.add(Pair.of(ingredient, add));
            }
        }
        return actual;
    }

    private static int stackCount(Ingredient ingredient) {
        ItemStack[] items = ingredient.getItems();
        if (items.length == 1 && items[0].getCount() > 1)
            return items[0].getCount();
        return 1;
    }

    private static int findMatch(List<Pair<Ingredient, Integer>> actual, Ingredient ingredient) {
        ItemStack[] stacks = ingredient.getItems();
        if (stacks.length == 0)
            return -1;
        for (int i = 0; i < actual.size(); i++) {
            if (sameItems(stacks, actual.get(i).getFirst().getItems()))
                return i;
        }
        return -1;
    }

    private static boolean sameItems(ItemStack[] left, ItemStack[] right) {
        if (left.length == 0 || left.length != right.length)
            return false;
        for (int i = 0; i < left.length; i++) {
            if (!ItemStack.isSameItem(left[i], right[i]))
                return false;
        }
        return true;
    }
}
