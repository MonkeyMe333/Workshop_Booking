package org.workshop_booking.booking;

import jakarta.persistence.*;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.app_user.AppUserService;
import org.workshop_booking.workshop.Workshop;
import org.workshop_booking.workshop.WorkshopService;

import java.sql.Timestamp;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Workshop workshop;

    @Column(nullable = false)
    private Timestamp bookedAt;

    public Booking() {
    }

    public Booking(AppUser user, Workshop workshop, Timestamp bookedAt) {
	this.user = user;
	this.workshop = workshop;
	this.bookedAt = bookedAt;
    }

    public Long getId() {
	return id;
    }

    public AppUser getUser() {
	return user;
    }

    public Workshop getWorkshop() {
	return workshop;
    }

    public Timestamp getBookedAt() {
	return bookedAt;
    }
}
