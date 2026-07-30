package utils;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/**
 * Utility class responsible for reading test data from a JSON file.
 * Used to implement Data-Driven Testing across the framework.
 */
public class DataDriven {

    private static final String JSON_FILE_PATH = "src/test/resources/testData.json";

    /**
     * Reads the JSON file located at src/test/resources/testData.json
     * and returns its contents as a JSONObject.
     *
     * @return JSONObject containing all test data.
     */
    public static JSONObject jsonReader() {
        JSONObject jsonObject = null;
        try (InputStream inputStream = new FileInputStream(JSON_FILE_PATH)) {
            JSONTokener tokener = new JSONTokener(inputStream);
            jsonObject = new JSONObject(tokener);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("testData.json not found at path: " + JSON_FILE_PATH, e);
        } catch (Exception e) {
            throw new RuntimeException("Error reading testData.json", e);
        }
        return jsonObject;
    }

    /**
     * Convenience method to fetch a specific JSONObject entry (e.g. "validLogin")
     * from the root JSON object.
     */
    public static JSONObject getData(String key) {
        return jsonReader().getJSONObject(key);
    }

    /**
     * Convenience method to fetch a JSONArray entry from the root JSON object,
     * useful if you want to run the same test with multiple data sets.
     */
    public static JSONArray getDataArray(String key) {
        return jsonReader().getJSONArray(key);
    }
}
