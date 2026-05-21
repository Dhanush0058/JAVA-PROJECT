# Quiz System

A Java-based desktop application for managing and taking quizzes with user authentication, admin dashboard, and leaderboard features.

## Features

- **User Authentication**: Registration and login system
- **Admin Dashboard**: Manage questions, view users, and monitor system activity
- **Quiz Taking**: Interactive quiz interface with immediate feedback
- **Leaderboard**: View top performers
- **Score Management**: Track user scores and quiz history
- **Database Integration**: MySQL backend for data persistence

## Prerequisites

- **Java**: JDK 8 or higher
- **MySQL**: MySQL Server (running locally or remotely)
- **MySQL JDBC Driver**: mysql-connector-j-9.7.0.jar (included in project)

## Installation & Setup

### 1. Database Setup

Create the database and required tables:

```sql
CREATE DATABASE quiz_system;
USE quiz_system;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    email VARCHAR(100)
);

CREATE TABLE admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE questions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    question VARCHAR(500) NOT NULL,
    option1 VARCHAR(200),
    option2 VARCHAR(200),
    option3 VARCHAR(200),
    option4 VARCHAR(200),
    correct_option INT
);

CREATE TABLE scores (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    quiz_id INT,
    score INT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

### 2. Update Database Credentials

Edit `DBConnection.java` and update the connection details:

```java
static final String URL = "jdbc:mysql://localhost:3306/quiz_system";
static final String USER = "root";           // Your MySQL username
static final String PASSWORD = "root";       // Your MySQL password
```

### 3. Compile the Project

```powershell
cd c:\Users\dhanu\OneDrive\Desktop\QuizSystem
javac -cp ".;mysql-connector-j-9.7.0.jar" *.java
```

### 4. Run the Application

```powershell
java -cp ".;mysql-connector-j-9.7.0.jar" Main
```

## Project Structure

```
QuizSystem/
├── Main.java                    # Entry point
├── LoginFrame.java              # User login GUI
├── RegisterFrame.java           # User registration GUI
├── LoginUser.java               # User login logic
├── RegisterUser.java            # User registration logic
├── AdminLoginFrame.java         # Admin login GUI
├── AdminDashboardFrame.java     # Admin dashboard GUI
├── DashboardFrame.java          # User dashboard GUI
├── QuizFrame.java               # Quiz interface
├── Quiz.java                    # Quiz logic
├── AddQuestionFrame.java        # Add questions (Admin)
├── DeleteQuestionFrame.java     # Delete questions (Admin)
├── ViewUsersFrame.java          # View all users (Admin)
├── ViewScoresFrame.java         # View scores
├── LeaderboardFrame.java        # Leaderboard GUI
├── Leaderboard.java             # Leaderboard logic
├── DBConnection.java            # Database connection manager
├── mysql-connector-j-9.7.0.jar  # MySQL JDBC driver
└── lib/                         # Additional libraries
```

## Usage

### User Workflow

1. **Register**: Create a new account
2. **Login**: Enter username and password
3. **Dashboard**: View available quizzes and scores
4. **Take Quiz**: Answer questions and get results
5. **View Leaderboard**: See top performers

### Admin Workflow

1. **Admin Login**: Enter admin credentials
2. **Dashboard**: Manage questions and users
3. **Add Questions**: Create new quiz questions
4. **Delete Questions**: Remove questions
5. **View Users**: See all registered users

## Troubleshooting

### ClassNotFoundException: com.mysql.cj.jdbc.Driver

**Solution**: Use the correct jar filename in the command:
```powershell
java -cp ".;mysql-connector-j-9.7.0.jar" Main
```

### Connection Refused Error

**Checks**:
- Verify MySQL Server is running
- Confirm database credentials in `DBConnection.java`
- Check if database `quiz_system` exists
- Ensure port 3306 is accessible

### NullPointerException

**Cause**: Database connection failed
- Check MySQL credentials
- Verify database is accessible
- Review MySQL error logs

### GUI Not Appearing

- Ensure you're running with the correct jar file
- Check for error messages in console
- Verify Java version is 8 or higher

## Default Admin Credentials

To log in as admin, you need to insert admin credentials in the database:

```sql
INSERT INTO admin (username, password) VALUES ('admin', 'admin123');
```

## Common Commands

**Clean compiled files**:
```powershell
Remove-Item *.class
```

**Recompile and run**:
```powershell
javac -cp ".;mysql-connector-j-9.7.0.jar" *.java; java -cp ".;mysql-connector-j-9.7.0.jar" Main
```

## Dependencies

- **Java Swing**: For GUI (built-in)
- **java.sql**: For database operations (built-in)
- **MySQL Connector/J 9.7.0**: For MySQL connectivity (included)

## Screen shots
<img width="777" height="569" alt="Screenshot 2026-05-17 102758" src="https://github.com/user-attachments/assets/260fe79b-e8d1-46ec-bb7c-7535a07007e0" />
<img width="663" height="510" alt="Screenshot 2026-05-17 102748" src="https://github.com/user-attachments/assets/54eea8f6-bc76-4e76-88f4-2f13da1f46f6" />
<img width="564" height="430" alt="Screenshot 2026-05-17 102740" src="https://github.com/user-attachments/assets/29e8cbfd-d31f-4b8d-878b-36f6dad8c3cd" />
<img width="597" height="418" alt="Screenshot 2026-05-17 102257" src="https://github.com/user-attachments/assets/85dac57a-9908-46ab-85ff-7946b75a1bde" />
<img width="490" height="428" alt="Screenshot 2026-05-17 102239" src="https://github.com/user-attachments/assets/275cc9a3-56a6-439a-8e46-e3119cd21f2c" />


## License

This project is open source.

## Support

For issues or questions, check the error messages in the console and verify:
1. MySQL is running
2. Database credentials are correct
3. All `.java` files are compiled
4. Correct jar file is specified in classpath
