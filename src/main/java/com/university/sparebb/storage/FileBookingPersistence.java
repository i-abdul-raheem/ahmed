package com.university.sparebb.storage;

import com.university.sparebb.BookingPersistence;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Simple file-based persistence for booking allocations: one entry per line "accommodationId|userId".
 */
public final class FileBookingPersistence implements BookingPersistence {
  private final Path storageFile;

  public FileBookingPersistence(Path storageFile) {
    this.storageFile = storageFile;
  }

  @Override
  public void save(Map<String, String> bookings) {
    try {
      if (storageFile.getParent() != null) {
        Files.createDirectories(storageFile.getParent());
      }
      StringBuilder builder = new StringBuilder();
      bookings.forEach((accId, userId) -> builder.append(accId).append("|").append(userId).append("\n"));
      Files.writeString(storageFile, builder.toString(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      // In production you might log this to a monitoring sink.
      System.err.println("Failed to save bookings: " + e.getMessage());
    }
  }

  @Override
  public Map<String, String> load() {
    Map<String, String> bookings = new HashMap<>();
    if (!Files.exists(storageFile)) {
      return bookings;
    }
    try (Stream<String> lines = Files.lines(storageFile, StandardCharsets.UTF_8)) {
      lines.map(String::trim)
          .filter(line -> !line.isEmpty())
          .forEach(
              line -> {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                  bookings.put(parts[0], parts[1]);
                }
              });
    } catch (IOException e) {
      System.err.println("Failed to load bookings: " + e.getMessage());
    }
    return bookings;
  }
}
