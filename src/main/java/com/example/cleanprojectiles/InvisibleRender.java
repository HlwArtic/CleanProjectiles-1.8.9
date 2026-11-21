package com.example.cleanprojectiles;

import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

// A renderer that draws nothing at all (no model, shadow, fire overlay or hitbox).
public class InvisibleRender<T extends Entity> extends Render<T> {

    public InvisibleRender(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public boolean shouldRender(T entity, ICamera camera, double camX, double camY, double camZ) {
        return false;
    }

    @Override
    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        // intentionally empty
    }

    @Override
    protected ResourceLocation getEntityTexture(T entity) {
        return null;
    }
}
