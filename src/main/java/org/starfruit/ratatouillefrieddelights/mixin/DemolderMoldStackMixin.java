package org.starfruit.ratatouillefrieddelights.mixin;

import com.simibubi.create.content.kinetics.belt.transport.TransportedItemStack;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.forsteri.ratatouille.content.demolder.MechanicalDemolderBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(MechanicalDemolderBlockEntity.class)
public class DemolderMoldStackMixin {
    @Shadow
    public ItemStackHandler outputInv;

    @Inject(method = "tryProcessOnBelt", at = @At("HEAD"), cancellable = true)
    private void rfd$stopWhenMoldStackIsFull(TransportedItemStack transported, List<ItemStack> results, boolean simulate, CallbackInfoReturnable<Boolean> cir) {
        if (rfd$moldSlotFull())
            cir.setReturnValue(false);
    }

    @Inject(method = "read", at = @At("RETURN"))
    private void rfd$clampStoredMolds(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket, CallbackInfo ci) {
        ItemStack molds = outputInv.getStackInSlot(0);
        int max = rfd$maxMoldCount(molds);
        if (!molds.isEmpty() && molds.getCount() > max)
            molds.setCount(max);
    }

    private boolean rfd$moldSlotFull() {
        ItemStack molds = outputInv.getStackInSlot(0);
        return !molds.isEmpty() && molds.getCount() >= rfd$maxMoldCount(molds);
    }

    private static int rfd$maxMoldCount(ItemStack molds) {
        if (molds.isEmpty())
            return 64;
        return Math.min(64, molds.getMaxStackSize());
    }
}
