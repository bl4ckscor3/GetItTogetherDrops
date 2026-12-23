package bl4ckscor3.mod.getittogetherdrops;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.ModConfigEvents;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class FabricEntrypoint implements ModInitializer {
	@Override
	public void onInitialize() {
		ConfigRegistry.INSTANCE.register(GetItTogetherDrops.MODID, ModConfig.Type.SYNCED, GetItTogetherDropsConfig.CONFIG_SPEC);
		ModConfigEvents.loading(GetItTogetherDrops.MODID).register(config -> GetItTogetherDropsConfig.onConfigChange(config.getSpec()));
		ModConfigEvents.reloading(GetItTogetherDrops.MODID).register(config -> GetItTogetherDropsConfig.onConfigChange(config.getSpec()));
		ModConfigEvents.unloading(GetItTogetherDrops.MODID).register(config -> GetItTogetherDropsConfig.onConfigChange(config.getSpec()));
	}
}
