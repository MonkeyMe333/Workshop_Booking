package org.workshop_booking.workshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.error.ActionRefusedException;
import org.workshop_booking.error.FieldRuleException;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class WorkshopServiceTest {

    @Autowired
    private WorkshopService workshopService;

    @Autowired
    private WorkshopRepository workshopRepository;

    @Test
    void newWorkshopInThePastIsRefused() {
        WorkshopForm form = form(LocalDateTime.now().minusDays(1), 10);
        assertThatThrownBy(() -> workshopService.add(form))
                .isInstanceOf(FieldRuleException.class)
                .extracting("field").isEqualTo("startTime");
    }

    @Test
    void newWorkshopInTheFutureIsSaved() {
        long before = workshopRepository.count();
        workshopService.add(form(LocalDateTime.now().plusDays(30), 10));
        assertThat(workshopRepository.count()).isEqualTo(before + 1);
    }

    @Test
    void capacityBelowBookingCountIsRefused() {
        WorkshopForm form = workshopService.getForm(7L);
        form.setCapacity(1);
        assertThatThrownBy(() -> workshopService.update(7L, form))
                .isInstanceOf(FieldRuleException.class)
                .extracting("field").isEqualTo("capacity");
        assertThat(workshopRepository.findById(7L).orElseThrow().getCapacity()).isEqualTo(2);
    }

    @Test
    void editKeepsTheSameId() {
        WorkshopForm form = workshopService.getForm(1L);
        form.setTitle("Edited title");
        workshopService.update(1L, form);
        assertThat(workshopRepository.findById(1L).orElseThrow().getTitle()).isEqualTo("Edited title");
    }

    @Test
    void workshopWithBookingsIsNotDeleted() {
        assertThatThrownBy(() -> workshopService.delete(7L))
                .isInstanceOf(ActionRefusedException.class);
        assertThat(workshopRepository.existsById(7L)).isTrue();
    }

    @Test
    void workshopWithoutBookingsIsDeleted() {
        workshopService.delete(2L);
        assertThat(workshopRepository.existsById(2L)).isFalse();
    }

    private WorkshopForm form(LocalDateTime startTime, int capacity) {
        WorkshopForm form = new WorkshopForm();
        form.setTitle("Test workshop");
        form.setCategory("Test");
        form.setPresenter("Tester");
        form.setDurationMinutes(60);
        form.setCapacity(capacity);
        form.setStartTime(startTime);
        return form;
    }
}
