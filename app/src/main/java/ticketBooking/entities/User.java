package ticketBooking.entities;

import java.util.List;

public class User {
    private String name;

    private String password;

    private String hashedPassword;

    private List<Ticket> ticketsBooked;

    private String userId;

    public User(String name, String password, String hashedPassword, List<Ticket> ticketsBooked, String userId) {
        this.name = name;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.ticketsBooked = ticketsBooked;
        this.userId = userId;
    }

    public User() {
    }

    public String getName() {
        return this.name;
    }

    public String getPassword() {
        return this.password;
    }

    public String getHashedPassword() {
        return this.hashedPassword;
    }

    public void printTickets() {
        for (int i = 0; i < ticketsBooked.size(); i++) {
            System.out.println(ticketsBooked.get(i).getTicketInfo());
        }
    }

    public List<Ticket> getTicketsBooked() {
        return this.ticketsBooked;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setName(String name1) {
        this.name = name1;
    }

    public void setPassword(String pass) {
        this.password = pass;
    }

    public void setHashedPassword(String hashedPass) {
        this.hashedPassword = hashedPass;
    }

    public void setTicketsBooked(List<Ticket> tickets) {
        this.ticketsBooked = tickets;
    }

    public void setUserId(String user1Id) {
        this.userId = user1Id;
    }

}
