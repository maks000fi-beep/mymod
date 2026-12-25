// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class ModelCrawlArms22 (4)<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelcrawlarms22_(4)"), "main");
	private final ModelPart group;
	private final ModelPart right_shoulder;
	private final ModelPart right_upper_vine_1;
	private final ModelPart right_upper_vine_2;
	private final ModelPart right_upper_vine_3;
	private final ModelPart right_upper_vine_4;
	private final ModelPart right_mid_vine_1;
	private final ModelPart right_mid_vine_2;
	private final ModelPart right_mid_vine_3;
	private final ModelPart right_mid_vine_4;
	private final ModelPart right_ground_forearm_1;
	private final ModelPart right_ground_forearm_2;
	private final ModelPart right_ground_forearm_3;
	private final ModelPart right_ground_forearm_4;
	private final ModelPart right_ground_forearm_5;
	private final ModelPart right_wrist_palm;
	private final ModelPart right_claw_1;
	private final ModelPart right_claw_1_b;
	private final ModelPart right_claw_1_c;
	private final ModelPart right_claw_2;
	private final ModelPart right_claw_2_b;
	private final ModelPart right_claw_2_c;
	private final ModelPart right_claw_3;
	private final ModelPart right_claw_3_b;
	private final ModelPart right_claw_3_c;
	private final ModelPart right_thorn_19;
	private final ModelPart right_thorn_17;
	private final ModelPart right_thorn_18;
	private final ModelPart right_thorn_16;
	private final ModelPart right_thorn_14;
	private final ModelPart right_thorn_15;
	private final ModelPart right_thorn_13;
	private final ModelPart right_thorn_11;
	private final ModelPart right_thorn_12;
	private final ModelPart right_thorn_10;
	private final ModelPart right_thorn_08;
	private final ModelPart right_thorn_09;
	private final ModelPart right_thorn_07;
	private final ModelPart right_thorn_05;
	private final ModelPart right_thorn_06;
	private final ModelPart right_thorn_04;
	private final ModelPart right_thorn_02;
	private final ModelPart right_thorn_03;
	private final ModelPart right_thorn_01;
	private final ModelPart right_tendril_1a;
	private final ModelPart right_tendril_1b;
	private final ModelPart right_tendril_1c;
	private final ModelPart right_tendril_1d;
	private final ModelPart right_tendril_1e;
	private final ModelPart right_tendril_1f;
	private final ModelPart right_tendril_1g;
	private final ModelPart right_tendril_1h;
	private final ModelPart right_tendril_2a;
	private final ModelPart right_tendril_2b;
	private final ModelPart right_tendril_2c;
	private final ModelPart right_tendril_2d;
	private final ModelPart right_tendril_2e;
	private final ModelPart right_tendril_2f;
	private final ModelPart right_tendril_2g;
	private final ModelPart left_shoulder;
	private final ModelPart left_upper_vine_1;
	private final ModelPart left_upper_vine_2;
	private final ModelPart left_upper_vine_3;
	private final ModelPart left_upper_vine_4;
	private final ModelPart left_mid_vine_1;
	private final ModelPart left_mid_vine_2;
	private final ModelPart left_mid_vine_3;
	private final ModelPart left_mid_vine_4;
	private final ModelPart left_ground_forearm_1;
	private final ModelPart left_ground_forearm_2;
	private final ModelPart left_ground_forearm_3;
	private final ModelPart left_ground_forearm_4;
	private final ModelPart left_ground_forearm_5;
	private final ModelPart left_wrist_palm;
	private final ModelPart left_claw_1;
	private final ModelPart left_claw_1_b;
	private final ModelPart left_claw_1_c;
	private final ModelPart left_claw_2;
	private final ModelPart left_claw_2_b;
	private final ModelPart left_claw_2_c;
	private final ModelPart left_claw_3;
	private final ModelPart left_claw_3_b;
	private final ModelPart left_claw_3_c;
	private final ModelPart left_thorn_19;
	private final ModelPart left_thorn_17;
	private final ModelPart left_thorn_18;
	private final ModelPart left_thorn_16;
	private final ModelPart left_thorn_14;
	private final ModelPart left_thorn_15;
	private final ModelPart left_thorn_13;
	private final ModelPart left_thorn_11;
	private final ModelPart left_thorn_12;
	private final ModelPart left_thorn_10;
	private final ModelPart left_thorn_08;
	private final ModelPart left_thorn_09;
	private final ModelPart left_thorn_07;
	private final ModelPart left_thorn_05;
	private final ModelPart left_thorn_06;
	private final ModelPart left_thorn_04;
	private final ModelPart left_thorn_02;
	private final ModelPart left_thorn_03;
	private final ModelPart left_thorn_01;
	private final ModelPart left_tendril_1a;
	private final ModelPart left_tendril_1b;
	private final ModelPart left_tendril_1c;
	private final ModelPart left_tendril_1d;
	private final ModelPart left_tendril_1e;
	private final ModelPart left_tendril_1f;
	private final ModelPart left_tendril_1g;
	private final ModelPart left_tendril_1h;
	private final ModelPart left_tendril_2a;
	private final ModelPart left_tendril_2b;
	private final ModelPart left_tendril_2c;
	private final ModelPart left_tendril_2d;
	private final ModelPart left_tendril_2e;
	private final ModelPart left_tendril_2f;
	private final ModelPart left_tendril_2g;

	public ModelCrawlArms22 (4)(ModelPart root) {
		this.group = root.getChild("group");
		this.right_shoulder = this.group.getChild("right_shoulder");
		this.right_upper_vine_1 = this.right_shoulder.getChild("right_upper_vine_1");
		this.right_upper_vine_2 = this.right_upper_vine_1.getChild("right_upper_vine_2");
		this.right_upper_vine_3 = this.right_upper_vine_2.getChild("right_upper_vine_3");
		this.right_upper_vine_4 = this.right_upper_vine_3.getChild("right_upper_vine_4");
		this.right_mid_vine_1 = this.right_upper_vine_4.getChild("right_mid_vine_1");
		this.right_mid_vine_2 = this.right_mid_vine_1.getChild("right_mid_vine_2");
		this.right_mid_vine_3 = this.right_mid_vine_2.getChild("right_mid_vine_3");
		this.right_mid_vine_4 = this.right_mid_vine_3.getChild("right_mid_vine_4");
		this.right_ground_forearm_1 = this.right_mid_vine_4.getChild("right_ground_forearm_1");
		this.right_ground_forearm_2 = this.right_ground_forearm_1.getChild("right_ground_forearm_2");
		this.right_ground_forearm_3 = this.right_ground_forearm_2.getChild("right_ground_forearm_3");
		this.right_ground_forearm_4 = this.right_ground_forearm_3.getChild("right_ground_forearm_4");
		this.right_ground_forearm_5 = this.right_ground_forearm_4.getChild("right_ground_forearm_5");
		this.right_wrist_palm = this.right_ground_forearm_5.getChild("right_wrist_palm");
		this.right_claw_1 = this.right_wrist_palm.getChild("right_claw_1");
		this.right_claw_1_b = this.right_claw_1.getChild("right_claw_1_b");
		this.right_claw_1_c = this.right_claw_1_b.getChild("right_claw_1_c");
		this.right_claw_2 = this.right_wrist_palm.getChild("right_claw_2");
		this.right_claw_2_b = this.right_claw_2.getChild("right_claw_2_b");
		this.right_claw_2_c = this.right_claw_2_b.getChild("right_claw_2_c");
		this.right_claw_3 = this.right_wrist_palm.getChild("right_claw_3");
		this.right_claw_3_b = this.right_claw_3.getChild("right_claw_3_b");
		this.right_claw_3_c = this.right_claw_3_b.getChild("right_claw_3_c");
		this.right_thorn_19 = this.right_ground_forearm_5.getChild("right_thorn_19");
		this.right_thorn_17 = this.right_ground_forearm_4.getChild("right_thorn_17");
		this.right_thorn_18 = this.right_ground_forearm_4.getChild("right_thorn_18");
		this.right_thorn_16 = this.right_ground_forearm_3.getChild("right_thorn_16");
		this.right_thorn_14 = this.right_ground_forearm_2.getChild("right_thorn_14");
		this.right_thorn_15 = this.right_ground_forearm_2.getChild("right_thorn_15");
		this.right_thorn_13 = this.right_ground_forearm_1.getChild("right_thorn_13");
		this.right_thorn_11 = this.right_mid_vine_4.getChild("right_thorn_11");
		this.right_thorn_12 = this.right_mid_vine_4.getChild("right_thorn_12");
		this.right_thorn_10 = this.right_mid_vine_3.getChild("right_thorn_10");
		this.right_thorn_08 = this.right_mid_vine_2.getChild("right_thorn_08");
		this.right_thorn_09 = this.right_mid_vine_2.getChild("right_thorn_09");
		this.right_thorn_07 = this.right_mid_vine_1.getChild("right_thorn_07");
		this.right_thorn_05 = this.right_upper_vine_4.getChild("right_thorn_05");
		this.right_thorn_06 = this.right_upper_vine_4.getChild("right_thorn_06");
		this.right_thorn_04 = this.right_upper_vine_3.getChild("right_thorn_04");
		this.right_thorn_02 = this.right_upper_vine_2.getChild("right_thorn_02");
		this.right_thorn_03 = this.right_upper_vine_2.getChild("right_thorn_03");
		this.right_thorn_01 = this.right_upper_vine_1.getChild("right_thorn_01");
		this.right_tendril_1a = this.right_shoulder.getChild("right_tendril_1a");
		this.right_tendril_1b = this.right_tendril_1a.getChild("right_tendril_1b");
		this.right_tendril_1c = this.right_tendril_1b.getChild("right_tendril_1c");
		this.right_tendril_1d = this.right_tendril_1c.getChild("right_tendril_1d");
		this.right_tendril_1e = this.right_tendril_1d.getChild("right_tendril_1e");
		this.right_tendril_1f = this.right_tendril_1e.getChild("right_tendril_1f");
		this.right_tendril_1g = this.right_tendril_1f.getChild("right_tendril_1g");
		this.right_tendril_1h = this.right_tendril_1g.getChild("right_tendril_1h");
		this.right_tendril_2a = this.right_shoulder.getChild("right_tendril_2a");
		this.right_tendril_2b = this.right_tendril_2a.getChild("right_tendril_2b");
		this.right_tendril_2c = this.right_tendril_2b.getChild("right_tendril_2c");
		this.right_tendril_2d = this.right_tendril_2c.getChild("right_tendril_2d");
		this.right_tendril_2e = this.right_tendril_2d.getChild("right_tendril_2e");
		this.right_tendril_2f = this.right_tendril_2e.getChild("right_tendril_2f");
		this.right_tendril_2g = this.right_tendril_2f.getChild("right_tendril_2g");
		this.left_shoulder = this.group.getChild("left_shoulder");
		this.left_upper_vine_1 = this.left_shoulder.getChild("left_upper_vine_1");
		this.left_upper_vine_2 = this.left_upper_vine_1.getChild("left_upper_vine_2");
		this.left_upper_vine_3 = this.left_upper_vine_2.getChild("left_upper_vine_3");
		this.left_upper_vine_4 = this.left_upper_vine_3.getChild("left_upper_vine_4");
		this.left_mid_vine_1 = this.left_upper_vine_4.getChild("left_mid_vine_1");
		this.left_mid_vine_2 = this.left_mid_vine_1.getChild("left_mid_vine_2");
		this.left_mid_vine_3 = this.left_mid_vine_2.getChild("left_mid_vine_3");
		this.left_mid_vine_4 = this.left_mid_vine_3.getChild("left_mid_vine_4");
		this.left_ground_forearm_1 = this.left_mid_vine_4.getChild("left_ground_forearm_1");
		this.left_ground_forearm_2 = this.left_ground_forearm_1.getChild("left_ground_forearm_2");
		this.left_ground_forearm_3 = this.left_ground_forearm_2.getChild("left_ground_forearm_3");
		this.left_ground_forearm_4 = this.left_ground_forearm_3.getChild("left_ground_forearm_4");
		this.left_ground_forearm_5 = this.left_ground_forearm_4.getChild("left_ground_forearm_5");
		this.left_wrist_palm = this.left_ground_forearm_5.getChild("left_wrist_palm");
		this.left_claw_1 = this.left_wrist_palm.getChild("left_claw_1");
		this.left_claw_1_b = this.left_claw_1.getChild("left_claw_1_b");
		this.left_claw_1_c = this.left_claw_1_b.getChild("left_claw_1_c");
		this.left_claw_2 = this.left_wrist_palm.getChild("left_claw_2");
		this.left_claw_2_b = this.left_claw_2.getChild("left_claw_2_b");
		this.left_claw_2_c = this.left_claw_2_b.getChild("left_claw_2_c");
		this.left_claw_3 = this.left_wrist_palm.getChild("left_claw_3");
		this.left_claw_3_b = this.left_claw_3.getChild("left_claw_3_b");
		this.left_claw_3_c = this.left_claw_3_b.getChild("left_claw_3_c");
		this.left_thorn_19 = this.left_ground_forearm_5.getChild("left_thorn_19");
		this.left_thorn_17 = this.left_ground_forearm_4.getChild("left_thorn_17");
		this.left_thorn_18 = this.left_ground_forearm_4.getChild("left_thorn_18");
		this.left_thorn_16 = this.left_ground_forearm_3.getChild("left_thorn_16");
		this.left_thorn_14 = this.left_ground_forearm_2.getChild("left_thorn_14");
		this.left_thorn_15 = this.left_ground_forearm_2.getChild("left_thorn_15");
		this.left_thorn_13 = this.left_ground_forearm_1.getChild("left_thorn_13");
		this.left_thorn_11 = this.left_mid_vine_4.getChild("left_thorn_11");
		this.left_thorn_12 = this.left_mid_vine_4.getChild("left_thorn_12");
		this.left_thorn_10 = this.left_mid_vine_3.getChild("left_thorn_10");
		this.left_thorn_08 = this.left_mid_vine_2.getChild("left_thorn_08");
		this.left_thorn_09 = this.left_mid_vine_2.getChild("left_thorn_09");
		this.left_thorn_07 = this.left_mid_vine_1.getChild("left_thorn_07");
		this.left_thorn_05 = this.left_upper_vine_4.getChild("left_thorn_05");
		this.left_thorn_06 = this.left_upper_vine_4.getChild("left_thorn_06");
		this.left_thorn_04 = this.left_upper_vine_3.getChild("left_thorn_04");
		this.left_thorn_02 = this.left_upper_vine_2.getChild("left_thorn_02");
		this.left_thorn_03 = this.left_upper_vine_2.getChild("left_thorn_03");
		this.left_thorn_01 = this.left_upper_vine_1.getChild("left_thorn_01");
		this.left_tendril_1a = this.left_shoulder.getChild("left_tendril_1a");
		this.left_tendril_1b = this.left_tendril_1a.getChild("left_tendril_1b");
		this.left_tendril_1c = this.left_tendril_1b.getChild("left_tendril_1c");
		this.left_tendril_1d = this.left_tendril_1c.getChild("left_tendril_1d");
		this.left_tendril_1e = this.left_tendril_1d.getChild("left_tendril_1e");
		this.left_tendril_1f = this.left_tendril_1e.getChild("left_tendril_1f");
		this.left_tendril_1g = this.left_tendril_1f.getChild("left_tendril_1g");
		this.left_tendril_1h = this.left_tendril_1g.getChild("left_tendril_1h");
		this.left_tendril_2a = this.left_shoulder.getChild("left_tendril_2a");
		this.left_tendril_2b = this.left_tendril_2a.getChild("left_tendril_2b");
		this.left_tendril_2c = this.left_tendril_2b.getChild("left_tendril_2c");
		this.left_tendril_2d = this.left_tendril_2c.getChild("left_tendril_2d");
		this.left_tendril_2e = this.left_tendril_2d.getChild("left_tendril_2e");
		this.left_tendril_2f = this.left_tendril_2e.getChild("left_tendril_2f");
		this.left_tendril_2g = this.left_tendril_2f.getChild("left_tendril_2g");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition group = partdefinition.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition right_shoulder = group.addOrReplaceChild("right_shoulder", CubeListBuilder.create().texOffs(4, 44).addBox(-4.5F, -3.3073F, -4.5F, 9.0F, 3.6573F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -23.4F, 0.0F, -2.8616F, 0.0F, 0.4636F));

		PartDefinition right_upper_vine_1 = right_shoulder.addOrReplaceChild("right_upper_vine_1", CubeListBuilder.create().texOffs(10, 46).addBox(-4.35F, -3.4264F, -4.35F, 8.7F, 3.7764F, 8.7F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2573F, 0.0F, 0.0214F, -0.1421F, -0.056F));

		PartDefinition right_upper_vine_2 = right_upper_vine_1.addOrReplaceChild("right_upper_vine_2", CubeListBuilder.create().texOffs(0, 47).addBox(-4.2F, -3.4734F, -4.2F, 8.4F, 3.8234F, 8.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3764F, 0.0F, -0.0712F, -0.1515F, -0.0315F));

		PartDefinition right_upper_vine_3 = right_upper_vine_2.addOrReplaceChild("right_upper_vine_3", CubeListBuilder.create().texOffs(13, 48).addBox(-4.05F, -3.2997F, -4.05F, 8.1F, 3.6497F, 8.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4234F, 0.0F, -0.095F, -0.075F, 0.0867F));

		PartDefinition right_upper_vine_4 = right_upper_vine_3.addOrReplaceChild("right_upper_vine_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.9F, -3.1868F, -3.9F, 7.8F, 3.5368F, 7.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2497F, 0.0F, -0.1561F, -0.003F, 0.1182F));

		PartDefinition right_mid_vine_1 = right_upper_vine_4.addOrReplaceChild("right_mid_vine_1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.75F, -3.1045F, -3.75F, 7.5F, 3.4545F, 7.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1368F, 0.0F, -0.1146F, 0.0532F, 0.165F));

		PartDefinition right_mid_vine_2 = right_mid_vine_1.addOrReplaceChild("right_mid_vine_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.6F, -2.8087F, -3.6F, 7.2F, 3.1587F, 7.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0545F, 0.0F, -0.2028F, 0.053F, 0.2227F));

		PartDefinition right_mid_vine_3 = right_mid_vine_2.addOrReplaceChild("right_mid_vine_3", CubeListBuilder.create().texOffs(0, 0).addBox(-3.45F, -2.5579F, -3.45F, 6.9F, 2.9079F, 6.9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.7587F, 0.0F, -0.6487F, -0.0293F, 0.583F));

		PartDefinition right_mid_vine_4 = right_mid_vine_3.addOrReplaceChild("right_mid_vine_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.35F, -2.9293F, -3.35F, 6.7F, 3.2793F, 6.7F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5079F, 0.0F, -1.2194F, -1.4558F, 1.476F));

		PartDefinition right_ground_forearm_1 = right_mid_vine_4.addOrReplaceChild("right_ground_forearm_1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.3F, -3.2764F, -3.3F, 6.6F, 3.6264F, 6.6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8793F, 0.0F, 0.1343F, -0.5959F, -0.0525F));

		PartDefinition right_ground_forearm_2 = right_ground_forearm_1.addOrReplaceChild("right_ground_forearm_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.2F, -3.1821F, -3.2F, 6.4F, 3.5321F, 6.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2264F, 0.0F, -0.0261F, 0.0472F, 0.0478F));

		PartDefinition right_ground_forearm_3 = right_ground_forearm_2.addOrReplaceChild("right_ground_forearm_3", CubeListBuilder.create().texOffs(0, 0).addBox(-3.15F, -2.8785F, -3.15F, 6.3F, 3.2285F, 6.3F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1321F, 0.0F, -0.1311F, -0.0349F, 0.301F));

		PartDefinition right_ground_forearm_4 = right_ground_forearm_3.addOrReplaceChild("right_ground_forearm_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.1F, -2.9637F, -3.1F, 6.2F, 3.3137F, 6.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8285F, 0.0F, -0.2254F, -0.2748F, 0.4265F));

		PartDefinition right_ground_forearm_5 = right_ground_forearm_4.addOrReplaceChild("right_ground_forearm_5", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.8784F, -3.0F, 6.0F, 3.2284F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9137F, 0.0F, 0.0599F, -0.422F, -0.1542F));

		PartDefinition right_wrist_palm = right_ground_forearm_5.addOrReplaceChild("right_wrist_palm", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.5F, -2.5F, 8.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.027F, -2.2F, -0.0963F));

		PartDefinition right_claw_1 = right_wrist_palm.addOrReplaceChild("right_claw_1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0852F, 0.0211F, 0.4861F));

		PartDefinition right_claw_1_b = right_claw_1.addOrReplaceChild("right_claw_1_b", CubeListBuilder.create().texOffs(48, 53).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1701F, 0.0033F, 0.0387F));

		PartDefinition right_claw_1_c = right_claw_1_b.addOrReplaceChild("right_claw_1_c", CubeListBuilder.create().texOffs(54, 0).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(54, 41).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1361F, 0.0021F, 0.031F));

		PartDefinition right_claw_2 = right_wrist_palm.addOrReplaceChild("right_claw_2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2398F, -0.0093F, -0.0772F));

		PartDefinition right_claw_2_b = right_claw_2.addOrReplaceChild("right_claw_2_b", CubeListBuilder.create().texOffs(52, 30).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1673F, 0.0041F, 0.0494F));

		PartDefinition right_claw_2_c = right_claw_2_b.addOrReplaceChild("right_claw_2_c", CubeListBuilder.create().texOffs(54, 8).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(54, 47).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1338F, 0.0027F, 0.0396F));

		PartDefinition right_claw_3 = right_wrist_palm.addOrReplaceChild("right_claw_3", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3901F, -0.1262F, -0.6192F));

		PartDefinition right_claw_3_b = right_claw_3.addOrReplaceChild("right_claw_3_b", CubeListBuilder.create().texOffs(52, 42).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1636F, 0.0049F, 0.0602F));

		PartDefinition right_claw_3_c = right_claw_3_b.addOrReplaceChild("right_claw_3_c", CubeListBuilder.create().texOffs(54, 26).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(55, 38).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1309F, 0.0032F, 0.0483F));

		PartDefinition right_thorn_19 = right_ground_forearm_5.addOrReplaceChild("right_thorn_19", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8625F, -1.9549F, -0.5218F, 0.1914F, -0.0752F, 0.7466F));

		PartDefinition right_thorn_17 = right_ground_forearm_4.addOrReplaceChild("right_thorn_17", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7099F, 0.7873F, 0.3987F, -0.1428F, 0.1849F, 1.8271F));

		PartDefinition right_thorn_18 = right_ground_forearm_4.addOrReplaceChild("right_thorn_18", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0673F, -2.0552F, -1.9733F, 0.7648F, 0.0095F, -0.0236F));

		PartDefinition right_thorn_16 = right_ground_forearm_3.addOrReplaceChild("right_thorn_16", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1353F, -2.1733F, -1.9154F, 0.7216F, 0.0176F, -0.0467F));

		PartDefinition right_thorn_14 = right_ground_forearm_2.addOrReplaceChild("right_thorn_14", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3946F, 2.465F, 0.8253F, -0.4905F, 0.9349F, 2.221F));

		PartDefinition right_thorn_15 = right_ground_forearm_2.addOrReplaceChild("right_thorn_15", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1717F, -2.6173F, -0.6927F, 0.2373F, 0.0494F, -0.409F));

		PartDefinition right_thorn_13 = right_ground_forearm_1.addOrReplaceChild("right_thorn_13", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6277F, -0.6712F, 1.3954F, -0.5046F, 0.329F, 1.1442F));

		PartDefinition right_thorn_11 = right_mid_vine_4.addOrReplaceChild("right_thorn_11", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.085F, 2.0581F, 2.0487F, -1.9962F, 0.759F, 0.5034F));

		PartDefinition right_thorn_12 = right_mid_vine_4.addOrReplaceChild("right_thorn_12", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9566F, -0.7439F, -2.8534F, 1.2394F, -0.2311F, 0.3226F));

		PartDefinition right_thorn_10 = right_mid_vine_3.addOrReplaceChild("right_thorn_10", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5467F, 2.7895F, -0.2583F, 0.0848F, -0.309F, 2.6095F));

		PartDefinition right_thorn_08 = right_mid_vine_2.addOrReplaceChild("right_thorn_08", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5833F, 0.6512F, 2.031F, -0.8397F, -0.6191F, -1.2435F));

		PartDefinition right_thorn_09 = right_mid_vine_2.addOrReplaceChild("right_thorn_09", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1632F, -0.9565F, -2.3723F, 0.8598F, -0.3637F, 0.7628F));

		PartDefinition right_thorn_07 = right_mid_vine_1.addOrReplaceChild("right_thorn_07", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8943F, -2.7879F, -0.9431F, 0.2738F, 0.0813F, -0.574F));

		PartDefinition right_thorn_05 = right_upper_vine_4.addOrReplaceChild("right_thorn_05", CubeListBuilder.create().texOffs(38, 29).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6199F, 1.7092F, 1.8807F, -0.7998F, -0.7692F, -1.5276F));

		PartDefinition right_thorn_06 = right_upper_vine_4.addOrReplaceChild("right_thorn_06", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2892F, -2.2946F, -2.8238F, 0.8854F, 0.0376F, -0.0794F));

		PartDefinition right_thorn_04 = right_upper_vine_3.addOrReplaceChild("right_thorn_04", CubeListBuilder.create().texOffs(36, 29).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0247F, -2.0136F, 3.2226F, -1.0123F, -0.0036F, -0.0065F));

		PartDefinition right_thorn_02 = right_upper_vine_2.addOrReplaceChild("right_thorn_02", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7641F, 2.8144F, -0.2042F, 0.0521F, 0.1262F, -2.3586F));

		PartDefinition right_thorn_03 = right_upper_vine_2.addOrReplaceChild("right_thorn_03", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8278F, -0.6939F, -0.685F, 0.1761F, -0.1434F, 1.366F));

		PartDefinition right_thorn_01 = right_upper_vine_1.addOrReplaceChild("right_thorn_01", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9405F, -3.1773F, 1.7173F, -0.4351F, -0.1119F, -0.4964F));

		PartDefinition right_tendril_1a = right_shoulder.addOrReplaceChild("right_tendril_1a", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.2636F, -1.0F, 2.0F, 6.7636F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3692F, -2.1172F, 1.8636F, -0.6341F, -0.9382F, 0.9259F));

		PartDefinition right_tendril_1b = right_tendril_1a.addOrReplaceChild("right_tendril_1b", CubeListBuilder.create().texOffs(38, 17).addBox(-1.0F, -6.6715F, -1.0F, 2.0F, 7.1715F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.9636F, 0.0F, 0.1641F, -0.1947F, -0.1111F));

		PartDefinition right_tendril_1c = right_tendril_1b.addOrReplaceChild("right_tendril_1c", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.7473F, -1.0F, 2.0F, 6.2473F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6489F, -6.2822F, -0.8421F, 0.2096F, -0.8374F, -0.4541F));

		PartDefinition right_tendril_1d = right_tendril_1c.addOrReplaceChild("right_tendril_1d", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.2561F, -1.0F, 2.0F, 2.7561F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8287F, -5.3087F, 0.8965F, -1.4249F, -1.1728F, 1.5392F));

		PartDefinition right_tendril_1e = right_tendril_1d.addOrReplaceChild("right_tendril_1e", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.5885F, -1.0F, 2.0F, 6.0885F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2405F, -0.5241F, -1.4188F, 0.9099F, 0.1504F, -1.3498F));

		PartDefinition right_tendril_1f = right_tendril_1e.addOrReplaceChild("right_tendril_1f", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.5603F, -1.0F, 2.0F, 6.0603F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.987F, -4.9254F, 1.6538F, -0.481F, -1.2979F, -0.036F));

		PartDefinition right_tendril_1g = right_tendril_1f.addOrReplaceChild("right_tendril_1g", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.6526F, -1.0F, 2.0F, 7.1526F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3745F, -4.9318F, 1.2081F, -0.0752F, -0.4058F, -0.4397F));

		PartDefinition right_tendril_1h = right_tendril_1g.addOrReplaceChild("right_tendril_1h", CubeListBuilder.create().texOffs(36, 19).addBox(-1.0F, -6.6526F, -1.0F, 2.0F, 7.1526F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2629F, -6.2135F, -0.3906F, 0.1231F, -1.0465F, -0.3073F));

		PartDefinition right_tendril_2a = right_shoulder.addOrReplaceChild("right_tendril_2a", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.7964F, -1.0F, 2.0F, 8.2964F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3912F, -5.8174F, -4.0686F, -0.1532F, -0.8307F, 0.6876F));

		PartDefinition right_tendril_2b = right_tendril_2a.addOrReplaceChild("right_tendril_2b", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.3281F, -1.0F, 2.0F, 6.8281F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.4964F, 0.0F, -0.3209F, -0.6752F, 0.3714F));

		PartDefinition right_tendril_2c = right_tendril_2b.addOrReplaceChild("right_tendril_2c", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.2311F, -1.0F, 2.0F, 5.7311F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1235F, -5.6108F, 0.5896F, -0.1629F, -0.526F, 0.6953F));

		PartDefinition right_tendril_2d = right_tendril_2c.addOrReplaceChild("right_tendril_2d", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.4602F, -1.0F, 2.0F, 7.9602F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4025F, -4.6945F, -0.5568F, -0.2852F, -0.3552F, 0.5569F));

		PartDefinition right_tendril_2e = right_tendril_2d.addOrReplaceChild("right_tendril_2e", CubeListBuilder.create().texOffs(42, 25).addBox(-1.0F, -7.4034F, -1.0F, 2.0F, 7.9034F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.404F, -6.8803F, 1.3998F, 0.9599F, -0.2057F, -0.1581F));

		PartDefinition right_tendril_2f = right_tendril_2e.addOrReplaceChild("right_tendril_2f", CubeListBuilder.create().texOffs(36, 24).addBox(-1.0F, -6.7525F, -1.0F, 2.0F, 7.2525F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7037F, -2.9258F, -5.8812F, 0.6012F, 0.1278F, -0.8144F));

		PartDefinition right_tendril_2g = right_tendril_2f.addOrReplaceChild("right_tendril_2g", CubeListBuilder.create().texOffs(40, 13).addBox(-1.0F, -6.7524F, -1.0F, 2.0F, 7.2524F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0197F, -5.8459F, 2.5339F, -1.642F, -1.1661F, 1.4756F));

		PartDefinition left_shoulder = group.addOrReplaceChild("left_shoulder", CubeListBuilder.create().texOffs(0, 36).addBox(-4.5F, -3.3073F, -4.5F, 9.0F, 3.6573F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -23.4F, 0.0F, -2.8616F, 0.0F, -0.4636F));

		PartDefinition left_upper_vine_1 = left_shoulder.addOrReplaceChild("left_upper_vine_1", CubeListBuilder.create().texOffs(2, 46).addBox(-4.35F, -3.4264F, -4.35F, 8.7F, 3.7764F, 8.7F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2573F, 0.0F, 0.0214F, 0.1421F, 0.056F));

		PartDefinition left_upper_vine_2 = left_upper_vine_1.addOrReplaceChild("left_upper_vine_2", CubeListBuilder.create().texOffs(7, 45).addBox(-4.2F, -3.4734F, -4.2F, 8.4F, 3.8234F, 8.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3764F, 0.0F, -0.0712F, 0.1515F, 0.0315F));

		PartDefinition left_upper_vine_3 = left_upper_vine_2.addOrReplaceChild("left_upper_vine_3", CubeListBuilder.create().texOffs(0, 43).addBox(-4.05F, -3.2997F, -4.05F, 8.1F, 3.6497F, 8.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4234F, 0.0F, -0.095F, 0.075F, -0.0867F));

		PartDefinition left_upper_vine_4 = left_upper_vine_3.addOrReplaceChild("left_upper_vine_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.9F, -3.1868F, -3.9F, 7.8F, 3.5368F, 7.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2497F, 0.0F, -0.1561F, 0.003F, -0.1182F));

		PartDefinition left_mid_vine_1 = left_upper_vine_4.addOrReplaceChild("left_mid_vine_1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.75F, -3.1045F, -3.75F, 7.5F, 3.4545F, 7.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1368F, 0.0F, -0.1146F, -0.0532F, -0.165F));

		PartDefinition left_mid_vine_2 = left_mid_vine_1.addOrReplaceChild("left_mid_vine_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.6F, -2.8087F, -3.6F, 7.2F, 3.1587F, 7.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0545F, 0.0F, -0.2028F, -0.053F, -0.2227F));

		PartDefinition left_mid_vine_3 = left_mid_vine_2.addOrReplaceChild("left_mid_vine_3", CubeListBuilder.create().texOffs(0, 0).addBox(-3.45F, -2.5579F, -3.45F, 6.9F, 2.9079F, 6.9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.7587F, 0.0F, -0.6487F, 0.0293F, -0.583F));

		PartDefinition left_mid_vine_4 = left_mid_vine_3.addOrReplaceChild("left_mid_vine_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.35F, -2.9293F, -3.35F, 6.7F, 3.2793F, 6.7F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5079F, 0.0F, -1.2194F, 1.4558F, -1.476F));

		PartDefinition left_ground_forearm_1 = left_mid_vine_4.addOrReplaceChild("left_ground_forearm_1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.3F, -3.2764F, -3.3F, 6.6F, 3.6264F, 6.6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8793F, 0.0F, 0.1343F, 0.5959F, 0.0525F));

		PartDefinition left_ground_forearm_2 = left_ground_forearm_1.addOrReplaceChild("left_ground_forearm_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.2F, -3.1821F, -3.2F, 6.4F, 3.5321F, 6.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2264F, 0.0F, -0.0261F, -0.0472F, -0.0478F));

		PartDefinition left_ground_forearm_3 = left_ground_forearm_2.addOrReplaceChild("left_ground_forearm_3", CubeListBuilder.create().texOffs(0, 0).addBox(-3.15F, -2.8785F, -3.15F, 6.3F, 3.2285F, 6.3F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1321F, 0.0F, -0.1311F, 0.0349F, -0.301F));

		PartDefinition left_ground_forearm_4 = left_ground_forearm_3.addOrReplaceChild("left_ground_forearm_4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.1F, -2.9637F, -3.1F, 6.2F, 3.3137F, 6.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8285F, 0.0F, -0.2254F, 0.2748F, -0.4265F));

		PartDefinition left_ground_forearm_5 = left_ground_forearm_4.addOrReplaceChild("left_ground_forearm_5", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.8784F, -3.0F, 6.0F, 3.2284F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9137F, 0.0F, 0.0599F, 0.422F, 0.1542F));

		PartDefinition left_wrist_palm = left_ground_forearm_5.addOrReplaceChild("left_wrist_palm", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.5F, -2.5F, 8.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.027F, -2.2F, -0.0963F));

		PartDefinition left_claw_1 = left_wrist_palm.addOrReplaceChild("left_claw_1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0852F, -0.0211F, -0.4861F));

		PartDefinition left_claw_1_b = left_claw_1.addOrReplaceChild("left_claw_1_b", CubeListBuilder.create().texOffs(0, 0).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1701F, -0.0033F, -0.0387F));

		PartDefinition left_claw_1_c = left_claw_1_b.addOrReplaceChild("left_claw_1_c", CubeListBuilder.create().texOffs(54, 25).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(54, 49).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1361F, -0.0021F, -0.031F));

		PartDefinition left_claw_2 = left_wrist_palm.addOrReplaceChild("left_claw_2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2398F, 0.0093F, 0.0772F));

		PartDefinition left_claw_2_b = left_claw_2.addOrReplaceChild("left_claw_2_b", CubeListBuilder.create().texOffs(52, 18).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1673F, -0.0041F, -0.0494F));

		PartDefinition left_claw_2_c = left_claw_2_b.addOrReplaceChild("left_claw_2_c", CubeListBuilder.create().texOffs(55, 18).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(54, 39).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1338F, -0.0027F, -0.0396F));

		PartDefinition left_claw_3 = left_wrist_palm.addOrReplaceChild("left_claw_3", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.6F, -2.0F, 4.0F, 3.9F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3901F, 0.1262F, 0.6192F));

		PartDefinition left_claw_3_b = left_claw_3.addOrReplaceChild("left_claw_3_b", CubeListBuilder.create().texOffs(52, 30).addBox(-1.4F, -3.8F, -1.4F, 2.8F, 4.1F, 2.8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, 0.0F, -0.1636F, -0.0049F, -0.0602F));

		PartDefinition left_claw_3_c = left_claw_3_b.addOrReplaceChild("left_claw_3_c", CubeListBuilder.create().texOffs(55, 5).addBox(-0.75F, -4.4F, -0.75F, 1.5F, 4.7F, 1.5F, new CubeDeformation(0.0F))
		.texOffs(58, 48).addBox(-0.3375F, -6.0F, -0.3375F, 0.675F, 1.6F, 0.675F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, -0.1309F, -0.0032F, -0.0483F));

		PartDefinition left_thorn_19 = left_ground_forearm_5.addOrReplaceChild("left_thorn_19", CubeListBuilder.create().texOffs(33, 33).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8625F, -1.9549F, -0.5218F, 0.1914F, 0.0752F, -0.7466F));

		PartDefinition left_thorn_17 = left_ground_forearm_4.addOrReplaceChild("left_thorn_17", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7099F, 0.7873F, 0.3987F, -0.1428F, -0.1849F, -1.8271F));

		PartDefinition left_thorn_18 = left_ground_forearm_4.addOrReplaceChild("left_thorn_18", CubeListBuilder.create().texOffs(40, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0673F, -2.0552F, -1.9733F, 0.7648F, -0.0095F, 0.0236F));

		PartDefinition left_thorn_16 = left_ground_forearm_3.addOrReplaceChild("left_thorn_16", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1353F, -2.1733F, -1.9154F, 0.7216F, -0.0176F, 0.0467F));

		PartDefinition left_thorn_14 = left_ground_forearm_2.addOrReplaceChild("left_thorn_14", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3946F, 2.465F, 0.8253F, -0.4905F, -0.9349F, -2.221F));

		PartDefinition left_thorn_15 = left_ground_forearm_2.addOrReplaceChild("left_thorn_15", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1717F, -2.6173F, -0.6927F, 0.2373F, -0.0494F, 0.409F));

		PartDefinition left_thorn_13 = left_ground_forearm_1.addOrReplaceChild("left_thorn_13", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6277F, -0.6712F, 1.3954F, -0.5046F, -0.329F, -1.1442F));

		PartDefinition left_thorn_11 = left_mid_vine_4.addOrReplaceChild("left_thorn_11", CubeListBuilder.create().texOffs(37, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.085F, 2.0581F, 2.0487F, -1.9962F, -0.759F, -0.5034F));

		PartDefinition left_thorn_12 = left_mid_vine_4.addOrReplaceChild("left_thorn_12", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9566F, -0.7439F, -2.8534F, 1.2394F, 0.2311F, -0.3226F));

		PartDefinition left_thorn_10 = left_mid_vine_3.addOrReplaceChild("left_thorn_10", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5467F, 2.7895F, -0.2583F, 0.0848F, 0.309F, -2.6095F));

		PartDefinition left_thorn_08 = left_mid_vine_2.addOrReplaceChild("left_thorn_08", CubeListBuilder.create().texOffs(32, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5833F, 0.6512F, 2.031F, -0.8397F, 0.6191F, 1.2435F));

		PartDefinition left_thorn_09 = left_mid_vine_2.addOrReplaceChild("left_thorn_09", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1632F, -0.9565F, -2.3723F, 0.8598F, 0.3637F, -0.7628F));

		PartDefinition left_thorn_07 = left_mid_vine_1.addOrReplaceChild("left_thorn_07", CubeListBuilder.create().texOffs(39, 8).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8943F, -2.7879F, -0.9431F, 0.2738F, -0.0813F, 0.574F));

		PartDefinition left_thorn_05 = left_upper_vine_4.addOrReplaceChild("left_thorn_05", CubeListBuilder.create().texOffs(40, 9).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6199F, 1.7092F, 1.8807F, -0.7998F, 0.7692F, 1.5276F));

		PartDefinition left_thorn_06 = left_upper_vine_4.addOrReplaceChild("left_thorn_06", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2892F, -2.2946F, -2.8238F, 0.8854F, -0.0376F, 0.0794F));

		PartDefinition left_thorn_04 = left_upper_vine_3.addOrReplaceChild("left_thorn_04", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0247F, -2.0136F, 3.2226F, -1.0123F, 0.0036F, 0.0065F));

		PartDefinition left_thorn_02 = left_upper_vine_2.addOrReplaceChild("left_thorn_02", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -4.0F, -0.75F, 1.5F, 4.0F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7641F, 2.8144F, -0.2042F, 0.0521F, -0.1262F, 2.3586F));

		PartDefinition left_thorn_03 = left_upper_vine_2.addOrReplaceChild("left_thorn_03", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8278F, -0.6939F, -0.685F, 0.1761F, 0.1434F, -1.366F));

		PartDefinition left_thorn_01 = left_upper_vine_1.addOrReplaceChild("left_thorn_01", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9405F, -3.1773F, 1.7173F, -0.4351F, 0.1119F, 0.4964F));

		PartDefinition left_tendril_1a = left_shoulder.addOrReplaceChild("left_tendril_1a", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.1485F, -1.0F, 2.0F, 7.6485F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3692F, -2.1172F, -1.8636F, 0.3652F, -0.5024F, 0.2462F));

		PartDefinition left_tendril_1b = left_tendril_1a.addOrReplaceChild("left_tendril_1b", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.3759F, -1.0F, 2.0F, 7.8759F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.8485F, 0.0F, -0.5177F, -1.3225F, 0.719F));

		PartDefinition left_tendril_1c = left_tendril_1b.addOrReplaceChild("left_tendril_1c", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.9885F, -1.0F, 2.0F, 8.4885F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1086F, -6.876F, -1.2489F, 0.2522F, -0.7403F, 0.4022F));

		PartDefinition left_tendril_1d = left_tendril_1c.addOrReplaceChild("left_tendril_1d", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -4.9684F, -1.0F, 2.0F, 5.4684F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0761F, -7.1587F, -1.8858F, 0.3835F, -0.1371F, 0.5118F));

		PartDefinition left_tendril_1e = left_tendril_1d.addOrReplaceChild("left_tendril_1e", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.2762F, -1.0F, 2.0F, 5.7762F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9376F, -4.0749F, -1.1981F, 0.4706F, -0.9461F, 0.0364F));

		PartDefinition left_tendril_1f = left_tendril_1e.addOrReplaceChild("left_tendril_1f", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.8516F, -1.0F, 2.0F, 6.3516F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.074F, -4.9755F, 0.0388F, 0.4071F, -0.2043F, -0.3505F));

		PartDefinition left_tendril_1g = left_tendril_1f.addOrReplaceChild("left_tendril_1g", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -4.3496F, -1.0F, 2.0F, 4.8496F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6127F, -5.0687F, -1.5899F, 0.6174F, -1.047F, -0.8853F));

		PartDefinition left_tendril_1h = left_tendril_1g.addOrReplaceChild("left_tendril_1h", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -4.3496F, -1.0F, 2.0F, 4.8496F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0753F, -4.0472F, 0.1174F, -0.0333F, -0.5149F, -0.0022F));

		PartDefinition left_tendril_2a = left_shoulder.addOrReplaceChild("left_tendril_2a", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.9925F, -1.0F, 2.0F, 7.4925F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0979F, -6.2255F, 3.9515F, 0.0154F, -0.7089F, 0.8295F));

		PartDefinition left_tendril_2b = left_tendril_2a.addOrReplaceChild("left_tendril_2b", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.3057F, -1.0F, 2.0F, 6.8057F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6925F, 0.0F, -0.1262F, -0.8559F, -0.1636F));

		PartDefinition left_tendril_2c = left_tendril_2b.addOrReplaceChild("left_tendril_2c", CubeListBuilder.create().texOffs(40, 32).addBox(-1.0F, -6.5977F, -1.0F, 2.0F, 7.0977F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7146F, -5.7308F, 1.6479F, -0.8893F, -0.7631F, 0.7255F));

		PartDefinition left_tendril_2d = left_tendril_2c.addOrReplaceChild("left_tendril_2d", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -8.6262F, -1.0F, 2.0F, 9.1262F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9956F, -5.9644F, 0.3226F, -0.4272F, -0.8926F, 1.6467F));

		PartDefinition left_tendril_2e = left_tendril_2d.addOrReplaceChild("left_tendril_2e", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -6.9044F, -1.0F, 2.0F, 7.4044F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5749F, -6.4476F, -3.8697F, 1.5317F, -0.5098F, -1.1248F));

		PartDefinition left_tendril_2f = left_tendril_2e.addOrReplaceChild("left_tendril_2f", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.3269F, -1.0F, 2.0F, 5.8269F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5344F, -4.7481F, 0.7161F, -1.56F, -1.1693F, 0.9138F));

		PartDefinition left_tendril_2g = left_tendril_2f.addOrReplaceChild("left_tendril_2g", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -5.327F, -1.0F, 2.0F, 5.827F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8921F, -4.595F, -0.7587F, 0.1516F, -0.0346F, 0.3853F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		group.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}