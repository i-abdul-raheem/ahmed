package com.university.sparebb;

import java.util.Objects;

/**
 * Represents a person interacting with the platform.
 */
public final class User {
  private final String id;
  private final String name;
  private int loyaltyPoints;
  private int bookingsMade;

  public User(String id, String name, int loyaltyPoints) {
    this.id = Objects.requireNonNull(id, "id");
    this.name = Objects.requireNonNull(name, "name");
    this.loyaltyPoints = loyaltyPoints;
  }

  public String id() {
    return id;
  }

  public String name() {
    return name;
  }

  public int loyaltyPoints() {
    return loyaltyPoints;
  }

  public int bookingsMade() {
    return bookingsMade;
  }

  public void addPoints(int points) {
    loyaltyPoints += points;
  }

  void incrementBookings() {
    bookingsMade += 1;
    addPoints(10);
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof User)) {
      return false;
    }
    User user = (User) other;
    return id.equals(user.id);
  }

  @Override
  public int hashCode() {
    return id.hashCode();
  }

  @Override
  public String toString() {
    return name + " (loyalty: " + loyaltyPoints + ")";
  }
}
