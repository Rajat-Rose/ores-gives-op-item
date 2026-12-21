
package com.oresgivesop.client.renderer;

import com.oresgivesop.client.model.OreDogModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.TamableAnimal;

/**
 * Renderer used by each tameable Ore Dog.
 * Each registered dog keeps its own tier texture.
 */
public final class OreDogRenderer<T extends TamableAnimal>
        extends MobRenderer<T, LivingEntityRenderState, OreDogModel> {

    private final Identifier texture;

    public OreDogRenderer(
            EntityRendererProvider.Context context,
            ModelLayerLocation layer,
            Identifier texture
    ) {
        super(context, new OreDogModel(context.bakeLayer(layer)), 0.45F);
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
