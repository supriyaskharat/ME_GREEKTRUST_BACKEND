package com.geektrust.backend;

import com.geektrust.backend.model.Train;
import com.geektrust.backend.service.TrainService;


import java.io.*;
import java.util.*;

public class App {

	public static void main(String[] args) throws IOException{


		
        if (args.length == 0) {
            System.out.println("Provide input file path as argument");
            return;
        }

        File file = new File(args[0]);
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String trainAInput = reader.readLine().trim();
        String trainBInput = reader.readLine().trim();
        reader.close();

        TrainService service = new TrainService();

        Train trainA = new Train(trainAInput);
        Train trainB = new Train(trainBInput);

        List<String> arrivalA = service.getArrivalTrain(trainA);
        List<String> arrivalB = service.getArrivalTrain(trainB);

        System.out.println("ARRIVAL TRAIN_A " + String.join(" ", arrivalA));
        System.out.println("ARRIVAL TRAIN_B " + String.join(" ", arrivalB));

        String departureStatus = service.getDepartureStatus(arrivalA, arrivalB);
        System.out.println(departureStatus);

    }
    }

    	 



