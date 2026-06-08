create database if not exists student_internship_db;
use student_internship_db;

create table users (
	id int not null auto_increment primary key,
    username varchar(100) not null unique,
    password varchar(255) not null,
    role enum('STUDENT', 'FACULTY', 'COMPANY') not null,
    active tinyint(1) not null default 1,
    created_at datetime not null default current_timestamp
);

create table students (
	id int not null auto_increment primary key,
    user_id int not null unique,
    firt_name varchar(100) not null,
    last_name varchar(100) not null,
	birth_date date, 
    email varchar(100) not null unique,
    phone varchar(30),
    address varchar(255),
    image_path varchar(500),
    created_at datetime not null default current_timestamp,
	constraint fk_student_user foreign key (user_id) references users(id)
);

create table faculty (
	id int not null auto_increment primary key,
    user_id int not null unique,
    name varchar(255) not null,
    constraint fk_faculty_user foreign key(user_id) references users(id)
);

create table companies (
	id int not null auto_increment primary key,
    user_id int not null unique,
    name varchar(255) not null,
    description text,
    web_site varchar(255),
    address varchar(255),
    active tinyint(1) not null default 1,  -- aktivira fakultet
    created_at datetime not null default current_timestamp,
    constraint fk_company_user foreign key(user_id) references users(id)
);






create table internships (
	id int not null auto_increment primary key,
    company_id int not null,
    name varchar(255) not null,
    description text not null,
    tehnology varchar(500),
    period_from date,
    period_to date,
    conditions text,
    places int not null default 1,
    active tinyint(1) not null default 1,
    created_at datetime not null default current_timestamp,
    constraint fk_internship_company foreign key (company_id) references companies(id)
);





    
create table cv (
	id int not null auto_increment primary key,
    student_id int not null unique,
    summary text,
    updated_at datetime not null default current_timestamp on update current_timestamp,
    CONSTRAINT fk_cv_student FOREIGN KEY (student_id) REFERENCES students(id)
);


create table cv_education (
	id int not null auto_increment primary key,
    cv_id int not null,
    institution varchar(200) not null,
    degree varchar(100),
    major varchar(200),
    start_year smallint,
    end_year smallint,
    description text,
    constraint fk_education_cv foreign key (cv_id) references cv(id)
);

create table cv_experience (
	id int not null auto_increment primary key,
    cv_id int not null,
    company varchar(200) not null,
    position varchar(200) not null,
    date_from date,
    date_to date,
    description text,
    constraint fk_experience_cv foreign key (cv_id) references cv(id)
);

create table cv_internship (
	id int not null auto_increment primary key,
    cv_id int not null,
    company varchar(200) not null,
    description text,
    date_from date,
    date_to date,
    constraint fk_cvinternship_cv foreign key (cv_id) references cv(id)
);

create table cv_skills (
	id int not null auto_increment primary key,
    cv_id int not null,
    name varchar(200) not null,
    level enum('BEGINNER','INTERMEDIATE','ADVANCED','EXPERT'),
    constraint fk_skills_cv foreign key (cv_id) references cv(id)
);

create table cv_interests (
	id int not null auto_increment primary key,
    cv_id int not null,
    name varchar(200) not null,
    constraint fk_interests_cv foreign key (cv_id) references cv(id)
);


create table work_diary (
	id int not null auto_increment primary key,
    student_id int not null,
    internship_id int not null,
    week int not null,
    date_from date not null,
    date_to date not null,
    activities text not null,
    created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,
    unique key uq_diary (student_id, internship_id, week),
	constraint fk_diary_student foreign key (student_id) references students(id),
    constraint fk_diary_internship foreign key (internship_id) references internships(id)
);

create table application (
	id int not null auto_increment primary key,
    student_id int not null,
    internship_id int not null,
    status enum('PENDING', 'ACCEPTED', 'REJECTED') not null default 'PENDING',
    applied_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,
	unique key uq_application (student_id, internship_id),      -- jedna prijava
	constraint fk_application_student foreign key (student_id) references students(id),
    constraint fk_application_internship foreign key (internship_id) references internships(id)
);


create table feedback (
	id int not null auto_increment primary key,
    student_id int not null,
    company_id int not null,
    internship_id int not null,
    comment text,
    grade_company int,
    grade_faculty int,
	created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,
    unique key uq_feedback (student_id, internship_id),  
	constraint fk_fb_student foreign key (student_id) references students(id),
    constraint fk_fb_company foreign key (company_id) references companies(id),
    constraint fk_fb_internship foreign key (internship_id) references internships(id)
);

create table ai_recommendation (
	id int not null auto_increment primary key,
    student_id int not null,
    internship_id int not null,
    score decimal(4,3)  not null,         -- 0.000 - 1.000
    reasoning text,
    generated_at datetime not null default current_timestamp,
    unique key uq_recommendation (student_id, internship_id),      -- jedna prijava
	constraint fk_recommendation_student foreign key (student_id) references students(id),
    constraint fk_recommendation_internship foreign key (internship_id) references internships(id)
);


-- lozinke password123
INSERT INTO users (username, password, role, active) values
('faculty1','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','FACULTY',1), 
('faculty2','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','FACULTY',1), 
('faculty3','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','FACULTY',1), 
('faculty4','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','FACULTY',1),

