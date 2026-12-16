package org.workshop_booking.booking;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BookingService {
    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
	this.repository = repository;
    }
}
