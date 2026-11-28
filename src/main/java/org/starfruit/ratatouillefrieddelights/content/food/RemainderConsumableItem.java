package org.starfruit.ratatouillefrieddelights.content.food;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class RemainderConsumableItem extends Item {
    private final Supplier<Item> remainder;

    public RemainderConsumableItem(Properties properties, Supplier<Item> remainder) {
        super(properties);
        this.remainder = remainder;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        int before = stack.getCount();
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!(entity instanceof Player player) || player.getAbilities().instabuild)
            return result;
        if (!result.isEmpty() && result.getCount() >= before)
            return result;

        ItemStack leftover = new ItemStack(remainder.get());
        if (leftover.isEmpty())
            return result;
        if (result.isEmpty())
            return leftover;
        if (!level.isClientSide && !player.addItem(leftover))
            player.drop(leftover, false);
        return result;
    }
}
