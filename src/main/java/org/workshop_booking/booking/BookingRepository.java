package org.workshop_booking.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStudent_IdOrderById(Long studentId);

    List<Booking> findByWorkshop_IdOrderById(Long workshopId);

    List<Booking> findByStudent_IdOrderByWorkshop_StartTimeAsc(Long studentId);

    List<Booking> findByWorkshop_IdOrderByBookedAtAsc(Long workshopId);

    Optional<Booking> findByIdAndStudent_Id(Long id, Long studentId);

    long countByWorkshop_Id(Long workshopId);

    boolean existsByStudent_IdAndWorkshop_Id(Long studentId, Long workshopId);
}
