alter table workshop add column start_time datetime null ;
update workshop set start_time = '2026-12-16' where start_time is null;
alter table workshop modify column start_time datetime not null;