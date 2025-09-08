Smart Task Scheduler

A JavaFX-based desktop application that helps you manage tasks efficiently using priority queues. Tasks are sorted by priority and deadline, with filtering, reminders, and JSON-based persistence.

Features
Add tasks with title, priority (1-10), and deadline
Priority-based sorting using PriorityQueue
View all tasks in a sorted list

Filter tasks:
High priority (≥ 8)
Today’s tasks
Delete tasks
Reminders in console when tasks are due
Save & load tasks using tasks.json with Gson
Modern JavaFX GUI

🖼 Screenshots
<img width="1919" height="505" alt="image" src="https://github.com/user-attachments/assets/96323dbd-2bdf-4a36-b97e-8e960b5f274a" />



📁 Project Structure
SmartTaskScheduler/
├─ src/
│  ├─ model/Task.java
│  ├─ manager/TaskManager.java
│  ├─ util/JsonUtil.java
│  └─ app/TaskSchedulerApp.java
├─ lib/
│  └─ gson-2.11.0.jar
├─ javafx-sdk-21.0.8/ (JavaFX SDK)
└─ README.md

Prerequisites
Java 17+
JavaFX SDK 21.0.8
Gson 2.11.0

 Setup & Run (Windows / PowerShell)
1. Compile
javac --module-path "C:\Users\hegdn\OneDrive\Desktop\SmartTaskScheduler\openjfx-21.0.8_windows-x64_bin-sdk\javafx-sdk-21.0.8\lib" --add-modules javafx.controls -cp ".;lib\gson-2.11.0.jar" -d out src\model\Task.java src\manager\TaskManager.java src\util\JsonUtil.java src\app\TaskSchedulerApp.java

2. Run
java --module-path "C:\Users\hegdn\OneDrive\Desktop\SmartTaskScheduler\openjfx-21.0.8_windows-x64_bin-sdk\javafx-sdk-21.0.8\lib" --add-modules javafx.controls -cp "out;lib\gson-2.11.0.jar" app.TaskSchedulerApp

 How to Use
Add Task: Enter title, select priority & deadline → click Add Task
View Tasks: Sorted by priority & deadline
Delete Task: Select in list → click Delete Selected
Filter Tasks: Click High Priority or Today’s Tasks
Save Tasks: Click Save Tasks → writes to tasks.json
Load Tasks: Automatically loaded on app startup
Reminders: Console notifications at task deadlines

Dependencies
JavaFX 21.0.8
Gson 2.11.0

 Future Enhancements
Desktop notification pop-ups for reminders
Edit tasks functionality
Color-coded priorities for easy visualization
Database integration (SQLite/MySQL) for persistent storage

Author
Nagaraj Krishna Hegde
