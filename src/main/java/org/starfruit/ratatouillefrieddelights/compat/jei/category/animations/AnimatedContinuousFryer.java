package org.starfruit.ratatouillefrieddelights.compat.jei.category.animations;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.client.gui.GuiGraphics;
import org.starfruit.ratatouillefrieddelights.entry.RFDBlocks;
import org.starfruit.ratatouillefrieddelights.entry.RFDPartialModels;

public class AnimatedContinuousFryer extends AnimatedKinetics {
    @Override
    public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
        PoseStack matrixStack = graphics.pose();
        int scale = 22;
        matrixStack.pushPose();
        matrixStack.translate(xOffset, yOffset, 0);
        AllGuiTextures.JEI_SHADOW.render(graphics, -15, -4);

        renderPartial(graphics, RFDPartialModels.FRYER_AXIS, scale);
        renderPartial(graphics, RFDPartialModels.FRYER_BELT, scale);
        matrixStack.popPose();

        matrixStack.pushPose();
        matrixStack.translate(xOffset, yOffset, 0);
        blockElement(RFDBlocks.CONTINUOUS_FRYER.getDefaultState())
                .rotateBlock(22.5, 22.5, 0)
                .scale(scale)
                .render(graphics);
        matrixStack.popPose();
    }

    private void renderPartial(GuiGraphics graphics, PartialModel model, int scale) {
        if (model == null || model.get() == null)
            return;
        blockElement(model)
                .rotateBlock(22.5, 22.5, 0)
                .scale(scale)
                .render(graphics);
    }
}
