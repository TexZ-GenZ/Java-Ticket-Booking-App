package ticketBooking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticketBooking.entities.Ticket;
import ticketBooking.entities.Train;


public class TicketService {
    private List<Ticket> tickets;

    private static final String TICKETS_PATH = "app/src/main/java/ticketBooking/localDb/tickets.json";

    private ObjectMapper objectMapper = new ObjectMapper();

    public TicketService() throws IOException {
        loadTickets();
    }

    private void loadTickets() throws IOException {
        File ticketsFile = new File(TICKETS_PATH);
        tickets = objectMapper.readValue(ticketsFile, new TypeReference<List<Ticket>>() {});
    }

    public Ticket createTicket(String userId, Train trainSelectedForBooking , int seatNumber) {
        Ticket newTicket = new Ticket(
            UUID.randomUUID().toString(),
            userId,
            trainSelectedForBooking.getStations().get(0),
            trainSelectedForBooking.getStations().get(trainSelectedForBooking.getStations().size() - 1),
            java.time.LocalDate.now().toString(),
            trainSelectedForBooking,
            seatNumber
        );
        tickets.add(newTicket);
        try {
            saveTicketsToFile();
            return newTicket;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void saveTicketsToFile() throws IOException {
        File ticketsFile = new File(TICKETS_PATH);
        objectMapper.writeValue(ticketsFile, tickets);
    }

    public Boolean cancelTicket(String ticketId) throws IOException {
        Optional<Ticket> ticketToCancel = tickets.stream().filter(ticket -> ticket.getTicketId().equals(ticketId)).findFirst();
        if (ticketToCancel.isEmpty() || Boolean.TRUE.equals(ticketToCancel.get().getIsCancelled())) {
            return Boolean.FALSE;
        }
        Ticket ticket = ticketToCancel.get();
        ticket.setIsCancelled(true);
        try {
            saveTicketsToFile();
            return Boolean.TRUE;
        } catch (IOException e) {
            ticket.setIsCancelled(false);
            throw e;
        }
    }

}
