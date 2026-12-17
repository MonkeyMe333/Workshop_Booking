package org.workshop_booking.workshop;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "workshop")
public class Workshop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String presenter;

    @Column(nullable = false)
    private int durationMinutes;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private LocalDateTime startTime;

    protected Workshop() {
    }

    public Workshop(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
	this.title = title;
	this.category = category;
	this.presenter = presenter;
	this.durationMinutes = durationMinutes;
	this.capacity = capacity;
	this.startTime = startTime;
    }

    public void updateWorkshop(String title, String category, String presenter, int durationMinutes, int capacity,  LocalDateTime startTime) {
	this.title = title;
	this.category = category;
	this.presenter = presenter;
	this.durationMinutes = durationMinutes;
	this.capacity = capacity;
	this.startTime = startTime;
    }

    public Long getId() {
	return id;
    }

    public String getTitle() {
	return title;
    }

    public String getCategory() {
	return category;
    }

    public String getPresenter() {
	return presenter;
    }

    public int getDurationMinutes() {
	return durationMinutes;
    }

    public int getCapacity() {
	return capacity;
    }

    public LocalDateTime getStartTime() {
	return startTime;
    }
}