package entities;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Flight {

    public int id;

    public String startingPoint; //location object can be user further

    public String destinationPoint; //location object can be user further

    double fare;

    LocalDateTime startTime;

    public CompanyDetails companyDetails; //int companyDetailsId

    Duration timeTaken;

//    onr to many
    List<Seat> seatList;

    public <E> Flight(int i, String start, String end, int f, CompanyDetails indigo, List<Seat> es) {
        this.id = i;
        this.startingPoint = start;
        this.destinationPoint = end;
        this.fare = f;
        this.companyDetails = indigo;
        this.seatList = es;
    }

//    boolean flightBooked;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStartingPoint() {
        return startingPoint;
    }

    public void setStartingPoint(String startingPoint) {
        this.startingPoint = startingPoint;
    }

    public String getDestinationPoint() {
        return destinationPoint;
    }

    public void setDestinationPoint(String destinationPoint) {
        this.destinationPoint = destinationPoint;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public CompanyDetails getCompanyDetails() {
        return companyDetails;
    }

    public void setCompanyDetails(CompanyDetails companyDetails) {
        this.companyDetails = companyDetails;
    }

    public Duration getTimeTaken() {
        return timeTaken;
    }

    public void setTimeTaken(Duration timeTaken) {
        this.timeTaken = timeTaken;
    }

    public List<Seat> getSeatList() {
        return seatList;
    }

    public void setSeatList(List<Seat> seatList) {
        this.seatList = seatList;
    }
}
