package org.workshop_booking.workshop;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
    private final WorkshopRepository repository;

    public WorkshopService(WorkshopRepository repository) {
	this.repository = repository;
    }

    public List<WorkshopResponse> findAll() {
	return repository.findAll(Sort.by("id"))
		.stream()
		.map(WorkshopResponse::from)
		.toList();
    }

    public List<WorkshopResponse> findUpcoming() {
	return repository.findAll(Sort.by("id"))
		.stream()
		.filter(workshop -> workshop.getStartTime().after(Timestamp.valueOf(LocalDateTime.now())))
		.map(WorkshopResponse::from)
		.toList();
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
    public boolean delete(Long id) {
	if (!repository.existsById(id))
	    throw new WorkshopNotFoundException(id);
	repository.deleteById(id);
	return true;
    }
}
