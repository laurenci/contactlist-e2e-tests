package edu.mmd.contactlist.automation.core.tools.providers.properties;

import lombok.extern.slf4j.Slf4j;

import edu.mmd.contactlist.automation.core.constants.Environment;
import edu.mmd.contactlist.automation.core.constants.PropertiesPath;

@Slf4j
public class EnvironmentPropertiesProvider extends BasicPropertiesProvider {
    private static final String PROPERTIES_PATH = getPropertiesPathForCurrentEnvironment().getPath();
    private static EnvironmentPropertiesProvider instance;

    private EnvironmentPropertiesProvider() {
        this(PROPERTIES_PATH);
    }

    private EnvironmentPropertiesProvider(String path) {
        super(path);
    }

    public static String getProperty(String key) {
        return getInstance().getValue(key);
    }

    private static EnvironmentPropertiesProvider getInstance() {
        return instance == null ? new EnvironmentPropertiesProvider() : instance;
    }

    private static PropertiesPath getPropertiesPathForCurrentEnvironment() {
        var currentEnvironment = Environment.getEnvironment();
        log.info("Current environment {}", currentEnvironment);
        return switch (currentEnvironment) {
            case LOCAL -> PropertiesPath.LOCAL_RUN;
        };
    }
}
