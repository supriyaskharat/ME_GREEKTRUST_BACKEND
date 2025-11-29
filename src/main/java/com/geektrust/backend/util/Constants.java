package com.geektrust.backend.util;

import java.util.HashMap;
import java.util.Map;

public class Constants {

    public static final Map<String, Integer> STATION_DISTANCE_MAP = new HashMap<>();

    static {
        STATION_DISTANCE_MAP.put("ENGINE", Integer.MAX_VALUE);
        STATION_DISTANCE_MAP.put("HYB", 1200);
        STATION_DISTANCE_MAP.put("NGP", 1600);
        STATION_DISTANCE_MAP.put("ITJ", 1900);
        STATION_DISTANCE_MAP.put("BPL", 2000);
        STATION_DISTANCE_MAP.put("AGA", 2500);
        STATION_DISTANCE_MAP.put("NDL", 2700);
        STATION_DISTANCE_MAP.put("PTA", 3800);
        STATION_DISTANCE_MAP.put("NJP", 4200);
        STATION_DISTANCE_MAP.put("GHY", 4700);
    }
    
}
