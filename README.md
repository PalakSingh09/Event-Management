# 🎉 Event Registration & Attendance Management System

A console-based Java application built using **Core Java, JDBC, and MySQL** that allows administrators to manage events and participant registrations.

---

## 📌 Project Description

This system allows:

- Admin to create events
- View all events
- Delete events
- Register participants for events
- Mark attendance for registered participants

The project follows a layered architecture using:

- DTO (Data Transfer Object)
- DAO Interface
- DAO Implementation
- Service Layer
- DB Utility Class
- Main Class (Menu Driven)

---

## 🏗️ Project Architecture

```
event-management/
│
├── dto/
│   └── Event.java
│
├── dao/
│   ├── EventDAO.java
│   └── EventDAOImpl.java
│
├── service/
│   └── EventService.java
│
├── util/
│   └── DBConnection.java
│
├── main/
│   └── EventApp.java
│
└── database.sql
```

---

## 🗄️ Database Setup

### Step 1: Create Database

```sql
CREATE DATABASE event_db;
USE event_db;

CREATE TABLE events (
    id INT PRIMARY KEY AUTO_INCREMENT,
    event_name VARCHAR(100) NOT NULL,
    event_date DATE NOT NULL,
    venue VARCHAR(100),
    registered_count INT DEFAULT 0
);

CREATE TABLE registrations (
    reg_id INT PRIMARY KEY AUTO_INCREMENT,
    event_id INT,
    participant_name VARCHAR(100),
    attended BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE
);
```

---

## 🔌 JDBC Configuration

Update `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/event_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

Make sure MySQL is running before executing the program.

---

## 📦 Required Dependency

Add MySQL Connector JAR:

For non-Maven project:
- Download `mysql-connector-j-8.x.x.jar`
- Add it to project classpath

For Maven:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.3.0</version>
</dependency>
```

---

## ▶️ How to Run (VS Code / Terminal)

### Compile:

```bash
javac -d bin src/util/*.java src/dto/*.java src/dao/*.java src/service/*.java src/main/*.java
```

### Run:

```bash
java -cp bin main.EventApp
```

---

## 🖥️ Sample Menu Output

```
===== Event Management =====
1. Create Event
2. View Events
3. Delete Event
4. Register Participant
5. Mark Attendance
6. Exit
```

---

## 🎯 Features

✔ Create new events  
✔ View all events  
✔ Delete events  
✔ Register participants  
✔ Mark attendance  
✔ Foreign key relationship  
✔ Auto-increment IDs  
✔ Uses PreparedStatement  
✔ Uses Try-With-Resources  

---

## 🧠 Concepts Covered

- JDBC Architecture
- DAO Design Pattern
- DTO Pattern
- Layered Architecture
- PreparedStatement vs Statement
- Exception Handling
- MySQL Foreign Keys
- Auto Increment Fields

---

## 📚 Technologies Used

- Java (Core Java)
- JDBC
- MySQL
- VS Code / Any Java IDE

---

## 👩‍💻 Author

Developed as a practice project for learning:
- Java backend structure
- Database connectivity
- Real-world CRUD operations

---

## 🚀 Future Enhancements

- Admin login authentication
- Search event by name
- Limit maximum participants
- Export attendance report
- GUI version using JavaFX

---

