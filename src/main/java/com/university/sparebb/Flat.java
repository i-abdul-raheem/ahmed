package com.university.sparebb;

import java.util.List;

/**
 * Concrete accommodation representing an urban flat.
 */
public final class Flat extends Accommodation {
  private final int floorNumber;
  private final boolean hasBalcony;
  private final String neighbourhood;

  public Flat(
      String id,
      String title,
      int capacity,
      double nightlyRate,
      List<Facility> facilities,
      int floorNumber,
      boolean hasBalcony,
      String neighbourhood) {
    super(id, title, capacity, nightlyRate, facilities);
    this.floorNumber = floorNumber;
    this.hasBalcony = hasBalcony;
    this.neighbourhood = neighbourhood;
  }

  public int floorNumber() {
    return floorNumber;
  }

  public boolean hasBalcony() {
    return hasBalcony;
  }

  public String neighbourhood() {
    return neighbourhood;
  }

  @Override
  public String type() {
    return "Flat";
  }

  @Override
  public String listing() {
    return super.listing()
        + "\n  Floor: "
        + floorNumber
        + (hasBalcony ? " with balcony" : " no balcony")
        + "\n  Area: "
        + neighbourhood;
  }
}
