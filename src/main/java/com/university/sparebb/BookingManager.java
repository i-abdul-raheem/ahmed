package com.university.sparebb;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Singleton coordinating bookings to prevent double-booking.
 */
public final class BookingManager {
  private static final BookingManager INSTANCE = new BookingManager();

  private final Map<String, Accommodation> inventory = new HashMap<>();
  private final Map<String, User> users = new HashMap<>();
  private BookingPersistence persistence;

  private BookingManager() {}

  public static BookingManager instance() {
    return INSTANCE;
  }

  public void registerAccommodation(Accommodation accommodation) {
    inventory.put(accommodation.id(), accommodation);
  }

  public void registerUser(User user) {
    users.put(user.id(), user);
  }

  public void setPersistence(BookingPersistence persistence) {
    this.persistence = persistence;
    restoreBookings();
  }

  public List<Accommodation> allInventory() {
    return new ArrayList<>(inventory.values());
  }

  public List<User> allUsers() {
    return new ArrayList<>(users.values());
  }

  public List<Accommodation> availableInventory() {
    return inventory.values().stream()
        .filter(Accommodation::isAvailable)
        .sorted(Comparator.comparing(Accommodation::title))
        .collect(Collectors.toList());
  }

  public Optional<Accommodation> findAccommodation(String id) {
    return Optional.ofNullable(inventory.get(id));
  }

  public Optional<User> findUser(String id) {
    return Optional.ofNullable(users.get(id));
  }

  public BookingResult book(String accommodationId, String userId) {
    Accommodation accommodation = inventory.get(accommodationId);
    User user = users.get(userId);
    if (accommodation == null || user == null) {
      return BookingResult.failure("Unknown accommodation or user");
    }
    synchronized (accommodation) {
      boolean booked = accommodation.book(user);
      if (!booked) {
        return BookingResult.failure(accommodation.title() + " is already booked.");
      }
      persistBookings();
      return BookingResult.success("Booked " + accommodation.title() + " for " + user.name());
    }
  }

  public BookingResult release(String accommodationId, String userId) {
    Accommodation accommodation = inventory.get(accommodationId);
    User user = users.get(userId);
    if (accommodation == null || user == null) {
      return BookingResult.failure("Unknown accommodation or user");
    }
    synchronized (accommodation) {
      boolean released = accommodation.release(user);
      if (!released) {
        return BookingResult.failure("Cannot release: " + accommodation.bookedStatus());
      }
      persistBookings();
      return BookingResult.success("Released " + accommodation.title() + " for " + user.name());
    }
  }

  public String printableAvailability() {
    return availableInventory().stream()
        .map(accommodation -> "- " + accommodation.title() + " (" + accommodation.type() + ")")
        .collect(Collectors.joining("\n"));
  }

  public String statistics() {
    long available = inventory.values().stream().filter(Accommodation::isAvailable).count();
    int total = inventory.size();
    int totalPoints =
        users.values().stream().map(User::loyaltyPoints).reduce(0, Integer::sum);
    return "Inventory: "
        + available
        + " / "
        + total
        + " available | Loyalty points awarded: "
        + totalPoints;
  }

  private void persistBookings() {
    if (persistence == null) {
      return;
    }
    Map<String, String> snapshot = new HashMap<>();
    inventory.values().stream()
        .filter(accommodation -> !accommodation.isAvailable())
        .forEach(
            accommodation -> {
              User bookedUser = accommodation.bookedByUser();
              if (bookedUser != null) {
                snapshot.put(accommodation.id(), bookedUser.id());
              }
            });
    persistence.save(snapshot);
  }

  private void restoreBookings() {
    if (persistence == null) {
      return;
    }
    Map<String, String> saved = persistence.load();
    saved.forEach(
        (accId, userId) -> {
          Accommodation accommodation = inventory.get(accId);
          User user = users.get(userId);
          if (accommodation != null && user != null && accommodation.isAvailable()) {
            accommodation.restoreBooking(user);
          }
        });
  }

  /**
   * Lightweight outcome type for booking actions.
   */
  public static final class BookingResult {
    private final boolean success;
    private final String message;

    private BookingResult(boolean success, String message) {
      this.success = success;
      this.message = Objects.requireNonNull(message, "message");
    }

    public static BookingResult success(String message) {
      return new BookingResult(true, message);
    }

    public static BookingResult failure(String message) {
      return new BookingResult(false, message);
    }

    public boolean success() {
      return success;
    }

    public String message() {
      return message;
    }

    @Override
    public String toString() {
      return (success ? "Success: " : "Failure: ") + message;
    }
  }
}
