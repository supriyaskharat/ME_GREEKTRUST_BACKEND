package com.geektrust.backend.model;

import java.util.Arrays;
import java.util.List;

public class Train {

    private final List<String> bogies;

    public Train(String inputLine) {
        String[] parts = inputLine.trim().split("\\s+");
        this.bogies = Arrays.asList(Arrays.copyOfRange(parts, 1, parts.length)); 
    }
    

    public List<String> getBogies() {
        return bogies;
    }
    
}
