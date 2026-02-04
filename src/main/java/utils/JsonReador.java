package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.stream.JsonReader;

import java.io.InputStream;

public class JsonReador {
    private static JsonNode configNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = JsonReader.class.getClassLoader()
                    .getResourceAsStream("config/config.json");
            configNode = mapper.readTree(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.json", e);
        }
    }

    public static String get(String key) {
        String env = System.getProperty("env", "dev");
        return configNode.get(env).get(key).asText();
    }

}
