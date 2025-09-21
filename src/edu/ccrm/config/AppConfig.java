package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class AppConfig {
    private static AppConfig instance;

    private final Path dataFolder;
    private final int maxCreditsPerSemester;

    private AppConfig() {
        this.dataFolder = Paths.get(System.getProperty("user.dir"), "data");
        this.maxCreditsPerSemester = 24; // business rule
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) instance = new AppConfig();
        return instance;
    }

    public Path getDataFolder() { return dataFolder; }
    public int getMaxCreditsPerSemester() { return maxCreditsPerSemester; }
}
