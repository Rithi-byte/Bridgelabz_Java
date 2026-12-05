-- UC 1: Ability to create payroll service database
-- to manage employee payrolls
-- 1. Use the payroll_service database in MySQL Client:
Create database payroll_service;
show databases;
use payroll_service;

-- UC 2: Ability to create an employee payroll table
-- in the payroll service database to manage employee payrolls
Create table employee_payroll(
                                 id int primary key auto_increment,
                                 name varchar(20),
                                 salary decimal(10,2),
                                 start date
);
show tables;
-- UC3: Payroll data in the employee_payroll table
Insert into employee_payroll(name,salary,start)
Values ('Bill', 35000.00, '2018-01-01'),
       ('Charlie', 42000.50, '2019-06-15'),
       ('Raji', 25000.34, '2024-03-01'),
       ('Terissa', 48500.75, '2021-11-10'),
       ('Arjun', 31200.00, '2016-09-20'),
       ('Meera', 54000.25, '2025-02-14');

-- UC4: Ability to retrieve all the employee payroll data that is
select * from employee_payroll;

-- UC5: Ability to retrieve salary data for an employee
-- 1.View Bill's salary
SELECT salary As 'Bill\'salary' from employee_payroll
where name='Bill';
-- 2.Between some range of joining dates
SELECT name,salary from employee_payroll
WHERE start BETWEEN CAST('2018-01-01'  AS DATE) AND DATE(NOW());

-- UC6 Ability to add Gender to Employee Payroll Table
-- reflect the correct Employee Gender
Alter table employee_payroll Add gender
    enum('M','F','Other')  after name;
Update employee_payroll
set gender = 'M'
where name IN ('Bill', 'Charlie', 'Arjun');
Update employee_payroll
set gender = 'F'
where name IN ('Raji', 'Terissa', 'Meera');

-- UC7: Ability to find sum, average, min, max
-- and number of male and female employees
Select gender,min(salary) as minimum_salary,max(salary)
                          as maximum_salary,avg(salary) as average_salary,count(gender)
                          as total,sum(salary) as total_salary
from employee_payroll group by gender;

-- UC8: Ability to extend employee_payroll data
-- to store employee phone, address and department
-- Ensure employee department
Alter table employee_payroll add employee_phone bigint unique ,
                             add  address varchar(100) default 'Little mount no 57',
                             add  department varchar(50) not null default 'NA';

-- UC9: to have Basic Pay,Deductions, Taxable Pay,Income Tax, Net Pay
alter table employee_payroll add basic_pay decimal(10,2) after salary,
                             add deductions decimal(10,2) after basic_pay,
                             add taxable_pay decimal(10,2) after deductions,
                             add income_tax decimal(10,2) after taxable_pay,
                             add net_pay decimal(10,2) after income_tax;

use payroll_service;

-- ============================================================================
-- UC 10 (Part A - Flat Table Redundancy Demonstration)
-- ============================================================================
-- Goal: Make Terissa part of both 'Sales' and 'Marketing' in the flat
-- employee_payroll table to observe what goes wrong before normalizing:
--   1. Full employee & payroll details get duplicated across rows.
--   2. Updating Terissa's salary/pay requires updating multiple rows.
--   3. Two auto-increment IDs get created, making it look like two Terissas.

-- Temporarily disable safe update mode if needed while inspecting/updating
set sql_safe_updates = 0;

-- Ensure one existing Terissa row is in 'Marketing' (and has pay breakdown values)
update employee_payroll
set
    department = 'Marketing',
    basic_pay = coalesce(basic_pay, salary, 48500.75),
    deductions = coalesce(deductions, round(coalesce(basic_pay, salary, 48500.75) * 0.20, 2)),
    taxable_pay = coalesce(taxable_pay, round(coalesce(basic_pay, salary, 48500.75) * 0.80, 2)),
    income_tax = coalesce(income_tax, round(coalesce(basic_pay, salary, 48500.75) * 0.08, 2)),
    net_pay = coalesce(net_pay, round(coalesce(basic_pay, salary, 48500.75) * 0.92, 2))
where name = 'Terissa'
order by id
limit 1;

-- Insert a second full row for Terissa in 'Sales'
-- Note: Uses a distinct phone value so any UNIQUE constraint on employee_phone passes
insert into employee_payroll (
    name,
    gender,
    employee_phone,
    address,
    department,
    salary,
    basic_pay,
    deductions,
    taxable_pay,
    income_tax,
    net_pay,
    start
)
select
    name,
    gender,
    '9876543255',
    address,
    'Sales',
    salary,
    basic_pay,
    deductions,
    taxable_pay,
    income_tax,
    net_pay,
    start
from employee_payroll
where name = 'Terissa'
order by id
limit 1;

-- View Terissa's duplicate rows and separate primary-key IDs in the flat table
select id, name, department, salary, basic_pay, net_pay, start
from employee_payroll
where name = 'Terissa';

set sql_safe_updates = 1;



