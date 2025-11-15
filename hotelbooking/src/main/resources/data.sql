insert into Hotel(hotel_id,name,email_id,phone_number,location_name,hotel_manager) values(501,'AKASA','akasa@gmail.com','9988776655','Hyderabad','Ram');
insert into Hotel(hotel_id,name,email_id,phone_number,location_name,hotel_manager) values(502,'COSRICO','cosrico@gmail.com','9876543210','Bangalore','Sheela');
insert into Hotel(hotel_id,name,email_id,phone_number,location_name,hotel_manager) values(503,'Basillus','basillus@gmail.com','9123456780','Chennai','Swamy');
insert into Hotel(hotel_id,name,email_id,phone_number,location_name,hotel_manager) values(504,'Radisson','radisson@gmail.com','9753124680','Mumbai','Sherma');



insert into Room(room_id,type_of,price_per_night,is_Available,hotel_id) values(1,'AC',2000,'No',501);
insert into Room(room_id,type_of,price_per_night,is_Available,hotel_id) values(2,'NONAC',1500,'false',502);
insert into Room(room_id,type_of,price_per_night,is_Available,hotel_id) values(3,'AC',2000,'false',503);
insert into Room(room_id,type_of,price_per_night,is_Available,hotel_id) values(4,'AC',2000,'false',504);

insert into Users(user_id,name,email_id,contact,password,user_role) values(1,'Vinay','vinay@gmail.com','8074955473','xyz123','Admin');
insert into Users(user_id,name,email_id,contact,password,user_role) values(101,'Vikram','vikram@gmail.com','8877665432','abc123','customer');
insert into Users(user_id,name,email_id,contact,password,user_role) values(102,'Sheela','Sheela@gmail.com','8981428378','zvz123','customer');
insert into Users(user_id,name,email_id,contact,password,user_role) values(103,'sadhik','sadhik@gmail.com','8752144732','akc124','customer');
insert into Users(user_id,name,email_id,contact,password,user_role) values(104,'Vishal','vishal@gmail.com','8892145672','anmo124','customer');

insert into Booking(booking_id,check_in,check_out,total_price,status,user_id,room_id,hotel_id) values(300,'15-05-2023','16-05-2023',2000,'confirmed',101,1,501);
insert into Booking(booking_id,check_in,check_out,total_price,status,user_id,room_id,hotel_id) values(301,'18-05-2023','19-05-2023',1500,'confirmed',102,2,502);
insert into Booking(booking_id,check_in,check_out,total_price,status,user_id,room_id,hotel_id) values(302,'20-05-2023','21-05-2023',2000,'confirmed',103,3,503);
insert into Booking(booking_id,check_in,check_out,total_price,status,user_id,room_id,hotel_id) values(303,'21-05-2023','22-05-2023',2000,'confirmed',104,4,504);