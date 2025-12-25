# Tea Maker Application

A Java desktop application simulating a tea maker machine, developed as a course project for **SE3317 – Software Design and Architecture**.  
The project demonstrates core design patterns (MVC, State, Observer, Decorator) integrated with a MySQL database and a Swing-based GUI.

---

## Table of Contents

- [Features](#features)
- [Design Patterns](#design-patterns)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Setup & Configuration](#setup--configuration)
- [Running the Application](#running-the-application)
- [Database Schema](#database-schema)

---

## Features

- Simulates a tea maker machine with real state transitions (Empty → Idle → Making Tea / Boiling Water → Done)
- Tracks daily and monthly cup consumption via a MySQL database
- Displays health warnings when daily cup count exceeds a threshold (Decorator Pattern)
- Visual LED indicators for each machine state
- Reset functionality to return to initial state

---

## Design Patterns

### MVC (Model-View-Controller)
| Layer | Class | Responsibility |
|---|---|---|
| Model | `TeaMaker`, `CupRecord` | Domain logic, state, database interaction |
| View | `TeaMakerView` | Swing GUI, LED indicators, message area |
| Controller | `TeaMakerController` | Button listeners, user input handling |

### State Pattern
Controls machine behavior based on the current operational state.

```
EmptyState → (FILLED button) → IdleState
IdleState  → (START button)  → TeaState (Making Tea) → DoneState
IdleState  → (BOIL WATER)    → BoilingWaterState     → DoneState
Any State  → (RESET button)  → EmptyState
```

**Classes:** `MachineState` (interface), `EmptyState`, `IdleState`, `TeaState`, `BoilingWaterState`, `DoneState`

### Observer Pattern
Decouples the model from the view. When the `TeaMaker` model changes state, registered observers are notified and update the GUI automatically.

**Classes:** `StateObserver` (interface), `ViewObserver`

### Decorator Pattern
Dynamically adds health warnings to the status message when the daily cup count reaches or exceeds 10.

```
BasicMessage  ──wrapped by──▶  HealthWarningDecorator
```

**Classes:** `MessageComponent` (interface), `BasicMessage`, `MessageDecorator`, `HealthWarningDecorator`

---

## Project Structure

```
TeaMakerApp/
├── config/
│   ├── db.properties.example   # Copy this to db.properties and fill in your credentials
│   └── db.properties           # Your local DB credentials (git-ignored, never commit)
├── libs/
│   └── mysql-connector-j-9.3.0.jar
└── src/
    ├── Main.java
    ├── controller/
    │   └── TeaMakerController.java
    ├── database/
    │   └── DatabaseManager.java
    ├── decorator/
    │   ├── BasicMessage.java
    │   ├── HealthWarningDecorator.java
    │   ├── MessageComponent.java
    │   └── MessageDecorator.java
    ├── model/
    │   ├── CupRecord.java
    │   └── TeaMaker.java
    ├── observer/
    │   ├── StateObserver.java
    │   └── ViewObserver.java
    ├── state/
    │   ├── MachineState.java
    │   ├── EmptyState.java
    │   ├── IdleState.java
    │   ├── TeaState.java
    │   ├── BoilingWaterState.java
    │   └── DoneState.java
    └── view/
        └── TeaMakerView.java
```

---

## Requirements

- Java 11 or higher
- MySQL 8.x
- `mysql-connector-j-9.3.0.jar` (already included in `libs/`)

---

## Setup & Configuration

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/TeaMakerApp.git
cd TeaMakerApp
```

### 2. Configure database credentials

```bash
cp config/db.properties.example config/db.properties
```

Open `config/db.properties` and set your MySQL credentials:

```properties
DB_URL=jdbc:mysql://localhost:3306/teaMakerDB
DB_USER=root
DB_PASSWORD=your_password_here
```

> **Note:** `config/db.properties` is listed in `.gitignore` and will never be committed.

### 3. Ensure MySQL is running

The application automatically creates the `teaMakerDB` database and the `cup_records` table on first run.

---

## Running the Application

### From an IDE (IntelliJ IDEA / Eclipse)

1. Open the project root as a Java project.
2. Add `libs/mysql-connector-j-9.3.0.jar` to the project classpath.
3. Set the **working directory** to the project root (so `config/db.properties` is resolvable).
4. Run `Main.java`.

### From the command line

```bash
# Compile
javac -cp "libs/mysql-connector-j-9.3.0.jar" -sourcepath src -d out src/Main.java

# Run (working directory must be the project root)
java -cp "out:libs/mysql-connector-j-9.3.0.jar" Main
```

> On Windows replace `:` with `;` in the classpath separator.

---

## Database Schema

```sql
CREATE DATABASE IF NOT EXISTS teaMakerDB;

CREATE TABLE IF NOT EXISTS cup_records (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    cups_count   INT  NOT NULL,
    record_date  DATE NOT NULL
);
```

A new row is inserted each time a tea or boiling-water cycle completes successfully.
