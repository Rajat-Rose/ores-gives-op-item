package com.oresgivesop.client.renderer;

import com.oresgivesop.client.model.OreMobModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

/** Renderer used by each hostile Ore Mob; texture is supplied per registered entity. */
public final class OreMobRenderer<T extends Mob>
        extends MobRenderer<T, LivingEntityRenderState, OreMobModel> {

    private final Identifier texture;

    public OreMobRenderer(
            EntityRendererProvider.Context context,
            ModelLayerLocation layer,
            Identifier texture
    ) {
        super(context, new OreMobModel(context.bakeLayer(layer)), 0.65F);
        this.texture = texture;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return texture;
    }
}
