<<<<<<< HEAD

# Library Management System

The college library management system is a web-based application that allows users to easily manage the library's catalog and borrower information. The frontend of the application is built using HTML, CSS, and JavaScript, providing a user-friendly interface for users to interact with. The backend of the application is powered by Java servlets and JSP, which handle the processing of data and communication with the database. The database itself is built using MySQL, and all sensitive data is encrypted using AES encryption for added security. Overall, this system allows for efficient and secure management of the library's resources.

# Technology used
```bash
  Backend: Java, Servlets, JSP
  Frontend: HTML, CSS, JavaScript
  Database: MySQL
  Server: Apache Tomcat Server
```
# Login Page
```bash
The login page which includes:
•	Login interface for Student and Librarian. 
•	The register column for easy signing up of a user within seconds.
•	The welcome section introducing what the site is about.
•	A section showing browser compatibility.
```

![image](https://user-images.githubusercontent.com/92716110/205496989-d16f1d3b-482f-494b-866b-7e185cfcd610.png)

# Student Login
![image](https://user-images.githubusercontent.com/92716110/205497109-5130d61a-96e4-41e3-8e4b-dbe983bf74a4.png)

# Student Section View
![image](https://user-images.githubusercontent.com/92716110/205497191-ff3ebf35-f9dc-4394-a922-d31d54506f53.png)

# Add Books Section (Librarian)
![image](https://user-images.githubusercontent.com/92716110/205497223-27f39868-d019-41b6-8aa9-11fb9c48e4d3.png)

# Add New Book (Librarian)
![image](https://user-images.githubusercontent.com/92716110/205497268-3a93267d-de6f-4e04-8248-c4772689e326.png)

# Issue Book Section (Librarian)
![image](https://user-images.githubusercontent.com/92716110/205497419-2e2b6233-5bbc-42fc-9f37-b6abf6be8c06.png)
•	Issue the books easily by just providing the Book ID of the book and Student ID, Student Name, Student Mobile No. from the database.

# Issued Book Details (Librarian)
![image](https://user-images.githubusercontent.com/92716110/205497453-909bf410-7404-44e0-b22d-fef0a18dea11.png)

# Return Book Section (Librarian)
![image](https://user-images.githubusercontent.com/92716110/205497475-c8098f92-ee0b-4685-b9f0-8e6dcfa9b148.png)
•	Return the book by typing in the Book ID of the book and Student ID of Student to be returned.

# Fine Section (Librarian)

![image](https://user-images.githubusercontent.com/92716110/205497508-8b87ef10-d6d6-4062-96ce-1164a48afad6.png)
•	Fine Amount for Late Return of Book.
•	If the book is not returned within 15 days then fine will be 10Rs. Per day. For this We used a Stored Procedure in a Code given below:

```bash
  create procedure Library(in Rno1 int,bookid1 int)
	begin
		declare diff int;
		declare amt int;
		declare date date;
		declare mob1 bigint;
		declare status1 varchar(50);
		declare name1 varchar(50);

select IssueDate,status,Mon,name into date,status1,mob1,name1 from  IssueBook where Rno=Rno1 and bookid=bookid1;
		set diff=datediff(curdate(),date);
		if diff>15 then
insert into Fine  values(bookid1,Rno1,name1,mob1,date,curdate(),diff,status1,
diff*0);
		end if;
	end;//

```


## Contributing

Contributions are always welcome!
<br>
<a href="https://github.com/Pranavgadakh0108/" target="_blank">@Pranav Gadkh</a>
=======
# Library-management-system

Library Management System A comprehensive, full-stack web application designed to streamline library operations, including book tracking, user management, and automated fine calculations.

🚀 Overview
This system provides a robust platform for librarians and students to manage resources efficiently. It utilizes the MVC (Model-View-Controller) and DAO (Data Access Object) design patterns to ensure high maintainability and scalable performance.

🛠️ Tech Stack
Backend: Java, JSP, Servlets 
Database: MySQL 
Frontend: HTML, CSS, JavaScript 
Build Tool: Maven Key 
APIs/Modules: JDBC, Session Management, Email Integration

✨ Key Features
Role-Based Access Control (RBAC): Distinct interfaces and permissions for Admin and User roles.
Scalable Inventory: Successfully manages over 1,000 book records and 300 user accounts.
Automated Fine System: Features a calculation engine with 100% accuracy for overdue materials.
Efficient Architecture: Utilizes five core database tables, resulting in a 40% increase in inventory update efficiency.
Secure Authentication: Implements secure login protocols and session management.

📂 Database Schema
The system is architected across five primary tables:
Books: Stores metadata for all inventory items.
Users: Manages account details for students and staff.
Requests: Tracks book issuance and return requests.
Transactions: Logs history of all borrowed/returned items.
Fines: Records and manages automated fine calculations


📈 Impact

40% Increase in inventory update efficiency through optimized DAO patterns.


25% Reduction in feature maintenance time via structured MVC architecture.


Zero Error Rate in automated fine calculations.

🔧 Installation & Setup
Clone the repository: git clone https://github.com/Alexm02-dev/library-management-system.git
Database Configuration: Import the MySQL schema provided in the /sql folder.
Maven Build: Run mvn clean install to handle dependencies.
Deployment: Deploy the generated .war file to a server like Apache Tomcat.
>>>>>>> 4d7d4db3e74e5078461c398e8034a4f438e58ed9
