package com.blackmoss.thaumaturgeadditions.spell;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.casters.FocusEffect;
import thaumcraft.api.casters.FocusPackage;
import thaumcraft.api.casters.NodeSetting;
import thaumcraft.api.casters.Trajectory;
import thaumcraft.api.crafting.IDustTrigger;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.common.lib.network.PacketHandler;
import thaumcraft.common.lib.network.fx.PacketFXFocusPartImpact;

public class SalisMundusEffect extends FocusEffect {
    public static final int ELEMENT_COLOR = 0x4A6E8A;
    private static final float SOUND_VOLUME = 0.33F;
    private static final int SPARKLE_COUNT = 24;

    @Override
    public String getKey() {
        return "focus.%s.salis_mundus".formatted(ThaumaturgeAdditions.MODID);
    }

    @Override
    public String getResearch() {
        return "SALISMUNDUSFOCUS";
    }

    @Override
    public Aspect getAspect() {
        return Aspect.MAGIC;
    }

    @Override
    public int getComplexity() {
        return 3;
    }

    @Override
    public NodeSetting[] createSettings() {
        return new NodeSetting[0];
    }

    @Override
    public boolean execute(RayTraceResult result, Trajectory trajectory, float power, int index) {
        if (result == null
                || result.typeOfHit != RayTraceResult.Type.BLOCK
                || result.getBlockPos() == null
                || result.sideHit == null) {
            return false;
        }
        FocusPackage focusPackage = getPackage();
        if (focusPackage == null || focusPackage.world == null) {
            return false;
        }
        EntityLivingBase caster = focusPackage.getCaster();
        if (!(caster instanceof EntityPlayer player)) {
            return false;
        }
        World world = focusPackage.world;
        BlockPos pos = result.getBlockPos();
        EnumFacing facing = result.sideHit;

        for (IDustTrigger trigger : IDustTrigger.triggers) {
            IDustTrigger.Placement placement = trigger.getValidFace(world, player, pos, facing);
            if (placement == null) {
                continue;
            }
            PacketHandler.INSTANCE.sendToAllAround(new PacketFXFocusPartImpact(
                            pos.getX() + 0.5D,
                            pos.getY() + 0.5D,
                            pos.getZ() + 0.5D,
                            new String[]{getKey()}),
                    new NetworkRegistry.TargetPoint(world.provider.getDimension(),
                            result.hitVec.x,
                            result.hitVec.y,
                            result.hitVec.z,
                            64.0D));
            trigger.execute(world, player, pos, placement, facing);
            world.playSound(
                    pos.getX() + 0.5D,
                    pos.getY() + 0.5D,
                    pos.getZ() + 0.5D,
                    SoundsTC.dust,
                    SoundCategory.PLAYERS, SOUND_VOLUME,
                    1.0F + (float) world.rand.nextGaussian() * 0.05F,
                    false);
            return true;
        }
        return false;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void renderParticleFX(
            World world,
            double posX, double posY, double posZ,
            double velX, double velY, double velZ) {
        for (int i = 0; i < SPARKLE_COUNT; i++) {
            double x = posX + (world.rand.nextDouble() - 0.5D) * 0.8D;
            double y = posY + (world.rand.nextDouble() - 0.5D) * 0.8D;
            double z = posZ + (world.rand.nextDouble() - 0.5D) * 0.8D;
            double vx = (world.rand.nextDouble() - 0.5D) * 0.04D;
            double vy = world.rand.nextDouble() * 0.04D;
            double vz = (world.rand.nextDouble() - 0.5D) * 0.04D;
            float red = world.rand.nextFloat();
            float green = (world.rand.nextInt(66) + 189) / 255.0F;
            float blue = (world.rand.nextInt(192) + 64) / 255.0F;
            FXDispatcher.INSTANCE.drawSimpleSparkle(world.rand,
                    x, y, z,
                    vx, vy, vz,
                    0.5F,
                    red, green, blue,
                    world.rand.nextInt(5), 0.85F, 0.5F, 16);
        }
    }
}
