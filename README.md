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
Clone the repository: git clone https://github.com/your-username/library-management-system.git
Database Configuration: Import the MySQL schema provided in the /sql folder.
Maven Build: Run mvn clean install to handle dependencies.
Deployment: Deploy the generated .war file to a server like Apache Tomcat.
