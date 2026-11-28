package org.starfruit.ratatouillefrieddelights.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.forsteri.ratatouille.content.demolder.MechanicalDemolderBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.simibubi.create.content.kinetics.belt.transport.TransportedItemStack;

import java.util.List;

@Mixin(value = MechanicalDemolderBlockEntity.class, remap = false)
public class DemolderMoldStackMixin {
    @Shadow
    public ItemStackHandler outputInv;

    @Inject(method = "tryProcessOnBelt", at = @At("HEAD"), cancellable = true)
    private void rfd$stopWhenMoldSlotFull(TransportedItemStack input, List<ItemStack> outputList, boolean simulate, CallbackInfoReturnable<Boolean> cir) {
        if (clampMolds())
            cir.setReturnValue(false);
    }

    @Inject(method = "read", at = @At("RETURN"))
    private void rfd$clampSavedMolds(CompoundTag compound, boolean clientPacket, CallbackInfo ci) {
        clampMolds();
    }

    private boolean clampMolds() {
        ItemStack molds = outputInv.getStackInSlot(0);
        if (molds.isEmpty())
            return false;
        int max = Math.min(64, molds.getMaxStackSize());
        if (molds.getCount() > max)
            molds.setCount(max);
        return molds.getCount() >= max;
    }
}
