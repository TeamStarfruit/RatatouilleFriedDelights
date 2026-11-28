package org.starfruit.ratatouillefrieddelights.compat.jei.category.animations;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;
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

        if (RFDPartialModels.FRYER_AXIS.get() != null) {
            blockElement(RFDPartialModels.FRYER_AXIS)
                    .rotateBlock(22.5F, 22.5F, 0)
                    .scale(scale)
                    .render(graphics);
        }

        if (RFDPartialModels.FRYER_BELT.get() != null) {
            blockElement(RFDPartialModels.FRYER_BELT)
                    .rotateBlock(22.5, 22.5, 0)
                    .scale(scale)
                    .render(graphics);
        }
        matrixStack.popPose();

        matrixStack.pushPose();
        matrixStack.translate(xOffset, yOffset, 0);
        blockElement(RFDBlocks.CONTINUOUS_FRYER.getDefaultState())
                .rotateBlock(22.5, 22.5, 0)
                .scale(scale)
                .render(graphics);
        matrixStack.popPose();
    }

    private static float getDegrees() {
        return 22.5F;
    }
}
