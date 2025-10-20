package edu.mmd.contactlist.automation.core;

import java.nio.file.Path;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import edu.mmd.contactlist.automation.core.tools.providers.properties.BasicPropertiesProvider;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BasicPropertiesProviderTest {

    private static final Path EXISTING_PATH = Path.of("core", "example.properties");
    private static final Path NON_EXISTING_PATH = Path.of("core", "nonExistingExample.properties");
    private static final Map<String, String> EXPECTED_PROPERTIES = Map.of("key", "value");

    @ParameterizedTest
    @MethodSource("getPropertiesKeys")
    @DisplayName("should load properties from existing file and return expected values")
    void loadProperties_success(String key) {
        var provider = new BasicPropertiesProvider(EXISTING_PATH.toString());
        assertThat(provider.getValue(key)).isEqualTo(EXPECTED_PROPERTIES.get(key));
    }

    @Test
    @DisplayName("should return null for missing property key")
    void loadProperties_missingProperty() {
        var provider = new BasicPropertiesProvider(EXISTING_PATH.toString());
        assertThat(provider.getValue("non.existent.key")).isNull();
    }

    @Test
    @DisplayName("should throw an exception for non-existing properties file")
    void loadProperties_nonExistentSource() {
        assertThatThrownBy(() -> new BasicPropertiesProvider(NON_EXISTING_PATH.toString()));
    }

    private static Stream<Arguments> getPropertiesKeys() {
        return EXPECTED_PROPERTIES.keySet().stream().map(Arguments::of);
    }
}

