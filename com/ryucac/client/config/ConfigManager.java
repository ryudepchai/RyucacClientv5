package com.ryucac.client.config;

import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/** Persists module states in config/ryucacclient.properties. */
public final class ConfigManager {
    private static final String FILE_NAME = "ryucacclient.properties";
    private ConfigManager() {}

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
    }

    public static void load() {
        Path path = file();
        if (!Files.isRegularFile(path)) return;

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(path)) {
            properties.load(input);
        } catch (IOException exception) {
            System.err.println("[Ryucac] Could not read config: " + exception.getMessage());
            return;
        }

        for (Module module : ClientModules.ALL) {
            // Catalog-only modules must not be restored as active features.
            if (!module.isImplemented()) continue;
            String value = properties.getProperty("module." + module.name());
            if (value != null) module.setEnabled(Boolean.parseBoolean(value));
        }
    }

    public static void save() {
        Properties properties = new Properties();
        for (Module module : ClientModules.ALL) {
            if (module.isImplemented()) {
                properties.setProperty("module." + module.name(), Boolean.toString(module.isEnabled()));
            }
        }

        Path target = file();
        Path temporary = target.resolveSibling(FILE_NAME + ".tmp");
        try {
            Files.createDirectories(target.getParent());
            try (OutputStream output = Files.newOutputStream(temporary)) {
                properties.store(output, "Ryucac Client settings");
            }
            try {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            System.err.println("[Ryucac] Could not save config: " + exception.getMessage());
            try { Files.deleteIfExists(temporary); } catch (IOException ignored) { }
        }
    }
}
