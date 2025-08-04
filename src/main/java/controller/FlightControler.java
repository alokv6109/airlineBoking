package controller;

import entities.CompanyDetails;
import entities.Flight;
import entities.FlightSearchConditionDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightControler {

    // end pointToSearch

    List<Flight> flights = new ArrayList<>();
    public void init(){
        flights.add(new Flight(1, "Mumbai", "Chd", 3223,  new CompanyDetails(1, "Indigo"), new ArrayList<>()));
        flights.add(new Flight(2, "Mumbai", "Blore", 5000,  new CompanyDetails(1, "Air India"), new ArrayList<>()));
        flights.add(new Flight(3, "Mumbai", "asd", 3223, new CompanyDetails(1, "Indigo"), new ArrayList<>()));
        flights.add(new Flight(4, "Mumbai", "del", 3223,  new CompanyDetails(1, "Indigo"), new ArrayList<>()));
        flights.add(new Flight(5, "Mumbai", "Gujrat", 3223, new CompanyDetails(1, "Indigo"), new ArrayList<>()));
        flights.add(new Flight(6, "Mumbai", "Hyd", 3223,  new CompanyDetails(1, "Indigo"), new ArrayList<>()));

    }

    public List<Flight>  searchFlightDetails(FlightSearchConditionDto flightSearchCondition){
        //validation logic
            List<Flight> response = new ArrayList<>();
            for(Flight flight : flights) {

                if (flightSearchCondition.startPoint != null && flight.startingPoint.equalsIgnoreCase(flightSearchCondition.startPoint)) { //equalsIgnoreCase
                    response.add(flight);
                }
            }
            List<Flight> response1 = new ArrayList<>();
            for(Flight flight : response){
                if(flightSearchCondition.endPoint != null && flight.destinationPoint.equalsIgnoreCase(flightSearchCondition.endPoint)){
                    response1.add(flight);
                }
            }

            List<Flight> response2 = new ArrayList<>();
            for(Flight flight : response1){
                if(flightSearchCondition.companyName != null && flight.companyDetails.companyName.
                        equalsIgnoreCase(flightSearchCondition.companyName)){
                    response2.add(flight);
                }
            }

            return  response2;
            }
    }


