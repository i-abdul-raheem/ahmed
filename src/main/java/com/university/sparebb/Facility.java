package com.university.sparebb;

import java.util.Objects;

/**
 * Immutable value object representing a facility attached to an accommodation.
 */
public final class Facility {
  private final String name;
  private final String description;
  private final boolean shared;

  public Facility(String name, String description, boolean shared) {
    this.name = Objects.requireNonNull(name, "name");
    this.description = Objects.requireNonNull(description, "description");
    this.shared = shared;
  }

  public String name() {
    return name;
  }

  public String description() {
    return description;
  }

  public boolean isShared() {
    return shared;
  }

  @Override
  public String toString() {
    String access = shared ? "shared" : "private";
    return name + " (" + access + "): " + description;
  }
}
