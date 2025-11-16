package com.university.sparebb.provider;

import com.university.sparebb.Accommodation;
import com.university.sparebb.DataProvider;
import com.university.sparebb.Facility;
import com.university.sparebb.Flat;
import com.university.sparebb.HotelRoom;
import com.university.sparebb.User;
import com.university.sparebb.Villa;
import java.util.Arrays;
import java.util.List;

/**
 * Minimal in-memory provider for smoke testing and local runs.
 * Replace in production with a database-backed implementation.
 */
public final class InMemoryDataProvider implements DataProvider {

  @Override
  public List<User> users() {
    return List.of(
        new User("u-alex", "Alex Johnson", 30),
        new User("u-berry", "Beatrice Kim", 50),
        new User("u-cam", "Cam Singh", 10));
  }

  @Override
  public List<Accommodation> accommodations() {
    Facility wifi = new Facility("Wi-Fi", "Fast fibre internet", true);
    Facility kitchen = new Facility("Kitchen", "Fully equipped", false);
    Facility washer = new Facility("Washing machine", "In-unit laundry", false);
    Facility parking = new Facility("Parking", "Underground secure parking", true);
    Facility concierge = new Facility("Concierge", "24/7 front desk support", true);

    Accommodation flat =
        new Flat(
            "acc-flat-1",
            "Canalside Loft",
            2,
            120.00,
            Arrays.asList(wifi, kitchen, washer, parking),
            5,
            true,
            "Central Waterfront");

    Accommodation hotelRoom =
        new HotelRoom(
            "acc-hotel-1",
            "City Hotel Deluxe",
            2,
            160.00,
            Arrays.asList(wifi, concierge),
            "Queen",
            true,
            4);

    Accommodation villa =
        new Villa(
            "acc-villa-1",
            "Sunset Ridge Villa",
            6,
            350.00,
            Arrays.asList(wifi, kitchen, parking),
            3,
            true,
            "Ocean and mountains");

    return List.of(flat, hotelRoom, villa);
  }
}
