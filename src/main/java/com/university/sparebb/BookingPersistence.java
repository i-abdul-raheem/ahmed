package com.university.sparebb;

import java.util.Map;

/**
 * Abstraction for persisting booking allocations.
 */
public interface BookingPersistence {
  void save(Map<String, String> bookings);

  Map<String, String> load();
}
