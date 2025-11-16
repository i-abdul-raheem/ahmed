package com.university.sparebb;

import java.util.List;

/**
 * Pluggable data provider discovered via ServiceLoader to supply users and inventory.
 * Implement this interface in production (e.g., database-backed) and ensure it is on the classpath.
 */
public interface DataProvider {
  List<User> users();

  List<Accommodation> accommodations();
}
