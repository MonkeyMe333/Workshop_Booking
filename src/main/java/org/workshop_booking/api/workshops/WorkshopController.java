package org.workshop_booking.api.workshops;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.workshop_booking.workshop.WorkshopRequest;
import org.workshop_booking.workshop.WorkshopResponse;
import org.workshop_booking.workshop.WorkshopService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/workshops")    // after
public class WorkshopController {
    private WorkshopService service;

    public WorkshopController(WorkshopService service) {
	this.service = service;
    }

    @GetMapping
    public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String category) {
	if (category == null)
	    return service.findAll();
	return service.findByCategory(category);
    }

    @GetMapping("/{id}")
    public WorkshopResponse getWorkshop(@PathVariable Long id) {
	return service.findById(id);
    }

    @GetMapping("/by-presenter")
    public List<WorkshopResponse> presenterWorkshops(@RequestParam(required = false) String presenter) {
	if (presenter == null)
	    return new ArrayList<>();
	return service.findByPresenter(presenter);
    }

    @GetMapping("/search")
    public List<WorkshopResponse> searchWorkshops(@RequestParam(required = false) String title) {
	if (title == null)
	    return service.findAll();
	return service.filterByTitle(title);
    }

    @PostMapping
    public ResponseEntity<WorkshopResponse> createWorkshop(@Valid @RequestBody WorkshopRequest request) {
	WorkshopResponse saved = service.add(request);
	return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/{id}")
    public ResponseEntity<WorkshopResponse> malformedCreateWorkshop(@PathVariable String id, @Valid @RequestBody WorkshopRequest request) {
	return createWorkshop(request);
    }

    @PutMapping("/{id}")
    public WorkshopResponse updateWorkshop(@PathVariable Long id, @Valid @RequestBody WorkshopRequest request) {
	return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkshop(@PathVariable Long id) {
	service.delete(id);
    }
}