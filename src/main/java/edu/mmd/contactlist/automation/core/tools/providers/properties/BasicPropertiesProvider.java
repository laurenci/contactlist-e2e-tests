package edu.mmd.contactlist.automation.core.tools.providers.properties;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BasicPropertiesProvider implements PropertiesProvider {
    private final Properties properties = new Properties();

    public BasicPropertiesProvider(String path) {
        this.loadProperties(path);
    }

    @Override
    public String getValue(String key) {
        return properties.getProperty(key);
    }

    private void loadProperties(String path) {
        try(InputStream is = this.getClass().getClassLoader().getResourceAsStream(path)) {
            this.properties.load(is);
            log.info("Properties '{}' have been loaded", path);
        } catch (NullPointerException ex) {
            log.error("Unable to access to the properties with path '{}'", path);
            throw ex;
        } catch (IOException ex) {
            log.error("An error occurred when reading from the input stream with path'{}'", path);
            throw new RuntimeException(ex);
        }
    }
}
