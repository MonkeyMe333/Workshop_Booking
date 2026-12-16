package org.workshop_booking.booking;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.workshop.Workshop;
import org.workshop_booking.workshop.WorkshopResponse;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {
    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
	this.repository = repository;
    }

    @Transactional
    public boolean cancel(Long id) {
	if (!repository.existsById(id))
	    throw new BookingNotFoundException(id);
	Workshop workshop = repository.getReferenceById(id).getWorkshop();
	Timestamp now = Timestamp.valueOf(LocalDateTime.now());
	if (workshop.getStartTime().after(now))
	    throw new WorkshopAlreadyStartedException(workshop.getId());
	repository.deleteById(id);
	return true;
    }

    public List<BookingResponse> findUserBookings(Long userId) {
	return repository.findByUser_IdOrderById(userId)
		.stream()
		.map(BookingResponse::from)
		.toList();
    }
}
