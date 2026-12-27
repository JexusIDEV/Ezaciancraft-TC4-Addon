package com.gabid.ezaciancraft.config;

import com.gabid.ezaciancraft.api.registry.EzacianCraftTypeRenders;
import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class EzacianCraftConfiguration {

    public static Configuration config;

    public static final String CAT_ASPECTS = "Aspects";
    public static final String CAT_MACHINES = "Machines";
    public static final String CAT_ESSENTIA = "Essentia";
    public static final String CAT_WORLDGEN = "World Generation";
    public static final String CAT_RENDERING = "General Rendering";
    public static final String CAT_GENERAL = "General";

    public static int CONFIG_VERSION = 1;

    // Aspects Registry
    public static boolean allowAspectTempus = true;
    public static boolean allowAspectSpazio = true;
    public static boolean allowAspectReplicatio = true;
    public static boolean allowAspectMagicus = true;
    public static boolean allowAspectAqueus = true;
    public static boolean allowAspectAerum = true;
    public static boolean allowAspectTerrum = true;
    public static boolean allowAspectIgnus = true;
    public static boolean allowAspectPerdotos = true;
    public static boolean allowAspectOrdos = true;
    public static boolean allowAspectPrimordium = true;

    // Default Configs and Values
    // Essentia
    public static int wirelessInterfacesMaxWorkThreads = 8;
    public static double wirelessInterfacesFillPenaltyMultiplier = 25d;
    public static double wirelessInterfacesSuctionBonusMultiplier = 10d;

    // Machines
    // *Alchemical Mixer
    public static int mixerBaseProcessingTimeSpeed = 8;

    // *SVM alchemical furnace
    public static int alembicsMaxHeight = 8;
    public static float processSpeedBellowsBonus = 2.5f;
    public static int visMaxCapacity = 512;
    public static int visAlembicExpulsion = 2;

    // *Wireless essentia interfaces machines
    public static int wirelessInputInterfaceWorkRadius = 16;
    public static int wirelessOutputInterfaceWorkRadius = 16;

    // *Tube Pressure Valve
    public static int tubePressureValveMaxPumping = 256;

    // *Extended Workbench
    public static int extraDiscountWorkbenchValue = 5;

    //**World Gen
    //*Ores
    public static int crystalyiumMinVeinSize = 1;
    public static int crystalyiumMaxVeinSize = 4;
    public static int crystalyiumVeinsPerChunk = 4;
    public static int crystalyiumMinYGen = 8;
    public static int crystalyiumMaxYGen = 12;

    public static int shadowVoidMetalMinVeinSize = 1;
    public static int shadowVoidMetalMaxVeinSize = 8;
    public static int shadowVoidMetalVeinsPerChunk = 4;
    public static int shadowVoidMetalMinYGen = 1;
    public static int shadowVoidMetalMaxYGen = 8;

    public static int voidSeedMinVeinSize = 1;
    public static int voidSeedMaxVeinSize = 6;
    public static int voidSeedVeinsPerChunk = 8;
    public static int voidSeedMinYGen = 6;
    public static int voidSeedMaxYGen = 16;

    public static boolean enableVoidSeedGeneration = true;
    public static boolean enableCrystalyiumGeneration = true;
    public static boolean enableShadowVoidMetalGeneration = true;

    //**General

    public static boolean enableDebugItems = true;

    public static void initConfig(File file) {
        if (config == null) {
            config = new Configuration(file);
            loadConfigurations();
        }
    }

    public static void loadConfigurations() {
        config.load();
        syncConfigurations();
    }

    public static void syncConfigurations() {
        // World Gen
        enableVoidSeedGeneration = config
            .get(
                CAT_WORLDGEN,
                "enableVoidSeedGeneration",
                true,
                "Allows the generation of this ore in the world.")
            .getBoolean();

        enableCrystalyiumGeneration = config
            .get(
                CAT_WORLDGEN,
                "enableCrystalyiumGeneration",
                true,
                "Allows the generation of this ore in the world.")
            .getBoolean();

        enableShadowVoidMetalGeneration = config
            .get(
                CAT_WORLDGEN,
                "enableShadowVoidMetalGeneration",
                true,
                "Allows the generation of this ore in the world.")
            .getBoolean();

        crystalyiumMinVeinSize = config
            .get(
                CAT_WORLDGEN,
                "crystalyiumMinVeinSize",
                1,
                "The minimum possible to generate the size vein.")
            .getInt();
        crystalyiumMaxVeinSize = config
            .get(
                CAT_WORLDGEN,
                "crystalyiumMaxVeinSize",
                4,
                "The maximum possible to generate the size vein.")
            .getInt();
        crystalyiumVeinsPerChunk = config
            .get(
                CAT_WORLDGEN,
                "crystalyiumVeinsPerChunk",
                4,
                "The maximum chances to generate the vein on a chunk.")
            .getInt();
        crystalyiumMinYGen = config
            .get(
                CAT_WORLDGEN,
                "crystalyiumMinYGen",
                8,
                "The minimum possible on Y Axis to generate the vein.")
            .getInt();
        crystalyiumMaxYGen = config
            .get(
                CAT_WORLDGEN,
                "crystalyiumMaxYGen",
                12,
                "The maximum possible on Y Axis to generate the vein.")
            .getInt();

        voidSeedMinVeinSize = config
            .get(
                CAT_WORLDGEN,
                "voidSeedMinVeinSize",
                1,
                "The minimum possible to generate the size vein.")
            .getInt();
        voidSeedMaxVeinSize = config
            .get(
                CAT_WORLDGEN,
                "voidSeedMaxVeinSize",
                6,
                "The maximum possible to generate the size vein.")
            .getInt();
        voidSeedVeinsPerChunk = config
            .get(
                CAT_WORLDGEN,
                "voidSeedVeinsPerChunk",
                8,
                "The maximum chances to generate the vein on a chunk.")
            .getInt();
        voidSeedMinYGen = config
            .get(
                CAT_WORLDGEN,
                "voidSeedMinYGen",
                6,
                "The minimum possible on Y Axis to generate the vein.")
            .getInt();
        voidSeedMaxYGen = config
            .get(
                CAT_WORLDGEN,
                "voidSeedMaxYGen",
                16,
                "The maximum possible on Y Axis to generate the vein.")
            .getInt();

        shadowVoidMetalMinVeinSize = config
            .get(
                CAT_WORLDGEN,
                "shadowVoidMetalMinVeinSize",
                1,
                "The minimum possible to generate the size vein.")
            .getInt();
        shadowVoidMetalMaxVeinSize = config
            .get(
                CAT_WORLDGEN,
                "shadowVoidMetalMaxVeinSize",
                8,
                "The maximum possible to generate the size vein.")
            .getInt();
        shadowVoidMetalVeinsPerChunk = config
            .get(
                CAT_WORLDGEN,
                "shadowVoidMetalVeinsPerChunk",
                4,
                "The maximum chances to generate the vein on a chunk.")
            .getInt();
        shadowVoidMetalMinYGen = config
            .get(
                CAT_WORLDGEN,
                "shadowVoidMetalMinYGen",
                1,
                "The minimum possible on Y Axis to generate the vein.")
            .getInt();
        shadowVoidMetalMaxYGen = config
            .get(
                CAT_WORLDGEN,
                "shadowVoidMetalMaxYGen",
                8,
                "The maximum possible on Y Axis to generate the vein.")
            .getInt();

        // Aspects
        allowAspectTempus = config
            .get(
                CAT_ASPECTS,
                "allowAspectTempus",
                true,
                "Allows the registry of Tempus Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectSpazio = config
            .get(
                CAT_ASPECTS,
                "allowAspectSpazio",
                true,
                "Allows the registry of Spazio Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectReplicatio = config
            .get(
                CAT_ASPECTS,
                "allowAspectReplicatio",
                true,
                "Allows the registry of Replicatio Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectMagicus = config
            .get(
                CAT_ASPECTS,
                "allowAspectMagicus",
                true,
                "Allows the registry of Magicus Aspect. *Only works if the game is restarted*")
            .getBoolean();

        allowAspectAerum = config
            .get(
                CAT_ASPECTS,
                "allowAspectAerum",
                true,
                "Allows the registry of Aerum Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectIgnus = config
            .get(
                CAT_ASPECTS,
                "allowAspectIgnus",
                true,
                "Allows the registry of Ignus Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectAqueus = config
            .get(
                CAT_ASPECTS,
                "allowAspectAqueus",
                true,
                "Allows the registry of Aqueus Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectTerrum = config
            .get(
                CAT_ASPECTS,
                "allowAspectTerrum",
                true,
                "Allows the registry of Terrum Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectOrdos = config
            .get(
                CAT_ASPECTS,
                "allowAspectOrdos",
                true,
                "Allows the registry of Ordos Aspect. *Only works if the game is restarted*")
            .getBoolean();
        allowAspectPerdotos = config
            .get(
                CAT_ASPECTS,
                "allowAspectPerdotos",
                true,
                "Allows the registry of Perdotos Aspect. *Only works if the game is restarted*")
            .getBoolean();

        allowAspectPrimordium = config
            .get(
                CAT_ASPECTS,
                "allowAspectPrimordium",
                true,
                "Allows the registry of Primordium Aspect. *Only works if the game is restarted*")
            .getBoolean();

        // Essentia
        // *Wireless related configs
        wirelessInterfacesMaxWorkThreads = config
            .get(
                CAT_ESSENTIA,
                "wirelessInterfacesMaxWorkThreads",
                8,
                "How many operations of things can do a interface at the same time.")
            .getInt();

        wirelessInterfacesFillPenaltyMultiplier = config
            .get(
                CAT_ESSENTIA,
                "wirelessInterfacesFillPenaltyMultiplier",
                25d,
                "The multiplier what increases the score penalty of the essentia search in how much is filled.")
            .getDouble();

        wirelessInterfacesSuctionBonusMultiplier = config.get(
            CAT_ESSENTIA,
            "wirelessInterfacesSuctionBonusMultiplier",
            10d,
            "The multiplier what increases the score bonus of the essentia search in how much suction is requesting.")
            .getDouble();

        // ---- //

        // Machines
        // *Alchemical Mixer
        mixerBaseProcessingTimeSpeed = config
            .get(
                CAT_MACHINES,
                "mixerBaseProcessingSpeedTick",
                8,
                "The max time needed to process the essentia in the Alchemical Mixer.")
            .getInt();

        // *SVM alchemical furnace
        alembicsMaxHeight = config
            .get(CAT_MACHINES, "alembicsMaxHeight", 8, "How the max height that can the furnace hold in alembics.")
            .getInt();

        processSpeedBellowsBonus = (float) config
            .get(
                CAT_MACHINES,
                "processSpeedBellowsBonus",
                2.5D,
                "the base speed multiplied by the bellows for the processing speed.")
            .getDouble();

        visMaxCapacity = config.get(CAT_MACHINES, "visMaxCapacity", 512, "The max capacity which the furnace can hold.")
            .getInt();

        visAlembicExpulsion = config
            .get(
                CAT_MACHINES,
                "visAlembicExpulsion",
                2,
                "How fast the furnace can inject the essentia to the available alembics.")
            .getInt();

        // *wireless
        wirelessInputInterfaceWorkRadius = config
            .get(
                CAT_MACHINES,
                "wirelessInputInterfaceWorkRadius",
                16,
                "The max radius that the interface can search for sources in block units as volume in their facing.",
                1,
                16)
            .getInt();

        wirelessOutputInterfaceWorkRadius = config
            .get(
                CAT_MACHINES,
                "wirelessOutputInterfaceWorkRadius",
                16,
                "The max radius that the interface can search for sources in block units as volume in their facing.",
                1,
                16)
            .getInt();

        // *Tube Pressure Valve
        tubePressureValveMaxPumping = config
            .get(
                CAT_MACHINES,
                "tubePressureValveMaxPumping",
                256,
                "The max amount of suction as pressure in the input side.",
                1,
                Integer.MAX_VALUE)
            .getInt();

        // *extended workbench
        extraDiscountWorkbenchValue = config
            .get(
                CAT_MACHINES,
                "extraDiscountWorkbenchValue",
                5,
                "The initial base discount value that the workbench can work.",
                1,
                20)
            .getInt();

        // ---- //

        // Rendering
        // general block render Types
        String genericRenderComment = "The render type what the block or blocks uses, -1 is full custom.";
        EzacianCraftTypeRenders.ALCHEMICAL_MIXER_RENDER_ID = config
            .get(CAT_RENDERING, "alchemicalMixerTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        EzacianCraftTypeRenders.ETHEREAL_ACCELERATOR_RENDER_ID = config
            .get(CAT_RENDERING, "etherealAcceleratorTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        EzacianCraftTypeRenders.WIRELESS_ESSENTIA_INTERFACES_RENDER_ID = config
            .get(CAT_RENDERING, "wirelessEssentiaInterfaceTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        EzacianCraftTypeRenders.ASPECT_CROP_BLOCK_RENDER_ID = config
            .get(CAT_RENDERING, "aspectCropTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        EzacianCraftTypeRenders.TRANSPARENT_TUBE_RENDER_ID = config
            .get(CAT_RENDERING, "transparentTubeTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        EzacianCraftTypeRenders.CUSTOM_RESERVOIR_RENDER_ID = config
            .get(CAT_RENDERING, "customReservoirTypeRender", -1, genericRenderComment, -1, 1)
            .getInt();

        //**General
        enableDebugItems = config
            .get(CAT_GENERAL, "enableDebugItems", true, "Enables the registration of certain debug items that the dev uses for debugging duh.")
            .getBoolean();

        if (config.hasChanged()) {
            config.save();
        }
    }

    public static void save() {
        config.save();
    }
}
