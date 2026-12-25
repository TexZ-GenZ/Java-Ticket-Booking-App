package ticketBooking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticketBooking.entities.Ticket;
import ticketBooking.entities.User;
import ticketBooking.util.UserServiceUtil;

public class UserBookingService {
    
    private User user ; 

    private List<User> userList ;

    private static final String USERS_PATH = "../localDb/users.json" ;

    private ObjectMapper objectMapper = new ObjectMapper();

    public UserBookingService(User user) throws IOException{
        this.user = user ; 
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference <List<User>>() {});
    }

    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword() , user1.getPassword());
        }).findFirst();
        return foundUser.isPresent();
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
        user.printTickets();
    }    

    public Boolean cancelBooking(String ticketId){
        List<Ticket> tickets = user.getTicketsBooked();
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

}
