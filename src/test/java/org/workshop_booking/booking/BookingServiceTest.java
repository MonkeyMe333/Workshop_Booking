package org.workshop_booking.booking;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.app_user.AppUserRepository;
import org.workshop_booking.app_user.Role;
import org.workshop_booking.error.ActionRefusedException;
import org.workshop_booking.workshop.WorkshopNotFoundException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class BookingServiceTest {

    private static final long JANE = 1L;
    private static final long JOHN = 2L;
    private static final long UPCOMING_FREE = 1L;
    private static final long JOHN_UPCOMING = 3L;
    private static final long PAST_BOOKED = 5L;
    private static final long PAST_FREE = 6L;
    private static final long FULL = 7L;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private AppUserRepository userRepository;

    @Test
    void bookingSavesOneRow() {
        long before = bookingRepository.countByWorkshop_Id(UPCOMING_FREE);
        bookingService.book(UPCOMING_FREE, JOHN);
        assertThat(bookingRepository.countByWorkshop_Id(UPCOMING_FREE)).isEqualTo(before + 1);
    }

    @Test
    void unknownWorkshopIsNotFound() {
        assertThatThrownBy(() -> bookingService.book(99999L, JOHN))
                .isInstanceOf(WorkshopNotFoundException.class);
    }

    @Test
    void startedWorkshopIsRefused() {
        long before = bookingRepository.countByWorkshop_Id(PAST_FREE);
        assertThatThrownBy(() -> bookingService.book(PAST_FREE, JOHN))
                .isInstanceOf(ActionRefusedException.class)
                .hasMessage("Registration is closed. This workshop has already started.");
        assertThat(bookingRepository.countByWorkshop_Id(PAST_FREE)).isEqualTo(before);
    }

    @Test
    void duplicateBookingIsRefused() {
        long before = bookingRepository.countByWorkshop_Id(JOHN_UPCOMING);
        assertThatThrownBy(() -> bookingService.book(JOHN_UPCOMING, JOHN))
                .isInstanceOf(ActionRefusedException.class)
                .hasMessage("You have already booked this workshop.");
        assertThat(bookingRepository.countByWorkshop_Id(JOHN_UPCOMING)).isEqualTo(before);
    }

    @Test
    void fullWorkshopIsRefused() {
        AppUser newStudent = userRepository.save(
                new AppUser("Test Student", "test.student@rdpolytech.ca", "x", Role.STUDENT));
        assertThatThrownBy(() -> bookingService.book(FULL, newStudent.getId()))
                .isInstanceOf(ActionRefusedException.class)
                .hasMessage("This workshop is full.");
        assertThat(bookingRepository.countByWorkshop_Id(FULL)).isEqualTo(2);
    }

    @Test
    void ownerCanCancelUpcomingBooking() {
        Booking booking = bookingOf(JOHN, JOHN_UPCOMING);
        bookingService.cancel(booking.getId(), JOHN);
        assertThat(bookingRepository.existsById(booking.getId())).isFalse();
    }

    @Test
    void otherStudentCannotCancel() {
        Booking booking = bookingOf(JANE, FULL);
        assertThatThrownBy(() -> bookingService.cancel(booking.getId(), JOHN))
                .isInstanceOf(ActionRefusedException.class);
        assertThat(bookingRepository.existsById(booking.getId())).isTrue();
    }

    @Test
    void ownerCannotCancelAfterStart() {
        Booking booking = bookingOf(JANE, PAST_BOOKED);
        assertThatThrownBy(() -> bookingService.cancel(booking.getId(), JANE))
                .isInstanceOf(ActionRefusedException.class);
        assertThat(bookingRepository.existsById(booking.getId())).isTrue();
    }

    private Booking bookingOf(long studentId, long workshopId) {
        return bookingRepository.findByStudent_IdOrderById(studentId).stream()
                .filter(b -> b.getWorkshop().getId() == workshopId)
                .findFirst()
                .orElseThrow();
    }
}
