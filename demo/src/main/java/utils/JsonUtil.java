package utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

public class JsonUtil {

    // method to read json file and return json object
    public static JsonObject loadJsonFile(String filePath) {
        try (InputStream input = JsonUtil.class.getClassLoader().getResourceAsStream(filePath)) {

            if (input == null) {
                throw new FileNotFoundException("Given file is not available: " + filePath);
            }

            try (InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
                JsonElement json = JsonParser.parseReader(reader);

                if (json == null || !json.isJsonObject()) {
                    throw new IOException("JSON file must contain a JSON object: " + filePath);
                }
                return json.getAsJsonObject();
            }

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load JSON file: " + filePath, e);
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("Invalid JSON in file: " + filePath, e);
        }
    }

    // method to read json file and return json array
    public static JsonArray jsonArray(String filePath) {
        JsonObject jsonObject = loadJsonFile(filePath);
        return jsonObject.getAsJsonArray();
    }

    public static JsonObject readJson(String filePath) {
        return loadJsonFile(filePath);
    }

    // method to update the values in json object
    public static JsonObject updateJson(JsonObject obj, String key, String value) {
        obj.addProperty(key, value);
        return obj;
    }

}
