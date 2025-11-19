create database user;
use user;
create table users(id int primary key auto_increment,
name varchar(40) not null,
email varchar(50) not null,
country varchar(40)
);