('comp1','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp2','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp3','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp4','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp5','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp6','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp7','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp8','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp9','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1), 
('comp10','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','COMPANY',1),

('student1','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student2','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student3','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student4','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student5','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student6','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student7','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student8','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student9','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1), 
('student10','$2a$10$z1O4k.9ZmNRG6G.2V/o62.TmQcaxIUeMA5YFyPs0cp0kjxp9qtb3O','STUDENT',1);



insert into faculty(user_id,name) values 
(1,'Elektrotehnički fakultet Univerziteta u Banjoj Luci'), 
(2,'Elektrotehnički fakultet Univerziteta u Istočnom Sarajevu'), 
(3,'Elektrotehnički fakultet Univerziteta u Beogradu'), 
(4,'Fakultet tehničkih nauka Univerziteta u Novom Sadu');



insert into companies(user_id,name,description,web_site,address,active) values 
(5,'Lanaco','Softverski razvoj i enterprise rješenja','https://lanaco.com','Banja Luka',1), 
(6,'Prointer ITSS','IT infrastruktura i razvoj poslovnih sistema','https://prointer.ba','Banja Luka',1), 
(7,'Mtel','Telekomunikacije i digitalni servisi','https://mtel.ba','Banja Luka',1), 
(8,'Atlantbh','Softverski outsourcing i cloud rješenja','https://atlantbh.com','Sarajevo',1), 
(9,'Authority Partners','Enterprise software development','https://authoritypartners.com','Sarajevo',1), 
(10,'HTEC Group','Engineering i digital products','https://htecgroup.com','Beograd',1), 
(11,'Endava','Software engineering i consulting','https://endava.com','Beograd',1), 
(12,'Levi9','Nearshore software development','https://levi9.com','Novi Sad',1), 
(13,'Comtrade','Enterprise software and infrastructure','https://comtrade360.com','Beograd',1), 
(14,'Nordeus','Game development','https://nordeus.com','Beograd',1);

insert into students (user_id, firt_name, last_name, email, phone, birth_date, address) values
(15,'Marko','Marković','marko.markovic@unibl.org','065111111','2002-03-15','Banja Luka'), 
(16,'Ana','Anić','ana.anic@unibl.org','065111112','2001-07-22','Prijedor'), 
(17,'Petar','Petrović','petar.petrovic@unibl.org','065111113','2002-01-10','Doboj'), 
(18,'Nikola','Nikolić','nikola.nikolic@unibl.org','065111114','2001-05-09','Bijeljina'), 
(19,'Milica','Milić','milica.milic@unibl.org','065111115','2003-06-20','Banja Luka'), 
(20,'Jovana','Jovanović','jovana.jovanovic@unibl.org','065111116','2002-12-11','Trebinje'), 
(21,'Stefan','Stefanović','stefan.stefanovic@unibl.org','065111117','2001-02-02','Gradiška'), 
(22,'Maja','Majić','maja.majic@unibl.org','065111118','2002-10-18','Prnjavor'), 
(23,'Ivan','Ivanić','ivan.ivanic@unibl.org','065111119','2003-04-25','Laktaši'),
(24,'Sara','Sarić','sara.saric@unibl.org','065111120','2002-09-08','Banja Luka');




insert into internships (company_id, name, description, tehnology, period_from, period_to, conditions, places) values
(1,'Java Backend Intern',
'Razvoj REST servisa i enterprise aplikacija.',
'Java,Spring Boot,MySQL,Docker,Git,REST',
'2026-07-01','2026-09-30',
'Poznavanje Java OOP i baza podataka.',3),

(1,'Frontend Angular Intern',
'Razvoj enterprise frontend aplikacija.',
'Angular,TypeScript,HTML,CSS,REST,Git',
'2026-07-01','2026-09-30',
'Osnove JavaScript i web razvoja.',2),

(2,'.NET Developer Intern',
'Razvoj poslovnih sistema.',
'C#,.NET,SQL Server,Entity Framework,Git',
'2026-06-15','2026-09-15',
'Osnovno znanje C#.',2),

(3,'Telecom Software Intern',
'Backend sistemi za telekomunikacije.',
'Java,Spring,Kafka,Oracle SQL,Docker',
'2026-07-01','2026-10-01',
'Poželjno znanje Java.',2),

(4,'Cloud Engineering Intern',
'Cloud native development.',
'AWS,Java,Spring Boot,Kubernetes,Docker',
'2026-07-01','2026-09-30',
'Osnove backend razvoja.',2),

(5,'QA Automation Intern',
'Automatsko testiranje enterprise sistema.',
'Selenium,Java,JUnit,Postman,SQL',
'2026-06-01','2026-08-31',
'Poznavanje testiranja softvera.',2),

(6,'React Intern',
'Razvoj modernih SPA aplikacija.',
'React,TypeScript,Node.js,REST,Git',
'2026-07-01','2026-09-30',
'Poznavanje JavaScript.',3),

(7,'DevOps Intern',
'CI/CD i cloud deployment.',
'Azure,Docker,Kubernetes,Jenkins,Linux',
'2026-07-01','2026-10-01',
'Linux i mreže.',2),

(8,'Data Engineering Intern',
'Big data obrada i ETL pipeline.',
'Python,SQL,Apache Spark,Airflow',
'2026-06-15','2026-09-15',
'SQL i Python.',2),

(9,'Cyber Security Intern',
'Security monitoring i analiza.',
'Linux,SIEM,Networking,Python',
'2026-07-01','2026-09-01',
'Osnove mreža.',2),

(10,'Game Developer Intern',
'Razvoj gaming funkcionalnosti.',
'C++,Unity,C#,Git',
'2026-06-01','2026-08-31',
'Osnove programiranja.',2);


insert into cv(student_id,summary) values
(1,'Student softverskog inženjerstva zainteresovan za backend razvoj.'),
(2,'Frontend developer entuzijasta.'),
(3,'Student zainteresovan za DevOps.'),
(4,'Backend Java developer.'),
(5,'QA automation enthusiast.'),
(6,'Cloud systems student.'),
(7,'Data engineering student.'),
(8,'React frontend student.'),
(9,'Cyber security enthusiast.'),
(10,'Game development enthusiast.');



