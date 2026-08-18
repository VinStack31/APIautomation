package utils;

import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;

public class Jsonreader {

    // Method to get a value from JSON using the key
    public static String getTestData(String key) throws IOException, ParseException {
        return (String) getJsonData().get(key);
    }

    // Method to read JSON file and return JSONObject
    public static JSONObject getJsonData() throws IOException, ParseException {

        // Path of Testdata.json
        File file = new File("resources/TestData/Testdata.json");

        // Convert JSON file to String
        String json = FileUtils.readFileToString(file, "UTF-8");

        // Parse String to JSONObject
        JSONParser parser = new JSONParser();
        JSONObject jsonObject = (JSONObject) parser.parse(json);

        return jsonObject;
    }
}