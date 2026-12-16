package org.workshop_booking.app_user;

import org.workshop_booking.error.ResourceNotFoundException;

public class UserNotFoundException extends ResourceNotFoundException {
    public UserNotFoundException(long id) {
	super("App User", id);
    }
}
