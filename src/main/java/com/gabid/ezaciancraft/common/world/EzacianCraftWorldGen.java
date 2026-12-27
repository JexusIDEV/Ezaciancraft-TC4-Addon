package com.gabid.ezaciancraft.common.world;

import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.crystalyiumMaxVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.crystalyiumMaxYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.crystalyiumMinVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.crystalyiumMinYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.crystalyiumVeinsPerChunk;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.enableCrystalyiumGeneration;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.enableShadowVoidMetalGeneration;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.enableVoidSeedGeneration;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.shadowVoidMetalMaxVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.shadowVoidMetalMaxYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.shadowVoidMetalMinVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.shadowVoidMetalMinYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.shadowVoidMetalVeinsPerChunk;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.voidSeedMaxVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.voidSeedMaxYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.voidSeedMinVeinSize;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.voidSeedMinYGen;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.voidSeedVeinsPerChunk;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;

import com.gabid.ezaciancraft.api.registry.EzacianCraftBlocks;
import com.gabid.ezaciancraft.api.registry.EzacianCraftResources;

import cpw.mods.fml.common.IWorldGenerator;
import thaumcraft.common.lib.world.ThaumcraftWorldGenerator;

public class EzacianCraftWorldGen implements IWorldGenerator {

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator,
        IChunkProvider chunkProvider) {
        int x = chunkX * 16;
        int z = chunkZ * 16;

        switch (world.provider.dimensionId) {
            case -1:
                this.generateInNether(world, x, z, random);
                break;
            case 1:
                this.generateInEnd(world, x, z, random);
                break;
            default:
                this.generateInOverworld(world, x, z, random);
                break;
        }
    }

    private void generateInOverworld(World world, int chunkX, int chunkZ, Random random) {
        // void seed and shadow ore gen
        if (world.provider.getBiomeGenForCoords(chunkX, chunkZ) == ThaumcraftWorldGenerator.biomeTaint) {
            if (enableVoidSeedGeneration) this.addOre(
                EzacianCraftBlocks.voidSeedOre,
                world,
                random,
                chunkX,
                chunkZ,
                voidSeedMinVeinSize,
                voidSeedMaxVeinSize,
                voidSeedVeinsPerChunk,
                voidSeedMinYGen,
                voidSeedMaxYGen);

            if (enableShadowVoidMetalGeneration) this.addOre(
                EzacianCraftResources.shadowVoidMetalResources.getResourceOreBlock(),
                world,
                random,
                chunkX,
                chunkZ,
                shadowVoidMetalMinVeinSize,
                shadowVoidMetalMaxVeinSize,
                shadowVoidMetalVeinsPerChunk,
                shadowVoidMetalMinYGen,
                shadowVoidMetalMaxYGen);
        }

        // crystalyium gen
        if (enableCrystalyiumGeneration) this.addOre(
            EzacianCraftResources.crudeCrystalyiumResources.getResourceOreBlock(),
            world,
            random,
            chunkX,
            chunkZ,
            crystalyiumMinVeinSize,
            crystalyiumMaxVeinSize,
            crystalyiumVeinsPerChunk,
            crystalyiumMinYGen,
            crystalyiumMaxYGen);
    }

    private void generateInNether(World world, int chunkX, int chunkZ, Random random) {

    }

    private void generateInEnd(World world, int chunkX, int chunkZ, Random random) {

    }

    public void addOre(Block block, World world, Random random, int chunkXPos, int chunkZPos, int minVeinSize,
        int maxVeinSize, int chancesToSpawn, int minY, int maxY) {
        for (int i = 0; i < chancesToSpawn; ++i) {
            int posX = chunkXPos + random.nextInt(16);
            int posY = minY + (maxY > minY ? random.nextInt(maxY - minY) : 0);
            int posZ = chunkZPos + random.nextInt(16);
            int veinSize = Math
                .max(1, minVeinSize + (maxVeinSize > minVeinSize ? random.nextInt(maxVeinSize - minVeinSize) : 0));
            new WorldGenMinable(block, 0, veinSize, Blocks.stone).generate(world, random, posX, posY, posZ);
        }
    }
}
