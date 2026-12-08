package dev.pionhit.client;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ModuleManager {
    private static final Map<String, ClientModule> MODULES = new LinkedHashMap<>();
    private ModuleManager() {}
    public static void register(ClientModule module) {
        MODULES.put(module.getName().toLowerCase(), module);
    }
    public static ClientModule get(String name) { return MODULES.get(name.toLowerCase()); }
    public static Collection<ClientModule> all() {
        return Collections.unmodifiableCollection(MODULES.values());
    }
    public static void registerDefaults() {
        register(new FpsInfoModule());
        register(new PracticeTrackerModule());
    }
    public static void tick() {
        for (ClientModule module : MODULES.values()) {
            if (module.isEnabled()) module.onClientTick();
        }
    }
}
