package com.companyname.project.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class ConfigReader {
    private final JsonNode root;

    public ConfigReader() {
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("config/config.json")) {
            ObjectMapper mapper = new ObjectMapper();
            root = mapper.readTree(is);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.json", e);
        }
    }

    public String getBaseUrl() { return root.path("baseUrl").asText(); }
    public String getBrowser() { return root.path("browser").asText("chrome"); }
    public int getExplicitWaitSec() { return root.path("explicitWaitSec").asInt(15); }
    public boolean isHeadless() { return root.path("headless").asBoolean(false); }
}
