🧑‍💼 Employee Database Management System

A simple Java-based Employee Management application using JDBC (MySQL Database).
This project allows you to add, update, delete, and view employee details via console or basic UI.

🚀 Features

Add new employee

Update employee details

Delete employee

View all employees

Search employees by ID

Database connection using JDBC

🧰 Technologies Used

Java (JDK 8 or higher)

MySQL Database

Eclipse IDE

MySQL Connector J (JDBC Driver)

📁 Project Structure
EmployeeDatabaseApp/
├── src/
│   ├── com/emp/
│   │   ├── DBConnection.java
│   │   ├── Employee.java
│   │   ├── EmployeeDAO.java
│   │   └── Main.java
├── lib/
│   └── mysql-connector-j-8.0.xx.jar
└── README.md

⚙️ Setup Instructions
1. Clone the Repository
git clone https://github.com/<your-username>/EmployeeDatabaseApp.git
cd EmployeeDatabaseApp

2. Open in Eclipse

Go to File → Import → Existing Projects into Workspace

Select your project folder

3. Add MySQL Connector JAR

Right-click project → Build Path → Configure Build Path

Go to Libraries → Add External JARs

Add: mysql-connector-j-8.0.xx.jar

Or keep it inside a lib/ folder and Add JARs... from there.

🛢️ Database Setup

Open MySQL and run:

CREATE DATABASE employee_db;
USE employee_db;

CREATE TABLE employees (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  department VARCHAR(100),
  salary DOUBLE
);


Update your DBConnection.java file:

private static final String URL = "jdbc:mysql://localhost:3306/employee_db?useSSL=false&allowPublicKeyRetrieval=true";
private static final String USER = "root";
private static final String PASSWORD = "root";

▶️ Run the Application

In Eclipse:

Right-click Main.java → Run As → Java Application

Or via terminal:

javac -cp .;lib/mysql-connector-j-8.0.xx.jar com/emp/*.java
java -cp .;lib/mysql-connector-j-8.0.xx.jar com.emp.Main

🧩 Common Issues

❌ java.sql.SQLException: No suitable driver found
✅ Fix: Add Class.forName("com.mysql.cj.jdbc.Driver"); in DBConnection.java
✅ Ensure mysql-connector-j.jar is in your classpath.

❌ NullPointerException at conn.createStatement()
✅ Fix: Connection failed — check your DB credentials and URL.

👨‍💻 Author

Chetan Sathe
📧 Email: 
chetansathe33@gmail.com
