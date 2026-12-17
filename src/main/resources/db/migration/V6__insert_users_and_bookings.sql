insert into app_user (full_name, email, password_hash, role)
values
    ('Jane Student', 'jane.student@rdpolytech.ca', '$2a$10$P1tgMRfNtAZWr2lydFUzTOaLr7AM814gC8kPRYIz9eL6TcUNMDSB6', 'STUDENT'),
    ('John Student', 'john.student@rdpolytech.ca', '$2a$10$P1tgMRfNtAZWr2lydFUzTOaLr7AM814gC8kPRYIz9eL6TcUNMDSB6', 'STUDENT'),
    ('Monkey Me', 'monkey.me@rdpolytech.ca', '$2a$10$P1tgMRfNtAZWr2lydFUzTOaLr7AM814gC8kPRYIz9eL6TcUNMDSB6', 'ADMIN'),
    ('Faulty Wizard', 'faulty.wizard@rdpolytech.ca', '$2a$10$P1tgMRfNtAZWr2lydFUzTOaLr7AM814gC8kPRYIz9eL6TcUNMDSB6', 'ADMIN');

insert into workshop (title, category, presenter, duration_minutes, capacity, start_time)
values ('Study Skills Seminar', 'Personal Development', 'Laura Chen', 60, 2, '2027-05-19 13:00:00');

insert into booking (student_id, workshop_id, booked_at)
values
    (1, 5, '2026-11-20 10:00:00'),
    (2, 5, '2026-11-21 09:30:00'),
    (1, 6, '2026-11-28 16:15:00'),
    (2, 3, '2026-12-10 11:00:00'),
    (2, 4, '2026-12-11 12:45:00'),
    (1, 7, '2026-12-12 14:00:00'),
    (2, 7, '2026-12-12 15:20:00');
