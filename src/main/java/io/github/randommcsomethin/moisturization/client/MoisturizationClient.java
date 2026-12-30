package io.github.randommcsomethin.moisturization.client;

import io.github.randommcsomethin.moisturization.particles.SprinklerDropWaterParticle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;

@net.fabricmc.api.Environment(net.fabricmc.api.EnvType.CLIENT)
public class MoisturizationClient  implements ClientModInitializer {
    public static SimpleParticleType SPRINKLER_DROP_WATER;

    @Override
    public void onInitializeClient() {
        SPRINKLER_DROP_WATER = Registry.register(Registries.PARTICLE_TYPE, Identifier.of("moisturization", "sprinkler_drop_water"), FabricParticleTypes.simple());

        ParticleFactoryRegistry.getInstance().register(SPRINKLER_DROP_WATER, SprinklerDropWaterParticle.DefaultFactory::new);
    }

}
