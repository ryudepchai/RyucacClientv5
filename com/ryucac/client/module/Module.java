package com.ryucac.client.module;

/** A single toggleable local client feature. */
public final class Module {
    private final String name;
    private final String description;
    private final Category category;
    private boolean enabled;

    public Module(String name, String description, Category category, boolean enabledByDefault) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.enabled = enabledByDefault;
    }

    public String name() { return name; }
    public String description() { return description; }
    public Category category() { return category; }
    public boolean isEnabled() { return enabled; }
    /** False for catalog entries whose behavior has not been ported yet. */
    public boolean isImplemented() {
        return !description.contains("Implementation not ported")
                && !description.startsWith("Planned:");
    }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void toggle() { enabled = !enabled; }
}
