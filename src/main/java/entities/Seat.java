package entities;

public class Seat {

    int id;

    String seatCode;

//    SeatStatus seatStatus; // BOKED , AVAILABle, NOT SERVICEABLE

//    @ManyToOne
    Flight flight; // int flightId;

    Passenger passenger; //int passengerId


}
