package org.workshop_booking.booking;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.app_user.AppUserRepository;
import org.workshop_booking.app_user.UserNotFoundException;
import org.workshop_booking.error.ResourceNotFoundException;
import org.workshop_booking.workshop.Workshop;
import org.workshop_booking.workshop.WorkshopNotFoundException;
import org.workshop_booking.workshop.WorkshopRepository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {
    private final BookingRepository bookingRepository;
    private final AppUserRepository userRepository;
    private final WorkshopRepository workshopRepository;

    public BookingService(BookingRepository bookingRepository, AppUserRepository userRepository, WorkshopRepository workshopRepository) {
	this.bookingRepository = bookingRepository;
	this.userRepository = userRepository;
	this.workshopRepository = workshopRepository;
    }

    public List<BookingResponse> findAll() {
	return bookingRepository.findAll(Sort.by("id"))
		.stream()
		.map(BookingResponse::from)
		.toList();
    }

    @Transactional
    public boolean cancel(Long id) {
	if (!bookingRepository.existsById(id))
	    throw new BookingNotFoundException(id);
	Workshop workshop = bookingRepository.getReferenceById(id).getWorkshop();
	Timestamp now = Timestamp.valueOf(LocalDateTime.now());
	if (workshop.getStartTime().after(now))
	    throw new WorkshopAlreadyStartedException(workshop.getId());
	bookingRepository.deleteById(id);
	return true;
    }

    public List<BookingResponse> findUserBookings(Long userId) {
	return bookingRepository.findByUser_IdOrderById(userId)
		.stream()
		.map(BookingResponse::from)
		.toList();
    }

    public List<BookingResponse> findWorkshopBookings(Long workshopId) {
	return bookingRepository.findByWorkshop_IdOrderById(workshopId)
		.stream()
		.map(BookingResponse::from)
		.toList();
    }

    public BookingResponse book(Long workshopId, Long userId) {
	Booking booking = new Booking(
		userRepository.findById(userId)
			.orElseThrow(() -> new UserNotFoundException(userId)),
		workshopRepository.findById(workshopId)
			.orElseThrow(() -> new WorkshopNotFoundException(workshopId)),
		Timestamp.valueOf(LocalDateTime.now())
	);
	return BookingResponse.from(bookingRepository.save(booking));
    }
}
