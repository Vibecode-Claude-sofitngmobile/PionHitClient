package dev.pionhit.client;
/** Local practice-session counter; does not control player aim or attacks. */
public final class PracticeTrackerModule extends ClientModule {
    private long practiceTicks;
    public PracticeTrackerModule() { super("Practice Tracker"); }
    @Override public void onClientTick() { practiceTicks++; }
    public long getPracticeTicks() { return practiceTicks; }
    @Override protected void onDisable() { practiceTicks = 0; }
}
