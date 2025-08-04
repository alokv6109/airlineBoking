package entities;

import java.util.List;

public class User {

    int id;
    String email;
    String name;

    // one tom amny
    List<Booking> bookingList; // column is ignored

    String phoneNumber;
}
