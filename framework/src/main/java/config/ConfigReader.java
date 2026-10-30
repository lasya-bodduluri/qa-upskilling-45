package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    public static String getProperty(String key) {

        Properties properties = new Properties();

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties file not found");
            }

            properties.load(input);
            return properties.getProperty(key);

        } catch (IOException e) {
            throw new RuntimeException("Unable to read config file", e);
        }
    }
}
