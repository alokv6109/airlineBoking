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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public User getBookingPerson() {
        return bookingPerson;
    }

    public void setBookingPerson(User bookingPerson) {
        this.bookingPerson = bookingPerson;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }

    public List<Seat> getSeatList() {
        return seatList;
    }

    public void setSeatList(List<Seat> seatList) {
        this.seatList = seatList;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}
