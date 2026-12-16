package org.workshop_booking.booking;

import jakarta.persistence.*;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.sql.Timestamp;
import java.time.LocalDate;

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
    private Timestamp bookedTime;

    public Booking() {
    }

    public Booking(AppUser user, Workshop workshop, Timestamp bookedTime) {
	this.user = user;
	this.workshop = workshop;
	this.bookedTime = bookedTime;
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

    public Timestamp getBookedTime() {
	return bookedTime;
    }
}
