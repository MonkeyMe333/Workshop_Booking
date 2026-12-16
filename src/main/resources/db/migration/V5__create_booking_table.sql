create table booking
(
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id  BIGINT   NOT NULL,
    workshop_id BIGINT   NOT NULL,
    booked_at   DATETIME NOT NULL,
    constraint fk_booking_app_user foreign key (student_id) references  app_user (id),
    constraint fk_booking_workshop foreign key (workshop_id) references workshop (id)
)