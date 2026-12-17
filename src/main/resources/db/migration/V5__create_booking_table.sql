create table booking
(
    id          bigint auto_increment primary key,
    student_id  bigint   not null,
    workshop_id bigint   not null,
    booked_at   datetime not null,
    constraint fk_booking_student foreign key (student_id) references app_user (id),
    constraint fk_booking_workshop foreign key (workshop_id) references workshop (id),
    constraint uq_booking_student_workshop unique (student_id, workshop_id)
);
