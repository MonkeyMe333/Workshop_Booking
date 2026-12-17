alter table workshop add column start_time datetime null;

update workshop set start_time = '2027-03-10 10:00:00' where id = 1;
update workshop set start_time = '2027-03-24 13:30:00' where id = 2;
update workshop set start_time = '2027-04-07 09:00:00' where id = 3;
update workshop set start_time = '2027-04-21 15:00:00' where id = 4;
update workshop set start_time = '2026-11-25 10:00:00' where id = 5;
update workshop set start_time = '2026-12-02 14:00:00' where id = 6;
update workshop set start_time = '2027-05-05 10:00:00' where start_time is null;

alter table workshop modify column start_time datetime not null;
