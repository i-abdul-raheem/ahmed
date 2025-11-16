package com.university.sparebb;

import java.util.List;

/**
 * Larger property suited to groups or families.
 */
public final class Villa extends Accommodation {
  private final int bedroomCount;
  private final boolean hasPool;
  private final String view;

  public Villa(
      String id,
      String title,
      int capacity,
      double nightlyRate,
      List<Facility> facilities,
      int bedroomCount,
      boolean hasPool,
      String view) {
    super(id, title, capacity, nightlyRate, facilities);
    this.bedroomCount = bedroomCount;
    this.hasPool = hasPool;
    this.view = view;
  }

  public int bedroomCount() {
    return bedroomCount;
  }

  public boolean hasPool() {
    return hasPool;
  }

  public String view() {
    return view;
  }

  @Override
  public String type() {
    return "Villa";
  }

  @Override
  public String listing() {
    return super.listing()
        + "\n  Bedrooms: "
        + bedroomCount
        + "\n  Pool: "
        + (hasPool ? "private pool" : "no pool")
        + "\n  View: "
        + view;
  }
}
