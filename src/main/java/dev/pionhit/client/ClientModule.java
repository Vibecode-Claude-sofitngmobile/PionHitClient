package dev.pionhit.client;
/** Base class for local client-side utility modules. */
public abstract class ClientModule {
    private final String name;
    private boolean enabled;
    protected ClientModule(String name) { this.name = name; }
    public final String getName() { return name; }
    public final boolean isEnabled() { return enabled; }
    public final void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(); else onDisable();
    }
    protected void onEnable() {}
    protected void onDisable() {}
    public void onClientTick() {}
}
