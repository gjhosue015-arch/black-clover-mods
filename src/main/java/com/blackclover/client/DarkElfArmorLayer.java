package com.blackclover.client;

import com.blackclover.BlackCloverMod;
import com.blackclover.registry.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

/** Dibuja las piezas 3D de la armadura del elfo oscuro encima de la armadura normal. */
public class DarkElfArmorLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(BlackCloverMod.MODID, "textures/entity/dark_elf_armor_extra.png");

    private final ModelPart rPauldron, rSpikeUp, rSpikeOut, lPauldron, lSpikeUp, lSpikeOut;
    private final ModelPart collar, crest, crestGem, dorsal;
    private final ModelPart fauld, hipRight, hipLeft;
    private final ModelPart rBoot, rFin, lBoot, lFin;

    public DarkElfArmorLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
                             EntityModelSet models) {
        super(parent);
        ModelPart root = models.bakeLayer(DarkElfArmorModel.LAYER);
        rPauldron = root.getChild("right_pauldron");
        rSpikeUp = root.getChild("right_spike_up");
        rSpikeOut = root.getChild("right_spike_out");
        lPauldron = root.getChild("left_pauldron");
        lSpikeUp = root.getChild("left_spike_up");
        lSpikeOut = root.getChild("left_spike_out");
        collar = root.getChild("collar");
        crest = root.getChild("crest");
        crestGem = root.getChild("crest_gem");
        dorsal = root.getChild("dorsal");
        fauld = root.getChild("fauld");
        hipRight = root.getChild("hip_right");
        hipLeft = root.getChild("hip_left");
        rBoot = root.getChild("right_boot");
        rFin = root.getChild("right_boot_fin");
        lBoot = root.getChild("left_boot");
        lFin = root.getChild("left_boot_fin");
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffer, int light, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        if (player.isInvisible()) return;

        boolean chest = player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.DARK_ELF_CHESTPLATE.get());
        boolean legs = player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.DARK_ELF_LEGGINGS.get());
        boolean feet = player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.DARK_ELF_BOOTS.get());
        if (!chest && !legs && !feet) return;

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        PlayerModel<AbstractClientPlayer> m = getParentModel();

        if (chest) {
            draw(pose, m.rightArm, vc, light, rPauldron, rSpikeUp, rSpikeOut);
            draw(pose, m.leftArm, vc, light, lPauldron, lSpikeUp, lSpikeOut);
            draw(pose, m.body, vc, light, collar, crest, crestGem, dorsal);
        }
        if (legs) {
            draw(pose, m.body, vc, light, fauld, hipRight, hipLeft);
        }
        if (feet) {
            draw(pose, m.rightLeg, vc, light, rBoot, rFin);
            draw(pose, m.leftLeg, vc, light, lBoot, lFin);
        }
    }

    /** Se pega a una parte del cuerpo: sigue su posicion y su giro (brazos, agacharse, etc). */
    private static void draw(PoseStack pose, ModelPart anchor, VertexConsumer vc, int light, ModelPart... parts) {
        pose.pushPose();
        anchor.translateAndRotate(pose);
        for (ModelPart part : parts) {
            part.render(pose, vc, light, OverlayTexture.NO_OVERLAY);
        }
        pose.popPose();
    }
}
