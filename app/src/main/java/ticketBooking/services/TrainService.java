package ticketBooking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticketBooking.entities.Train;

public class TrainService {

    private List<Train> trainList;
    private static final String TRAINS_PATH = "app/src/main/java/ticketBooking/localDb/trains.json";

    private ObjectMapper objectMapper = new ObjectMapper();

    public TrainService() throws IOException {
        loadTrains();
    }

    private void loadTrains() throws IOException {
        File trains = new File(TRAINS_PATH);
        trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {});
    }
    
    public List<Train> searchTrains(String source, String destination) throws IOException {

        return trainList.stream().filter(train -> validTrain(train, source, destination)).toList();  
    }

    private boolean validTrain(Train train, String source, String destination) {
        List<String> stations = train.getStations();
        int sourceIndex = stations.indexOf(source);
        int destinationIndex = stations.indexOf(destination);
        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex < destinationIndex;
    }

    public Boolean bookTrainSeat(Train trainSelectedForBooking, int row, int seat){
        List<List<Integer>> seats = trainSelectedForBooking.getSeats();
        if (row < 0 || row >= seats.size() || seat < 0 || seat >= seats.get(row).size()) {
            return Boolean.FALSE;
        }
        if (seats.get(row).get(seat) == 1) {
            return Boolean.FALSE; // Seat already booked
        }
        seats.get(row).set(seat, 1); // Mark seat as booked
        trainSelectedForBooking.setSeats(seats);
        try {
            saveTrainListToFile();
            return Boolean.TRUE;
        } catch (IOException e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    private void saveTrainListToFile() throws IOException {
        File trains = new File(TRAINS_PATH);
        objectMapper.writeValue(trains, trainList);
    }

    public Boolean clearSeat(String trainId, int row, int seat) throws IOException {
        Optional<Train> train = trainList.stream()
                .filter(candidate -> candidate.getTrainId().equals(trainId))
                .findFirst()
                ;
        if (train.isEmpty()) {
            return Boolean.FALSE;
        }
        List<List<Integer>> seats = train.get().getSeats();
        if (row < 0 || row >= seats.size() || seat < 0 || seat >= seats.get(row).size()
                || seats.get(row).get(seat) != 1) {
            return Boolean.FALSE;
        }

        seats.get(row).set(seat, 0);
        try {
            saveTrainListToFile();
            return Boolean.TRUE;
        } catch (IOException e) {
            seats.get(row).set(seat, 1);
            throw e;
        }
    }

}
