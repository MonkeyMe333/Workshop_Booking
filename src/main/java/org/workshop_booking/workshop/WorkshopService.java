package org.workshop_booking.workshop;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.workshop_booking.booking.BookingRepository;
import org.workshop_booking.error.ActionRefusedException;
import org.workshop_booking.error.FieldRuleException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
    private final WorkshopRepository repository;
    private final BookingRepository bookingRepository;

    public WorkshopService(WorkshopRepository repository, BookingRepository bookingRepository) {
	this.repository = repository;
	this.bookingRepository = bookingRepository;
    }

    public List<WorkshopResponse> findAll() {
	return repository.findAll(Sort.by("id"))
		.stream()
		.map(WorkshopResponse::from)
		.toList();
    }

    public List<WorkshopView> findUpcoming() {
	return repository.findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime.now())
		.stream()
		.map(workshop -> toView(workshop, null))
		.toList();
    }

    public WorkshopView findDetail(Long id, Long studentId) {
	return repository.findById(id)
		.map(workshop -> toView(workshop, studentId))
		.orElseThrow(() -> new WorkshopNotFoundException(id));
    }

    public List<WorkshopView> findAllForAdmin() {
	return repository.findAll(Sort.by("startTime"))
		.stream()
		.map(workshop -> toView(workshop, null))
		.toList();
    }

    public WorkshopView findAdminRow(Long id) {
	return findDetail(id, null);
    }

    public WorkshopForm getForm(Long id) {
	Workshop workshop = repository.findById(id)
		.orElseThrow(() -> new WorkshopNotFoundException(id));
	WorkshopForm form = new WorkshopForm();
	form.setTitle(workshop.getTitle());
	form.setCategory(workshop.getCategory());
	form.setPresenter(workshop.getPresenter());
	form.setDurationMinutes(workshop.getDurationMinutes());
	form.setCapacity(workshop.getCapacity());
	form.setStartTime(workshop.getStartTime());
	return form;
    }

    public List<WorkshopResponse> findByCategory(String category) {
	return repository.findByCategoryIgnoreCaseOrderByIdAsc(category)
		.stream()
		.map(WorkshopResponse::from)
		.toList();
    }

    public List<WorkshopResponse> findByPresenter(String presenter) {
	return repository.findByPresenterIgnoreCaseOrderByIdAsc(presenter)
		.stream()
		.map(WorkshopResponse::from)
		.toList();
    }

    public List<WorkshopResponse> filterByTitle(String keyword) {
	return repository.findAll(Sort.by("id"))
		.stream()
		.filter(workshop -> workshop.getTitle().contains(keyword))
		.map(WorkshopResponse::from)
		.toList();
    }

    public WorkshopResponse findById(Long id) {
	return repository.findById(id)
		.map(WorkshopResponse::from)
		.orElseThrow(() -> new WorkshopNotFoundException(id));
    }

    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
	if (!request.startTime().isAfter(LocalDateTime.now()))
	    throw new FieldRuleException("startTime", "A new workshop must start in the future.");
	Workshop workshop = new Workshop(
		request.title(),
		request.category(),
		request.presenter(),
		request.durationMinutes(),
		request.capacity(),
		request.startTime()
	);
	return WorkshopResponse.from(repository.save(workshop));
    }

    @Transactional
    public WorkshopResponse update(Long id, WorkshopRequest request) {
	Workshop workshop = repository.findById(id)
		.orElseThrow(() -> new WorkshopNotFoundException(id));
	long bookingCount = bookingRepository.countByWorkshop_Id(id);
	if (request.capacity() < bookingCount)
	    throw new FieldRuleException("capacity",
		    "Capacity cannot be lower than the current booking count (" + bookingCount + ").");
	workshop.updateWorkshop(
		request.title(),
		request.category(),
		request.presenter(),
		request.durationMinutes(),
		request.capacity(),
		request.startTime()
	);
	return WorkshopResponse.from(workshop);
    }

    @Transactional
    public WorkshopResponse add(WorkshopForm form) {
	return add(toRequest(form));
    }

    @Transactional
    public WorkshopResponse update(Long id, WorkshopForm form) {
	return update(id, toRequest(form));
    }

    @Transactional
    public void delete(Long id) {
	if (!repository.existsById(id))
	    throw new WorkshopNotFoundException(id);
	if (bookingRepository.countByWorkshop_Id(id) > 0)
	    throw new ActionRefusedException("This workshop has bookings and cannot be deleted.");
	repository.deleteById(id);
    }

    private WorkshopView toView(Workshop workshop, Long studentId) {
	long bookingCount = bookingRepository.countByWorkshop_Id(workshop.getId());
	boolean alreadyBooked = studentId != null
		&& bookingRepository.existsByStudent_IdAndWorkshop_Id(studentId, workshop.getId());
	return WorkshopView.from(workshop, bookingCount, alreadyBooked);
    }

    private WorkshopRequest toRequest(WorkshopForm form) {
	return new WorkshopRequest(
		form.getTitle(),
		form.getCategory(),
		form.getPresenter(),
		form.getDurationMinutes(),
		form.getCapacity(),
		form.getStartTime()
	);
    }
}
