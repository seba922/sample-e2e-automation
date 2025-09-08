package org.example.configuration;

import com.google.gson.Gson;
import org.example.dto.ConfigDto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuration {
    private static ConfigDto configDto;

    public static synchronized ConfigDto getConfiguration() {
        if (configDto == null) {
            Gson gson = new Gson();

            String jsonString;
            try {
                jsonString = Files.readString(Path.of("src/main/resources/config.json"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            return configDto = gson.fromJson(jsonString, ConfigDto.class);
        }

        return configDto;
    }
}
