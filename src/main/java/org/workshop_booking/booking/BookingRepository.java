package org.workshop_booking.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByAppUser_IdOrderById(Long appUserId);

    List<Booking> findByWorkshop_IdOrderById(Long workshopId);
}
