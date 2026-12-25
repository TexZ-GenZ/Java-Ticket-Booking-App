package ticketBooking.util;

import org.mindrot.jbcrypt.BCrypt;

import ticketBooking.entities.Train;

public class UserServiceUtil {
    
    public static String hashPassword(String password){
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public static boolean checkPassword(String password, String hashedPassword){
        return BCrypt.checkpw(password, hashedPassword);
    }

    public static int getSelectedSeatNumber(int row, int seat) {
        return (row) * Train.SEATS_PER_ROW + seat + 1; 
    }

    public static int[] getSeatPosition(int seatNumber) {
        int row = (seatNumber - 1) / Train.SEATS_PER_ROW;
        int seat = (seatNumber - 1) % Train.SEATS_PER_ROW;
        return new int[]{row, seat};
    }
}
