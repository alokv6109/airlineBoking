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
}
