package org.starfruit.ratatouillefrieddelights.content.food;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

import java.util.function.Supplier;

public class DrinkableItem extends RemainderConsumableItem {
    public DrinkableItem(Properties properties, Supplier<Item> remainder) {
        super(properties, remainder);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }
}
