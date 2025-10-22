create database if not exists Clg_faculty;
use Clg_faculty;

create table department_name(
 hod_name text , 
 hod_mobileno varchar(10) ,
hod_key varchar(10) 
);
SELECT hod_name,hod_key , COALESCE(hod_mobileno, '0')  AS Mobile_NO 
FROM department_name;

select * from department_name;