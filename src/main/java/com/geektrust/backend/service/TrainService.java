package com.geektrust.backend.service;

import com.geektrust.backend.model.Train;
import com.geektrust.backend.util.Constants;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TrainService {

    private static final int MIN_VALID_DISTANCE = 1200;
    private static final int ENGINE_COUNT = 2;


    

    public List<String> getArrivalTrain(Train train) {
        List<String> bogies = train.getBogies();
        List<String> result = new ArrayList<>();
        for (int i = 1; i < bogies.size(); i++) {
            String station = bogies.get(i).toUpperCase();
            if (Constants.STATION_DISTANCE_MAP.containsKey(station)) {
                int distance = Constants.STATION_DISTANCE_MAP.get(station);
                if (station.equals("HYB") || distance > MIN_VALID_DISTANCE)
 {
                    result.add(station);
                }
            }
        }
        result.add(0, "ENGINE");
        return result;
    }
    

    public String getDepartureStatus(List<String> arrivalA, List<String> arrivalB) {
        List<String> departure = new ArrayList<>();
        departure.add("ENGINE");
        departure.add("ENGINE");
    
        List<String> bogies = new ArrayList<>();
    
        for (int i = 1; i < arrivalA.size(); i++) {
            String station = arrivalA.get(i);
            if (!station.equals("HYB")) {
                bogies.add(station);
            }
        }
    
        for (int i = 1; i < arrivalB.size(); i++) {
            String station = arrivalB.get(i);
            if (!station.equals("HYB")) {
                bogies.add(station);
            }
        }
    
        bogies.sort(Comparator.comparingInt(station -> -Constants.STATION_DISTANCE_MAP.get(station)));
        departure.addAll(bogies);
    
        if (departure.size() <= ENGINE_COUNT) {
            return "DEPARTURE TRAIN_AB JOURNEY_ENDED";
        } else {
            return "DEPARTURE TRAIN_AB " + String.join(" ", departure);
        }
    }
    

}
