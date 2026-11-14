package org.workshop_booking.workshop;

public class WorkshopNotFoundException extends RuntimeException {
  public WorkshopNotFoundException(String message) {
    super(message);
  }
}
