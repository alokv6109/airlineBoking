package entities;

public class Seat {

    int id;

    String seatCode;

//    SeatStatus seatStatus; // BOKED , AVAILABle, NOT SERVICEABLE

//    @ManyToOne
    Flight flight; // int flightId;

    Passenger passenger; //int passengerId

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
}
