package ticketBooking.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticketBooking.entities.Ticket;
import ticketBooking.entities.Train;
import ticketBooking.entities.User;
import ticketBooking.util.UserServiceUtil;

public class UserBookingService {
    
    private List<User> userList ;

    private User loggedInUser ;

    private static final String USERS_PATH = "../localDb/users.json" ;

    private ObjectMapper objectMapper = new ObjectMapper();

    private final TrainService trainService;

    public UserBookingService() throws IOException{
        loadUsers();
        trainService = new TrainService();
    }

    public void loadUsers() throws IOException{
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference <List<User>>() {});
    }

    public Boolean loginUser(User user){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword() , user1.getPassword());
        }).findFirst();

        if (foundUser.isPresent()){
            loggedInUser = foundUser.get();
            return Boolean.TRUE ;
        }
        return Boolean.FALSE ;
    }

    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE ;
        } catch (IOException e) {
            e.printStackTrace();
            return Boolean.FALSE ;
        }
    }

    private void saveUserListToFile() throws IOException {
        File users = new File(USERS_PATH);
        objectMapper.writeValue(users, userList);
    }

    public void fetchBooking(){
        loggedInUser.printTickets();
    }    

    public Boolean cancelBooking(String ticketId){
        List<Ticket> tickets = loggedInUser.getTicketsBooked();
        Optional<Ticket> ticketToCancel = tickets.stream().filter(ticket -> ticket.getTicketId().equals(ticketId)).findFirst();
        if(ticketToCancel.isPresent()){
            tickets.remove(ticketToCancel.get());
            try{
                saveUserListToFile();
                return Boolean.TRUE ;
            } catch (IOException e) {
                e.printStackTrace();
                return Boolean.FALSE ;
            }
        }
        return Boolean.FALSE ;
    }

    public List<Train> getTrains(String source, String destination){
        try{
            return trainService.searchTrains(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<List<Integer>> fetchSeats(Train trainSelectedForBooking) {
        return trainSelectedForBooking.getSeats();
    }

    public Boolean bookSeat(Train trainSelectedForBooking, int row, int seat) {
        try{
            Boolean bookingStatus = trainService.bookTrainSeat(trainSelectedForBooking, row, seat);
            if (bookingStatus) {
                Ticket newTicket = new Ticket(
                    UUID.randomUUID().toString(),
                    loggedInUser.getUserId(),
                    trainSelectedForBooking.getStations().get(0),
                    trainSelectedForBooking.getStations().get(trainSelectedForBooking.getStations().size() - 1),
                    java.time.LocalDate.now().toString(),
                    trainSelectedForBooking
                );
                loggedInUser.getTicketsBooked().add(newTicket);
                saveUserListToFile();
            }
            return bookingStatus;
        }
        catch (Exception e) {
            e.printStackTrace();
            return Boolean.FALSE ;
        }        
    }

}
