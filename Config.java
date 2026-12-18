package pl.minimalclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("minimalclient.json");

    public static boolean fastPlaceEnabled = false;
    public static int fastPlaceDelay = 4;
    public static String imageUrl = "";
    public static int imageWidth = 2;
    public static int imageHeight = 2;

    private Config() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            Data data = GSON.fromJson(Files.readString(FILE), Data.class);
            if (data == null) return;
            fastPlaceEnabled = data.fastPlaceEnabled;
            fastPlaceDelay = Math.max(1, Math.min(20, data.fastPlaceDelay));
            imageUrl = data.imageUrl == null ? "" : data.imageUrl;
            imageWidth = Math.max(1, Math.min(8, data.imageWidth));
            imageHeight = Math.max(1, Math.min(8, data.imageHeight));
        } catch (Exception ignored) {
            // A broken config is ignored; defaults remain usable.
        }
    }

    public static void save() {
        Data data = new Data();
        data.fastPlaceEnabled = fastPlaceEnabled;
        data.fastPlaceDelay = fastPlaceDelay;
        data.imageUrl = imageUrl;
        data.imageWidth = imageWidth;
        data.imageHeight = imageHeight;
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(data));
        } catch (IOException e) {
            System.err.println("[MinimalClient] Could not save config: " + e.getMessage());
        }
    }

    private static final class Data {
        boolean fastPlaceEnabled;
        int fastPlaceDelay = 4;
        String imageUrl = "";
        int imageWidth = 2;
        int imageHeight = 2;
    }
}
