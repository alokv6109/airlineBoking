package entities;

import java.util.List;

public class Booking {

    int id;

    Flight flight; // int flightId

    User bookingPerson; //int userId

    List<Passenger> passengers; //ignored

//    BookingStatus bookingStatus; // created , paid, cancelled, refunc,

    List<Seat> seatList;

//    Seat seat;

    double finalAmount;

    String transactionId;

}
