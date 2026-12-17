package org.workshop_booking.workshop;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
    List<Workshop> findByCategoryIgnoreCaseOrderByIdAsc(String category);

    List<Workshop> findByPresenterIgnoreCaseOrderByIdAsc(String presenter);

    List<Workshop> findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime time);
}
