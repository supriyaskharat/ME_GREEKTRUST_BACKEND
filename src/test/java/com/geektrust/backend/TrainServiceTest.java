package com.geektrust.backend;

import java.util.List;
import com.geektrust.backend.model.Train;
import com.geektrust.backend.service.TrainService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("TrainService Unit Tests")
class TrainServiceTest {

    private final TrainService service = new TrainService();

    @Test
    @DisplayName("Get valid bogies after HYB from a Train")
    void testGetArrivalTrain() {
        Train train = new Train("TRAIN_A ENGINE GHY NDL HYB SLG");
        List<String> result = service.getArrivalTrain(train);

        List<String> expected = List.of("ENGINE", "GHY", "NDL", "HYB");
        Assertions.assertEquals(expected, result);
    }

    @Test
    @DisplayName("Get departure status combining 2 trains with valid bogies")
    void testGetDepartureStatus() {
        List<String> arrivalA = List.of("ENGINE", "HYB", "BPL", "AGA");
        List<String> arrivalB = List.of("ENGINE", "HYB", "NJP", "PTA");
        String result = service.getDepartureStatus(arrivalA, arrivalB);

        String expected = "DEPARTURE TRAIN_AB ENGINE ENGINE NJP PTA AGA BPL";
        Assertions.assertEquals(expected, result);
    }
}

