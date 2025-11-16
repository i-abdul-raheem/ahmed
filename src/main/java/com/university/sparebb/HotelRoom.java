package com.university.sparebb;

import java.util.List;

/**
 * Hotel accommodation with food and service related features.
 */
public final class HotelRoom extends Accommodation {
  private final String bedType;
  private final boolean breakfastIncluded;
  private final int starRating;

  public HotelRoom(
      String id,
      String title,
      int capacity,
      double nightlyRate,
      List<Facility> facilities,
      String bedType,
      boolean breakfastIncluded,
      int starRating) {
    super(id, title, capacity, nightlyRate, facilities);
    this.bedType = bedType;
    this.breakfastIncluded = breakfastIncluded;
    this.starRating = starRating;
  }

  public String bedType() {
    return bedType;
  }

  public boolean breakfastIncluded() {
    return breakfastIncluded;
  }

  public int starRating() {
    return starRating;
  }

  @Override
  public String type() {
    return "HotelRoom";
  }

  @Override
  public String listing() {
    return super.listing()
        + "\n  Bed: "
        + bedType
        + "\n  Star rating: "
        + starRating
        + "\n  Breakfast: "
        + (breakfastIncluded ? "included" : "room only");
  }
}
