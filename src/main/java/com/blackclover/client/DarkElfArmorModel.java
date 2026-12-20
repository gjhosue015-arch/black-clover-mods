package com.blackclover.client;

import com.blackclover.BlackCloverMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

/**
 * Piezas 3D de la armadura del elfo oscuro. Cada pieza esta pensada para pegarse a una parte del cuerpo
 * (hombros, torso, cadera, botas). En el modelo +x es la izquierda del jugador y -y es hacia arriba.
 */
public class DarkElfArmorModel {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(BlackCloverMod.MODID, "dark_elf_armor"), "main");

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition p = mesh.getRoot();

        // ---- Hombreras con puas (pivote = hombro) ----
        p.addOrReplaceChild("right_pauldron", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.6F, -3.2F, -3.1F, 6.2F, 2.2F, 6.2F)
                .texOffs(0, 0).addBox(-4.2F, -1.2F, -2.7F, 5.4F, 2.0F, 5.4F), PartPose.ZERO);
        p.addOrReplaceChild("right_spike_up", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.6F, -5.0F, -0.6F, 1.2F, 5.0F, 1.2F),
                PartPose.offsetAndRotation(-3.2F, -3.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        p.addOrReplaceChild("right_spike_out", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5F, -3.2F, -0.5F, 1.0F, 3.2F, 1.0F),
                PartPose.offsetAndRotation(-4.4F, -0.6F, 0.0F, 0.0F, 0.0F, -1.25F));

        p.addOrReplaceChild("left_pauldron", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.6F, -3.2F, -3.1F, 6.2F, 2.2F, 6.2F)
                .texOffs(0, 0).addBox(-1.2F, -1.2F, -2.7F, 5.4F, 2.0F, 5.4F), PartPose.ZERO);
        p.addOrReplaceChild("left_spike_up", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.6F, -5.0F, -0.6F, 1.2F, 5.0F, 1.2F),
                PartPose.offsetAndRotation(3.2F, -3.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        p.addOrReplaceChild("left_spike_out", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5F, -3.2F, -0.5F, 1.0F, 3.2F, 1.0F),
                PartPose.offsetAndRotation(4.4F, -0.6F, 0.0F, 0.0F, 0.0F, 1.25F));

        // ---- Torso (pivote = cuerpo): cuello alto, placa con gema, aleta dorsal ----
        p.addOrReplaceChild("collar", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.6F, -0.9F, -2.7F, 9.2F, 1.8F, 5.4F), PartPose.ZERO);
        p.addOrReplaceChild("crest", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.2F, 1.2F, -2.95F, 6.4F, 5.2F, 0.95F)
                .texOffs(0, 0).addBox(-1.6F, 6.2F, -2.9F, 3.2F, 2.0F, 0.9F), PartPose.ZERO);
        p.addOrReplaceChild("crest_gem", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.0F, 2.6F, -3.4F, 2.0F, 2.2F, 0.5F), PartPose.ZERO);
        p.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.6F, 0.6F, 2.0F, 1.2F, 8.0F, 1.8F), PartPose.ZERO);

        // ---- Cadera (pivote = cuerpo) ----
        p.addOrReplaceChild("fauld", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.4F, 10.4F, -2.9F, 8.8F, 3.4F, 0.9F), PartPose.ZERO);
        p.addOrReplaceChild("hip_right", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.9F, 9.0F, -2.4F, 1.0F, 4.0F, 4.8F), PartPose.ZERO);
        p.addOrReplaceChild("hip_left", CubeListBuilder.create()
                .texOffs(0, 0).addBox(3.9F, 9.0F, -2.4F, 1.0F, 4.0F, 4.8F), PartPose.ZERO);

        // ---- Botas (pivote = pierna) ----
        p.addOrReplaceChild("right_boot", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, 8.0F, -2.5F, 5.0F, 1.4F, 5.0F)
                .texOffs(0, 0).addBox(-2.4F, 10.6F, -3.1F, 4.8F, 1.4F, 1.2F), PartPose.ZERO);
        p.addOrReplaceChild("right_boot_fin", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.4F, -2.2F, -1.6F, 0.8F, 4.4F, 3.2F),
                PartPose.offsetAndRotation(-2.8F, 8.8F, 1.0F, 0.0F, 0.0F, -0.2F));
        p.addOrReplaceChild("left_boot", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, 8.0F, -2.5F, 5.0F, 1.4F, 5.0F)
                .texOffs(0, 0).addBox(-2.4F, 10.6F, -3.1F, 4.8F, 1.4F, 1.2F), PartPose.ZERO);
        p.addOrReplaceChild("left_boot_fin", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.4F, -2.2F, -1.6F, 0.8F, 4.4F, 3.2F),
                PartPose.offsetAndRotation(2.8F, 8.8F, 1.0F, 0.0F, 0.0F, 0.2F));

        return LayerDefinition.create(mesh, 64, 64);
    }
}
