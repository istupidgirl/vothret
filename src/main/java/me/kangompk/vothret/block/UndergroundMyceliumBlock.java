package me.kangompk.vothret.block;

import com.mojang.serialization.MapCodec;
import me.kangompk.vothret.VothretBlocks;
import me.kangompk.vothret.VothretConfiguredFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.lighting.LightEngine;

public class UndergroundMyceliumBlock extends SnowyBlock implements BonemealableBlock {
    public static final MapCodec<UndergroundMyceliumBlock> CODEC = simpleCodec(UndergroundMyceliumBlock::new);
    public MapCodec<UndergroundMyceliumBlock> getCodec() {
        return CODEC;
    }

    public UndergroundMyceliumBlock(Properties settings) {
        super(settings);
    }

    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        super.animateTick(state, world, pos, random);
        if (random.nextInt(10) == 0) {
            world.addParticle(ParticleTypes.MYCELIUM, (double)pos.getX() + random.nextDouble(), (double)pos.getY() + 1.1, (double)pos.getZ() + random.nextDouble(), 0.0, 0.0, 0.0);
        }
    }

    private static boolean canStayAlive(BlockState state, LevelReader world, BlockPos pos) {
        BlockPos blockPos = pos.above();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.is(Blocks.SNOW) && blockState.getValue(SnowLayerBlock.LAYERS) == 1) {
            return true;
        } else if (blockState.getFluidState().isFull()) {
            return false;
        } else {
            int i = LightEngine.getLightDampeningInto(state, blockState, Direction.UP, blockState.getLightDampening());
            return i < 15;
        }
    }

    private static boolean canSpread(BlockState state, LevelReader world, BlockPos pos) {
        BlockPos blockPos = pos.above();
        return canStayAlive(state, world, pos) && !world.getFluidState(blockPos).is(FluidTags.WATER);
    }

    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!canStayAlive(state, world, pos)) {
            if (state.is(VothretBlocks.STONE_MYCELIUM)) {
                world.setBlockAndUpdate(pos, Blocks.STONE.defaultBlockState());
            } else {
                world.setBlockAndUpdate(pos, Blocks.DEEPSLATE.defaultBlockState());
            }
        } else {
            if (world.getMaxLocalRawBrightness(pos.above()) >= 9) {
                BlockState blockState = Blocks.MYCELIUM.defaultBlockState();

                for(int i = 0; i < 4; ++i) {
                    BlockPos blockPos = pos.offset(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
                    if (world.getBlockState(blockPos).is(Blocks.DIRT) && canSpread(blockState, world, blockPos)) {
                        world.setBlockAndUpdate(blockPos, blockState.setValue(SNOWY, world.getBlockState(blockPos.above()).is(Blocks.SNOW)));
                    }
                }
            }
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state) {
        return world.getBlockState(pos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos blockPos = pos.above();

        ChunkGenerator chunkGenerator = world.getChunkSource().getGenerator();
        Registry<ConfiguredFeature<?, ?>> registry = world.registryAccess().lookupOrThrow(Registries.CONFIGURED_FEATURE);

        this.generate(registry, VothretConfiguredFeatures.STONE_PATCH_BONEMEAL, world, chunkGenerator, random, blockPos);
        this.generate(registry, VothretConfiguredFeatures.DEEPSLATE_PATCH_BONEMEAL, world, chunkGenerator, random, blockPos);
    }

    private void generate(Registry<ConfiguredFeature<?, ?>> registry, ResourceKey<ConfiguredFeature<?, ?>> key, ServerLevel world, ChunkGenerator chunkGenerator, RandomSource random, BlockPos pos) {
        registry.getOptional(key).ifPresent((entry) -> entry.place(world, chunkGenerator, random, pos));
    }
}
