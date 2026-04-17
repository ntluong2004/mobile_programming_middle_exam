create database OrderDB;

use orderdb;
create table order1
(
    id int auto_increment primary key,
    customer_name varchar(50) not null,
    phone_number varchar(10) not null unique,
    total_price double default 0,
    status varchar(255)
);

