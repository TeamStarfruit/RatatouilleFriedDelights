package org.starfruit.ratatouillefrieddelights.content.food;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class ConvertableEdibleItem extends Item {
    private final Supplier<Item> convertsTo;

    public ConvertableEdibleItem(Properties properties, Supplier<Item> convertsTo) {
        super(properties);
        this.convertsTo = convertsTo;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        int before = stack.getCount();
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (convertsTo == null)
            return result;
        if (!(entity instanceof Player player) || player.getAbilities().instabuild)
            return result;
        if (!result.isEmpty() && result.getCount() >= before)
            return result;

        ItemStack leftover = new ItemStack(convertsTo.get());
        if (leftover.isEmpty())
            return result;
        if (result.isEmpty())
            return leftover;
        if (!level.isClientSide && !player.getInventory().add(leftover))
            player.drop(leftover, false);
        return result;
    }
}
