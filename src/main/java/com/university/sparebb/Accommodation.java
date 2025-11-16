package com.university.sparebb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * Base class for any accommodation type. Demonstrates abstraction and encapsulation.
 */
public abstract class Accommodation {
  private final String id;
  private final String title;
  private final int capacity;
  private final double nightlyRate;
  private final List<Facility> facilities;
  private User bookedBy;

  protected Accommodation(
      String id, String title, int capacity, double nightlyRate, List<Facility> facilities) {
    this.id = Objects.requireNonNull(id, "id");
    this.title = Objects.requireNonNull(title, "title");
    this.capacity = capacity;
    this.nightlyRate = nightlyRate;
    this.facilities = new ArrayList<>(Objects.requireNonNull(facilities, "facilities"));
  }

  public abstract String type();

  public String id() {
    return id;
  }

  public String title() {
    return title;
  }

  public int capacity() {
    return capacity;
  }

  public double nightlyRate() {
    return nightlyRate;
  }

  public List<Facility> facilities() {
    return Collections.unmodifiableList(facilities);
  }

  public synchronized boolean isAvailable() {
    return bookedBy == null;
  }

  public synchronized boolean book(User user) {
    if (!isAvailable()) {
      return false;
    }
    bookedBy = user;
    user.incrementBookings();
    return true;
  }

  public synchronized boolean release(User actor) {
    if (bookedBy == null || !bookedBy.equals(actor)) {
      return false;
    }
    bookedBy = null;
    return true;
  }

  synchronized void restoreBooking(User user) {
    bookedBy = user;
  }

  public synchronized String bookedStatus() {
    if (bookedBy == null) {
      return "Available";
    }
    return "Booked by " + bookedBy.name();
  }

  synchronized User bookedByUser() {
    return bookedBy;
  }

  public String listing() {
    StringJoiner joiner = new StringJoiner("\n  ", title + " [" + type() + "]\n  ", "");
    joiner.add("ID: " + id);
    joiner.add("Capacity: " + capacity + " guests");
    joiner.add(String.format("Rate: £%.2f per night", nightlyRate));
    joiner.add("Status: " + bookedStatus());
    joiner.add("Facilities: " + facilitiesSummary());
    return joiner.toString();
  }

  private String facilitiesSummary() {
    if (facilities.isEmpty()) {
      return "None";
    }
    return String.join(
        "; ",
        facilities.stream().map(Facility::toString).toArray(String[]::new));
  }

  @Override
  public String toString() {
    return title + " (" + type() + ")";
  }
}
