package org.workshop_booking.booking;

import jakarta.persistence.*;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.time.LocalDateTime;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id")
    private AppUser student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Workshop workshop;

    @Column(nullable = false)
    private LocalDateTime bookedAt;

    protected Booking() {
    }

    public Booking(AppUser student, Workshop workshop, LocalDateTime bookedAt) {
	this.student = student;
	this.workshop = workshop;
	this.bookedAt = bookedAt;
    }

    public Long getId() {
	return id;
    }

    public AppUser getStudent() {
	return student;
    }

    public Workshop getWorkshop() {
	return workshop;
    }

    public LocalDateTime getBookedAt() {
	return bookedAt;
    }
}
