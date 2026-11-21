package com.example.cleanprojectiles;

import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod(modid = CleanProjectiles.MODID,
        name = "Clean Projectiles",
        version = CleanProjectiles.VERSION,
        acceptedMinecraftVersions = "[1.8.9]",
        acceptableRemoteVersions = "*")
public class CleanProjectiles {

    public static final String MODID = "cleanprojectiles";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);

        // Renderer overrides only exist on the client.
        if (event.getSide() == Side.CLIENT) {
            ClientSetup.registerRenderers();
        }
    }

    // Stops any fire charge shot by a blaze from entering the world.
    @SubscribeEvent
    public void onEntityJoin(EntityJoinWorldEvent event) {
        if (event.entity instanceof EntitySmallFireball) {
            EntitySmallFireball fireball = (EntitySmallFireball) event.entity;
            if (fireball.shootingEntity instanceof EntityBlaze) {
                event.setCanceled(true);
            }
        }
    }
}
