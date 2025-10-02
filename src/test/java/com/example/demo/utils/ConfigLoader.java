package com.example.demo.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class ConfigLoader {
    private static final Properties properties = new Properties();

    static {
        try {
            properties.load(Files.newInputStream(Paths.get("src/test/resources/environments/default.properties")));
        } catch (IOException e) {
            throw new RuntimeException("Cannot load default.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
