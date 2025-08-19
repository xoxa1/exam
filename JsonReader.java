package util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import model.VideoGame;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class JsonReader {
    public static List<VideoGame> loadGames(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            Gson gson = new Gson();
            JsonObject obj = gson.fromJson(reader, JsonObject.class);

            Type listType = new TypeToken<List<VideoGame>>() {}.getType();
            return gson.fromJson(obj.get("SalesData"), listType);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
