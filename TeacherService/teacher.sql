create schema if not exists teacherdb;
use teacherdb;
create table if not exists teacher(
t_id varchar(10) primary key,
t_name varchar(50) not null
);

select *from teacher;

insert into teacher (t_id,t_name) values
('t101','random guy'),
('t102','random guy2');