-- UC 10 (Part B - ER Diagram Design Notes) & UC 11 (Normalized Schema + UC 7)
-- UC 11 Implementation:
--   - Create normalized tables in payroll_service (using safe IF NOT EXISTS so
--     re-running won't fail if tables already exist).
--   - Create junction table employee_department (employee_id, department_id).
--   - Insert sample data with Terissa mapped to BOTH 'Sales' and 'Marketing'
--     using a single employee record and a single payroll record.
--   - Redo UC 7 aggregate queries (SUM, AVG, MIN, MAX, COUNT grouped by gender).

create table if not exists company (
                                       company_id int primary key auto_increment,
                                       company_name varchar(100) not null unique
);

create table if not exists department (
                                          department_id int primary key auto_increment,
                                          department_name varchar(50) not null unique
);

create table if not exists employee (
                                        employee_id int primary key auto_increment,
                                        company_id int not null,
                                        name varchar(50) not null,
                                        gender char(1) not null,
                                        phone varchar(20) unique,
                                        address varchar(150) default 'Little mount no 57',
                                        start_date date not null,
                                        constraint fk_employee_company
                                            foreign key (company_id) references company(company_id)
);

create table if not exists payroll (
                                       payroll_id int primary key auto_increment,
                                       employee_id int not null unique,
                                       basic_pay decimal(10,2) not null,
                                       deductions decimal(10,2) not null default 0.00,
                                       taxable_pay decimal(10,2) not null,
                                       income_tax decimal(10,2) not null,
                                       net_pay decimal(10,2) not null,
                                       constraint fk_payroll_employee
                                           foreign key (employee_id) references employee(employee_id)
);

-- Junction table for Many-to-Many relationship between employee and department
create table if not exists employee_department (
                                                   employee_id int not null,
                                                   department_id int not null,
                                                   primary key (employee_id, department_id),
                                                   constraint fk_ed_employee
                                                       foreign key (employee_id) references employee(employee_id),
                                                   constraint fk_ed_department
                                                       foreign key (department_id) references department(department_id)
);

-- Seed company and departments
insert ignore into company (company_name)
values ('BridgeLabz');

insert ignore into department (department_name)
values ('Sales'), ('Marketing'), ('Engineering'), ('HR'), ('Finance'), ('Operations');

-- Seed employees (one single record for Terissa)
insert ignore into employee (company_id, name, gender, phone, address, start_date)
select
    c.company_id,
    seed.name,
    seed.gender,
    seed.phone,
    seed.address,
    seed.start_date
from company c
         cross join (
    select 'Bill' as name, 'M' as gender, '9876543210' as phone, '12 Anna Salai, Guindy, Chennai' as address, date '2018-01-01' as start_date
    union all
    select 'Charlie', 'M', '9876543211', '45 Mount Road, Teynampet, Chennai', date '2019-06-15'
    union all
    select 'Raji', 'F', '9876543201', '18 GST Road, Tambaram, Chennai', date '2024-03-01'
    union all
    select 'Terissa', 'F', '9876543205', '77 Velachery Main Road, Chennai', date '2021-11-10'
    union all
    select 'Arjun', 'M', '9876543206', '9 OMR Road, Perungudi, Chennai', date '2016-09-20'
    union all
    select 'Meera', 'F', '9876543207', '34 Adyar Bridge Road, Chennai', date '2025-02-14'
) as seed
where c.company_name = 'BridgeLabz';

-- Seed payroll rows (one single payroll row per employee_id)
insert ignore into payroll (employee_id, basic_pay, deductions, taxable_pay, income_tax, net_pay)
select
    e.employee_id,
    base_amt as basic_pay,
    round(base_amt * 0.20, 2) as deductions,
    round(base_amt * 0.80, 2) as taxable_pay,
    round(base_amt * 0.08, 2) as income_tax,
    round(base_amt * 0.92, 2) as net_pay
from employee e
         join (
    select 'Bill' as name, 35000.00 as base_amt
    union all select 'Charlie', 42000.50
    union all select 'Raji', 25000.34
    union all select 'Terissa', 48500.75
    union all select 'Arjun', 31200.00
    union all select 'Meera', 54000.25
) as pay_seed on e.name = pay_seed.name;

-- Link employees to departments (Terissa linked to both 'Sales' and 'Marketing')
insert ignore into employee_department (employee_id, department_id)
select distinct e.employee_id, d.department_id
from employee e
         join department d on
    (e.name = 'Bill' and d.department_name = 'Sales') or
    (e.name = 'Charlie' and d.department_name = 'Engineering') or
    (e.name = 'Raji' and d.department_name = 'HR') or
    (e.name = 'Terissa' and d.department_name in ('Sales', 'Marketing')) or
    (e.name = 'Arjun' and d.department_name = 'Finance') or
    (e.name = 'Meera' and d.department_name = 'Operations');

-- Verify Terissa appears once in employee/payroll and twice in employee_department
select
    e.employee_id,
    e.name,
    group_concat(d.department_name order by d.department_name separator ', ') as departments,
    p.basic_pay,
    p.net_pay
from employee e
         join payroll p on e.employee_id = p.employee_id
         left join employee_department ed on e.employee_id = ed.employee_id
         left join department d on ed.department_id = d.department_id
where e.name = 'Terissa'
group by e.employee_id, e.name, p.basic_pay, p.net_pay;

-- Redo UC 7: SUM, AVG, MIN, MAX, and COUNT grouped by gender on normalized tables
-- (Joining only employee and payroll prevents double-counting Terissa's pay/count)
select
    e.gender,
    sum(p.basic_pay) as total_basic_pay,
    avg(p.basic_pay) as average_basic_pay,
    min(p.basic_pay) as minimum_basic_pay,
    max(p.basic_pay) as maximum_basic_pay,
    count(e.employee_id) as total_employees
from employee e
         join payroll p on e.employee_id = p.employee_id
group by e.gender;