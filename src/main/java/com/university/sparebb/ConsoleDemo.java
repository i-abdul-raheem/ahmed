package com.university.sparebb;

import com.university.sparebb.provider.InMemoryDataProvider;
import com.university.sparebb.storage.FileBookingPersistence;
import java.nio.file.Path;
import java.util.ServiceLoader;

/**
 * Console runner used to demonstrate sprint 1/2 requirements without user input.
 */
public final class ConsoleDemo {
  private ConsoleDemo() {}

  public static void main(String[] args) {
    BookingManager manager = BookingManager.instance();
    loadData(manager);
    printInventory(manager);
    performBookings(manager);
    printAvailability(manager);
  }

  private static void loadData(BookingManager manager) {
    DataProvider provider =
        ServiceLoader.load(DataProvider.class).findFirst().orElse(new InMemoryDataProvider());
    provider.users().forEach(manager::registerUser);
    provider.accommodations().forEach(manager::registerAccommodation);
    manager.setPersistence(
        new FileBookingPersistence(
            Path.of(System.getProperty("user.home"), ".sparebb", "bookings.txt")));
  }

  private static void printInventory(BookingManager manager) {
    System.out.println("=== SpareBB inventory ===");
    manager.allInventory().forEach(accommodation -> System.out.println(accommodation.listing()));
  }

  private static void performBookings(BookingManager manager) {
    System.out.println("\n--- Booking attempts ---");
    System.out.println(manager.book("acc-flat-1", "u-alex"));
    System.out.println(manager.book("acc-flat-1", "u-berry")); // should fail as unavailable
    System.out.println(manager.book("acc-villa-1", "u-berry"));
    System.out.println(manager.release("acc-flat-1", "u-alex"));
    System.out.println(manager.book("acc-flat-1", "u-berry"));
  }

  private static void printAvailability(BookingManager manager) {
    System.out.println("\n--- Availability ---");
    System.out.println(manager.printableAvailability());
    System.out.println(manager.statistics());
  }
}
