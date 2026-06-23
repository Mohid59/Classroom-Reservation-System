# Classroom Reservation System

**GitHub Repository:** https://github.com/Mohid59/Classroom-Reservation-System

A Java desktop application that lets a university manage classrooms and book them
for lectures, labs, and events — without double booking the same room.

## Student Info

| Field | Detail |
|-------|--------|
| Name | Mohid Saleem |
| Roll Number | L1F22BSSE0006 |
| Course | Software Construction & Development |

## Project Description

The Classroom Reservation System is a Swing-based desktop app backed by a MySQL
database. Users log in, browse and manage classrooms, and make reservations for a
specific date and time. The system checks availability and **prevents double
booking** of the same room for overlapping time slots. Admins and normal users
log in through the same screen; their role is detected automatically.

The project is built to clearly demonstrate core Object-Oriented Programming (OOP)
concepts: classes & objects, encapsulation, abstraction, inheritance (two levels),
polymorphism, method overriding, and method overloading.

## Features

- Login system (username + password)
- Dashboard showing the logged-in user and role
- Classroom management (Add / Update / Delete / Show All)
- Search classrooms by name **or** by minimum capacity
- Make reservations (book / cancel / view history)
- Check availability before booking
- **Prevents double booking** of overlapping time slots
- Input validation on every form
- Report generation (text summary of all reservations)
- Exception handling everywhere (try-with-resources; never crashes)

## Technologies

- Core Java (JDK 17+)
- Java Swing (GUI)
- MySQL (database)
- JDBC with `mysql-connector-j` (database connector JAR)
- Plain Java project (no Maven / Gradle)

## Project Structure

```
src/
 ├─ app/Main.java                  Entry point (launches LoginForm on the EDT)
 ├─ database/DatabaseConnection.java  JDBC connection (URL/USER/PASS at top)
 ├─ model/Person.java              Abstract base class (abstract getRole())
 ├─ model/User.java                Extends Person (two constructors = overloading)
 ├─ model/Admin.java               Extends User (overrides getRole())
 ├─ model/Classroom.java           Classroom data class
 ├─ model/Reservation.java         Reservation data class
 ├─ controller/AuthManager.java    Login -> returns Person (polymorphism)
 ├─ controller/ClassroomManager.java  CRUD + overloaded searchClassroom()
 ├─ controller/ReservationManager.java  Availability + double-booking block
 ├─ controller/ReportManager.java  Builds the text report (reuses ReservationManager)
 ├─ view/LoginForm.java            Login window
 ├─ view/DashboardForm.java        Main window with tabs + report + logout
 ├─ view/ClassroomPanel.java       Classroom table + form
 ├─ view/ReservationPanel.java     Reservation table + form
 └─ utilities/Validator.java       Input helpers (overloaded isValidNumber())
sql/
 └─ schema.sql                     Creates the database, tables, and sample data
README.md
.gitignore
```

## Installation Steps

1. **Create the database**
   Open MySQL Workbench (or the MySQL command line) and run the whole file
   `sql/schema.sql`. This creates `classroom_db`, the three tables, and sample data.

2. **Set your MySQL password**
   Open `src/database/DatabaseConnection.java` and change the `PASS` value to your
   own MySQL root password (default in the file is `root`).

3. **Add the connector JAR**
   In IntelliJ: `File > Project Structure > Libraries > +` and add the
   `mysql-connector-j` JAR. (You add this yourself.)

4. **Run the app**
   Run `src/app/Main.java`. The login window appears.

## Default Logins

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| mohid | user123 | USER |

## Screenshots

### Dashboard (logged in as admin)

![Dashboard](screenshots/dashboard.png)

### Classrooms tab

![Classrooms](screenshots/classrooms.png)

### Reservations tab

![Reservations](screenshots/reservations.png)

## OOP Concepts Used

| Concept | Where |
|---------|-------|
| Classes & Objects | All model/controller/view classes |
| Encapsulation | Private fields + getters/setters in model classes |
| Abstraction | `Person` is abstract with abstract `getRole()` |
| Inheritance | `User extends Person`; `Admin extends User` (two levels) |
| Polymorphism | `AuthManager.login()` returns a `Person` (really Admin or User) |
| Method Overriding | `getRole()`, `toString()` |
| Method Overloading | `searchClassroom(String)` / `searchClassroom(int)`; `Validator.isValidNumber(...)`; `User`'s two constructors |

## Future Enhancements

- Hash passwords instead of storing plain text
- Role-based permissions (only admins can delete classrooms)
- Email confirmation for bookings
- Calendar/timetable view of reservations
- Export reports to PDF or CSV
