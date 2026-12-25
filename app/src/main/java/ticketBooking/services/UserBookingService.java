package ticketBooking.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticketBooking.entities.Ticket;
import ticketBooking.entities.Train;
import ticketBooking.entities.User;
import ticketBooking.util.UserServiceUtil;

public class UserBookingService {

    private List<User> userList;

    private User loggedInUser;

    private static final String USERS_PATH = "../localDb/users.json";

    private ObjectMapper objectMapper = new ObjectMapper();

    private final TrainService trainService;

    private final TicketService ticketService;

    public UserBookingService() throws IOException {
        loadUsers();
        trainService = new TrainService();
        ticketService = new TicketService();
    }

    public void loadUsers() throws IOException {
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
    }

    public Boolean loginUser(User user) {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName())
                    && UserServiceUtil.checkPassword(user.getPassword(), user1.getPassword());
        }).findFirst();

        if (foundUser.isPresent()) {
            loggedInUser = foundUser.get();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Boolean signUp(User user1) {
        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch (IOException e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    public Boolean logoutUser() {
        if (loggedInUser != null) {
            loggedInUser = null;
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private void saveUserListToFile() throws IOException {
        File users = new File(USERS_PATH);
        objectMapper.writeValue(users, userList);
    }

    public void fetchBooking() {
        loggedInUser.printTickets();
    }

    public Boolean cancelBooking(String ticketId) {
        List<Ticket> tickets = loggedInUser.getTicketsBooked();
        Optional<Ticket> ticketToCancel = tickets.stream().filter(ticket -> ticket.getTicketId().equals(ticketId))
                .findFirst();
        if (ticketToCancel.isPresent()) {
            try {
                Ticket ticket = ticketToCancel.get();
                if (!ticketService.cancelTicket(ticketId)) {
                    return Boolean.FALSE;
                }
                int[] seatPosition = UserServiceUtil.getSeatPosition(ticket.getSeatNumber());
                if (!trainService.clearSeat(ticket.getTrain().getTrainId(), seatPosition[0], seatPosition[1])) {
                    return Boolean.FALSE;
                }
                tickets.remove(ticket);
                saveUserListToFile();
                return Boolean.TRUE;
            } catch (IOException e) {
                e.printStackTrace();
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    public List<Train> getTrains(String source, String destination) {
        try {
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
        try {
            Boolean bookingStatus = trainService.bookTrainSeat(trainSelectedForBooking, row, seat);
            if (bookingStatus) {
                Ticket newTicket = ticketService.createTicket(
                        loggedInUser.getUserId(), trainSelectedForBooking,
                        UserServiceUtil.getSelectedSeatNumber(row, seat));
                if (newTicket != null) {
                    loggedInUser.getTicketsBooked().add(newTicket);
                    saveUserListToFile();
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (Exception e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    public List<Ticket> bookingHistory() {
        return loggedInUser.getTicketsBooked();
    }

    public void showBookingHistory() {
        List<Ticket> tickets = loggedInUser.getTicketsBooked();
        int index = 1;
        if (tickets.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Ticket ticket : tickets) {
                System.out.println(index++ + ". " + ticket.getTicketInfo());
            }
        }
    }

}
