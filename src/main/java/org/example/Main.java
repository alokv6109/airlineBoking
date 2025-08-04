package org.example;


import controller.FlightControler;
import entities.Flight;
import entities.FlightSearchConditionDto;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

        FlightControler flightControler = new FlightControler();
        flightControler.init();
        FlightSearchConditionDto flightSearchConditionDto = new FlightSearchConditionDto();
        flightSearchConditionDto.startPoint = "Mumbai";
        flightSearchConditionDto.endPoint = "bloree";
        flightSearchConditionDto.companyName ="Air India";


        List<Flight> flights = flightControler.searchFlightDetails(flightSearchConditionDto);

        for(Flight flight : flights){
            System.out.println(flight.id);
        }

        /*


        Design a low-level architecture for an Airline Management System that
        supports flight scheduling, seat booking, passenger management, and real-time availability tracking.

        Your design should consider:
        Multiple airlines operating under the platform
        flight : Flight routes, timing, and fare details
        User : Passenger profiles and historical data
        Booking : Booking lifecycle (create, update, cancel, refund)
           // concurrency :
        Evaluation Focus Areas: Object-oriented design, Data modeling, API contracts, Extensibility
         */
    }
}