create schema if not exists studentdb;
use studentdb;
create table if not exists student(
s_id varchar(10) primary key,
s_name varchar(50) not null,
c_name varchar(50) null
);

select *from student;

insert into student (s_id,s_name) values
('s101','useless guy'),
('s102','useless guy2');

drop table student