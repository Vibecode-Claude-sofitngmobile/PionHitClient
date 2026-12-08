package dev.pionhit.client;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public final class PionHitClient implements ClientModInitializer {
    public static final String MOD_ID = "pionhitclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override public void onInitializeClient() {
        ModuleManager.registerDefaults();
        LOGGER.info("PionHitClient 0.1.0 initialized");
    }
}
