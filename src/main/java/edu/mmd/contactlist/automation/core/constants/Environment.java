package edu.mmd.contactlist.automation.core.constants;

public enum Environment {
    LOCAL;

    public static Environment getEnvironment() {
        return Environment.valueOf(System.getProperty("environment"));
    }
}
