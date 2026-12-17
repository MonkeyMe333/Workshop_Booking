package org.workshop_booking.booking;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.app_user.AppUserRepository;
import org.workshop_booking.app_user.UserNotFoundException;
import org.workshop_booking.error.ActionRefusedException;
import org.workshop_booking.workshop.Workshop;
import org.workshop_booking.workshop.WorkshopNotFoundException;
import org.workshop_booking.workshop.WorkshopRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {
    static final String STARTED = "Registration is closed. This workshop has already started.";
    static final String DUPLICATE = "You have already booked this workshop.";
    static final String FULL = "This workshop is full.";
    static final String NOT_YOURS = "You can only cancel your own bookings.";
    static final String CANCEL_STARTED = "This workshop has already started, so the booking can no longer be cancelled.";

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

    public List<BookingResponse> findUserBookings(Long userId) {
	return bookingRepository.findByStudent_IdOrderById(userId)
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

    public List<BookingView> findStudentBookings(Long studentId) {
	return bookingRepository.findByStudent_IdOrderByWorkshop_StartTimeAsc(studentId)
		.stream()
		.map(BookingView::from)
		.toList();
    }

    public List<RegistrationView> findRegistrations(Long workshopId) {
	return bookingRepository.findByWorkshop_IdOrderByBookedAtAsc(workshopId)
		.stream()
		.map(RegistrationView::from)
		.toList();
    }

    @Transactional
    public BookingResponse book(Long workshopId, Long studentId) {
	Workshop workshop = workshopRepository.findById(workshopId)
		.orElseThrow(() -> new WorkshopNotFoundException(workshopId));
	if (studentId == null)
	    throw new ActionRefusedException("You must be logged in to book a workshop.");
	AppUser student = userRepository.findById(studentId)
		.orElseThrow(() -> new UserNotFoundException(studentId));

	if (!LocalDateTime.now().isBefore(workshop.getStartTime()))
	    throw new ActionRefusedException(STARTED);
	if (bookingRepository.existsByStudent_IdAndWorkshop_Id(studentId, workshopId))
	    throw new ActionRefusedException(DUPLICATE);
	if (bookingRepository.countByWorkshop_Id(workshopId) >= workshop.getCapacity())
	    throw new ActionRefusedException(FULL);

	try {
	    return BookingResponse.from(bookingRepository.saveAndFlush(new Booking(student, workshop, LocalDateTime.now())));
	} catch (DataIntegrityViolationException e) {
	    throw new ActionRefusedException(DUPLICATE);
	}
    }

    @Transactional
    public void cancel(Long bookingId, Long studentId) {
	Booking booking = bookingRepository.findByIdAndStudent_Id(bookingId, studentId)
		.orElseThrow(() -> new ActionRefusedException(NOT_YOURS));
	if (!LocalDateTime.now().isBefore(booking.getWorkshop().getStartTime()))
	    throw new ActionRefusedException(CANCEL_STARTED);
	bookingRepository.delete(booking);
    }
}
