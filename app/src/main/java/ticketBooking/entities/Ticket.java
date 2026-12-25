package ticketBooking.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Ticket {
    private String ticketId;

    private String userId;

    private String source;

    private String destination;

    private String dateOfTravel;

    private Train train;

    private Boolean isCancelled;

    private Integer seatNumber;

    public Ticket() {
    }

    public Ticket(String ticketId, String userId, String source, String destination, String dateOfTravel, Train train, Integer seatNumber) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.dateOfTravel = dateOfTravel;
        this.train = train;
        this.isCancelled = false;
        this.seatNumber = seatNumber;
    }

    @JsonIgnore
    public String getTicketInfo() {
        return "Ticket ID: " + ticketId + ", User ID: " + userId + ", Source: " + source + ", Destination: " + destination
                + ", Date of Travel: " + dateOfTravel + ", Train No: " + train.getTrainNo() + ", Seat Number: " + seatNumber
                + ", Status: " + (isCancelled ? "Cancelled" : "Active");
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDateOfTravel() {
        return dateOfTravel;
    }

    public void setDateOfTravel(String dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public Boolean getIsCancelled() {
        return isCancelled;
    }

    public void setIsCancelled(Boolean isCancelled) {
        this.isCancelled = isCancelled;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

}
