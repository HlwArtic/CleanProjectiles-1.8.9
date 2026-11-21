package com.example.cleanprojectiles;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

// Client-only: kept in its own class so a dedicated server never loads render classes.
public class ClientSetup {

    public static void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityArrow.class, new IRenderFactory<EntityArrow>() {
            @Override
            public Render<? super EntityArrow> createRenderFor(RenderManager manager) {
                return new InvisibleRender<EntityArrow>(manager);
            }
        });

        RenderingRegistry.registerEntityRenderingHandler(EntitySnowball.class, new IRenderFactory<EntitySnowball>() {
            @Override
            public Render<? super EntitySnowball> createRenderFor(RenderManager manager) {
                return new InvisibleRender<EntitySnowball>(manager);
            }
        });
    }
}
