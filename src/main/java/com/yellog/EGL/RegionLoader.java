package com.yellog.EGL;

import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.yellog.point.point2.Point2I;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class RegionLoader {

    public static Map<String, Texture.Region> load(File file) throws FileNotFoundException {
        return load(file, new HashMap<>());
    }

    public static Map<String, Texture.Region> load(File file, Map<String, Texture.Region> regions) throws FileNotFoundException {
        Map<String, LinkedTreeMap<String, LinkedTreeMap<String, Double>>> sourseMap = new Gson().fromJson(new FileReader(file), regions.getClass());
        for (String key : sourseMap.keySet()) {
            LinkedTreeMap<String, LinkedTreeMap<String, Double>> map = sourseMap.get(key);
            regions.put(key, new Texture.Region(
                    putMapToPoint(map, "drawPosition"),
                    putMapToPoint(map, "texturePosition"),
                    putMapToPoint(map, "size"),
                    getInt(map, "angel")
            ));
        }
        return regions;
    }

    private static Point2I putMapToPoint(LinkedTreeMap<String, LinkedTreeMap<String, Double>> map, String key) {
        return putMapToPoint(map.get(key));
    }

    private static Point2I putMapToPoint(LinkedTreeMap<String, Double> map) {
        return new Point2I(getInt(map, "x"), getInt(map, "y"));
    }

    private static int getInt(LinkedTreeMap<String, ?> map, String key) {
        return getInt((Double) map.get(key));
    }

    private static int getInt(Double d) {
        return d.intValue();
    }

    public static void save(File file, Map<String, Texture.Region> regions) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(new Gson().toJson(regions));
            bw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
