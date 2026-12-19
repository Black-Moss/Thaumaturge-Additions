package com.blackmoss.thaumaturgeadditions.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.lib.SoundsTC;

import java.util.List;

public final class VoidBrainJarBlockEntity extends TileEntity implements ITickable {
    public static final int MAX_XP = 2000;

    private static final double ATTRACT_RANGE = 25.0D;
    private static final double COLLECT_RANGE = 8.0D;
    private static final int RELEASE_DELAY = 40;
    private static final int EAT_DELAY = 10;
    private static final int BRAIN_SOUND_INTERVAL = 200;
    private static final int MAX_RELEASE_ORBS = 20;
    private static final int ORB_SCAN_INTERVAL = 4;
    public float rotation;
    public float rotationB;
    private int xp;
    private int pendingXp;
    private int releaseDelay;
    private int eatDelay;
    private int soundDelay;
    private int orbScanDelay;
    private boolean nearbyOrb;
    private boolean syncQueued;
    private AxisAlignedBB collectBox;

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = Math.clamp(xp, 0, MAX_XP);
        markDirty();
        queueSync();
    }

    public void requestRelease(EntityPlayer player) {
        if (releaseDelay > 0) {
            releasePendingXp();
            releaseDelay = 0;
        } else if (xp > 0) {
            pendingXp = xp;
            xp = 0;
            releaseDelay = RELEASE_DELAY;
            markDirty();
            queueSync();
        } else {
            return;
        }
        if (world != null && !world.isRemote) {
            world.playSound(player, pos, SoundsTC.jar, SoundCategory.BLOCKS, 0.5F, 1.0F);
        }
    }

    private void releasePendingXp() {
        if (pendingXp <= 0) {
            return;
        }
        int amount = pendingXp;
        pendingXp = 0;
        if (world == null || world.isRemote) {
            return;
        }
        int orbCount = Math.min(amount, MAX_RELEASE_ORBS);
        int baseValue = amount / orbCount;
        int extra = amount % orbCount;
        for (int i = 0; i < orbCount; i++) {
            int value = baseValue + (i < extra ? 1 : 0);
            EntityXPOrb orb = new EntityXPOrb(world,
                    pos.getX() + 0.5D, pos.getY() + 0.5D,
                    pos.getZ() + 0.5D, value);
            world.spawnEntity(orb);
        }
        markDirty();
        queueSync();
    }

    @Override
    public void update() {
        if (world == null) {
            return;
        }
        if (world.isRemote) {
            EntityPlayer player = world.getClosestPlayer(
                    pos.getX() + 0.5D,
                    pos.getY() + 0.5D,
                    pos.getZ() + 0.5D,
                    6.0D, false);
            float target = rotationB;
            if (player != null) {
                target = (float) Math.atan2(
                        player.posZ - (pos.getZ() + 0.5D),
                        player.posX - (pos.getX() + 0.5D));
            } else {
                target += (world.rand.nextFloat() - 0.5F) * 0.04F;
            }
            float delta = target - rotationB;
            while (delta >= (float) Math.PI) {
                delta -= (float) (Math.PI * 2.0D);
            }
            while (delta < -(float) Math.PI) {
                delta += (float) (Math.PI * 2.0D);
            }
            rotation = rotationB;
            rotationB += delta * 0.04F;
            return;
        }

        if (releaseDelay > 0 && --releaseDelay <= 0) {
            releasePendingXp();
        }
        if (eatDelay > 0) {
            eatDelay--;
        }
        if (xp < MAX_XP && (nearbyOrb || --orbScanDelay <= 0)) {
            nearbyOrb = collectClosestOrb();
            if (!nearbyOrb) {
                orbScanDelay = ORB_SCAN_INTERVAL;
            }
        }
        if (++soundDelay >= BRAIN_SOUND_INTERVAL) {
            soundDelay = 0;
            if (world.rand.nextInt(3) == 0) {
                world.playSound(null, pos, SoundsTC.brain, SoundCategory.BLOCKS, 0.1F,
                        0.7F + world.rand.nextFloat() * 0.3F);
            }
        }
        flushSync();
    }

    private boolean collectClosestOrb() {
        if (collectBox == null) {
            collectBox = new AxisAlignedBB(pos).grow(ATTRACT_RANGE, ATTRACT_RANGE, ATTRACT_RANGE);
        }
        List<EntityXPOrb> orbs = world.getEntitiesWithinAABB(EntityXPOrb.class, collectBox);
        EntityXPOrb closest = null;
        double closestDistance = Double.MAX_VALUE;
        for (EntityXPOrb orb : orbs) {
            if (orb == null || orb.isDead) {
                continue;
            }
            double distance = getDistanceSq(orb.posX, orb.posY, orb.posZ);
            if (distance < closestDistance) {
                closestDistance = distance;
                closest = orb;
            }
        }
        if (closest == null) {
            return false;
        }
        if (closestDistance <= COLLECT_RANGE * COLLECT_RANGE) {
            int value = closest.xpValue;
            if (xp + value <= MAX_XP) {
                xp += value;
                closest.setDead();
                eatDelay = EAT_DELAY;
                markDirty();
                queueSync();
            }
        } else if (closestDistance < ATTRACT_RANGE * ATTRACT_RANGE) {
            double strength = (1.0D - closestDistance / (ATTRACT_RANGE * ATTRACT_RANGE)) * 0.05D;
            closest.motionX += (pos.getX() + 0.5D - closest.posX) * strength;
            closest.motionY += (pos.getY() + 0.5D - closest.posY) * strength;
            closest.motionZ += (pos.getZ() + 0.5D - closest.posZ) * strength;
        }
        return true;
    }

    private void queueSync() {
        if (world != null && !world.isRemote) {
            syncQueued = true;
        }
    }

    private void flushSync() {
        if (!syncQueued) {
            return;
        }
        syncQueued = false;
        if (world != null && !world.isRemote) {
            IBlockState state = world.getBlockState(pos);
            world.notifyBlockUpdate(pos, state, state, 3);
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        xp = Math.clamp(compound.getInteger("xp"), 0, MAX_XP);
        pendingXp = Math.clamp(compound.getInteger("pendingXp"), 0, MAX_XP);
        releaseDelay = Math.clamp(compound.getInteger("releaseDelay"), 0, RELEASE_DELAY);
        if (compound.hasKey("rotation")) {
            rotation = compound.getFloat("rotation");
        }
        if (compound.hasKey("rotationB")) {
            rotationB = compound.getFloat("rotationB");
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setInteger("xp", xp);
        compound.setInteger("pendingXp", pendingXp);
        compound.setInteger("releaseDelay", releaseDelay);
        compound.setFloat("rotation", rotation);
        compound.setFloat("rotationB", rotationB);
        return compound;
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound compound = super.getUpdateTag();
        compound.setInteger("xp", xp);
        return compound;
    }
}
