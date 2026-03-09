package com.example.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory: caches and reuses MarkerStyle instances by a composite key.
 * At most 96 unique styles exist (3 shapes * 4 colors * 4 sizes * 2 fill options).
 */
public class MarkerStyleFactory {

    private final Map<String, MarkerStyle> cache = new HashMap<>();

    public MarkerStyle get(String shape, String color, int size, boolean filled) {
        String key = shape + "|" + color + "|" + size + "|" + (filled ? "F" : "O");

        if (!cache.containsKey(key)) {
            cache.put(key, new MarkerStyle(shape, color, size, filled));
        }
        return cache.get(key);
    }

    public int cacheSize() {
        return cache.size();
    }
}
