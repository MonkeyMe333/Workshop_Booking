insert into app_user (full_name, email, password_hash, role)
values
    ('Wyatt_Stackhouse', 'wyatt.stackhouse@rdpolytech.ca', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Role.STUDENT' ),
    ('Austin_Dion', 'austin.dion@rdpolytech.ca', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Role.STUDENT'),
    ('Monkey_Me', 'monkeyme0369@gmail.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Role.ADMIN'),
    ('Faulty_Wizard', 'austindion1234@gmail.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Role.ADMIN');

insert into booking (app_user_id, workshop_id, booked_at)
values
    ('1', '5', '2026-12-15 12:00:00'),
    ('1', '6', '2026-12-15 12:00:00'),
    ('2', '3', '2026-12-15 12:00:00'),
    ('2', '4', '2026-12-15 12:00:00'),
    ('2', '5', '2026-12-15 12:00:00');
