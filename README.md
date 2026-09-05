# Hospital-Queue-Management-System
Hospital Queue Management System Description

🏥 Hospital Queue Management System

A Java-based Hospital Queue Management System designed to efficiently manage and prioritize patients using Queue and Priority Queue data structures.

The system demonstrates how data structures can be applied to a real-world healthcare scenario where emergency patients need immediate attention while regular patients are processed fairly.

📌 Project Overview

In a hospital environment, patients may have different levels of urgency. A simple first-come-first-served queue may not always be suitable because emergency patients require immediate attention.

This project implements a queue management system that:

Manages patients waiting for consultation
Prioritizes emergency patients
Processes regular patients in an organized manner
Demonstrates practical applications of Queue and Priority Queue
Simulates efficient patient scheduling and flow
✨ Features
👨‍⚕️ Add patients to the queue
🏥 Manage regular patients using a Queue
🚨 Prioritize emergency patients using a Priority Queue
🔄 Process patients in the appropriate order
📋 Display waiting patients
⚡ Efficient patient scheduling
🧠 Demonstrates real-world application of data structures
🛠️ Tech Stack
Technology	Purpose
Java	Application development
Queue	Managing regular patients
Priority Queue	Prioritizing emergency patients
🧠 Data Structures Used
1. Queue

A regular Queue follows the FIFO (First In, First Out) principle.

First Patient → Second Patient → Third Patient
      ↓
Processed First

This ensures that regular patients are generally handled in the order they arrive.

2. Priority Queue

A Priority Queue allows patients with higher priority to be processed before lower-priority patients.

For example:

Patient A → Normal
Patient B → Emergency
Patient C → Normal
Patient D → Emergency

The emergency patients are processed before normal-priority patients.

Emergency
    ↓
Emergency
    ↓
Normal
    ↓
Normal

This models the principle of triage, where urgent cases receive faster attention.

🔄 System Workflow
                Patient Arrives
                      ↓
              Determine Priority
                 ↙         ↘
          Emergency        Regular
              ↓               ↓
       Priority Queue       Queue
              ↓               ↓
              └───────┬───────┘
                      ↓
              Process Patient
                      ↓
              Remove from Queue
🏗️ Example

Suppose the following patients arrive:

Patient	Type	Priority
Patient A	Regular	Low
Patient B	Emergency	High
Patient C	Regular	Low
Patient D	Emergency	High

The system ensures that emergency cases receive priority while maintaining an organized queue for regular cases.

💻 Core Java Concepts

This project provides practical experience with:

Java Classes and Objects
Collections Framework
Queue
PriorityQueue
Generics
Methods
Conditional logic
Object-oriented programming
Data structure implementation
📂 Project Structure
Hospital-Queue-Management-System/
│
├── src/
│   ├── Patient.java
│   ├── HospitalQueue.java
│   └── Main.java
│
├── README.md
└── .gitignore

Update the file names above if your actual project uses different class names.

🚀 How to Run
1. Clone the Repository
git clone https://github.com/your-username/hospital-queue-management-system.git
2. Navigate to the Project
cd hospital-queue-management-system
3. Compile the Java Files
javac src/*.java
4. Run the Program
java -cp src Main

Alternatively, open the project in VS Code, IntelliJ IDEA, or Eclipse and run the Main.java file.

🎯 Learning Outcomes

Through this project, I gained practical understanding of:

Implementing queues in Java
Using PriorityQueue
Understanding FIFO behavior
Implementing priority-based scheduling
Applying data structures to real-world problems
Designing a simple Java-based management system
Understanding how scheduling algorithms can improve resource management
🔮 Future Improvements

The system can be extended with:

🖥️ Graphical User Interface using Java Swing or JavaFX
🗄️ Database integration
👨‍⚕️ Doctor availability management
🏥 Multiple department queues
📊 Patient statistics and reports
🔐 User/admin authentication
⏱️ Estimated waiting-time calculation
📱 Web-based interface
👩‍💻 Author

Sravanthi

B.Tech – Computer Science & Engineering (AI & ML)

⭐ Project Purpose

This project was developed as a practical implementation of Queue and Priority Queue data structures, demonstrating how fundamental DSA concepts can be applied to solve real-world problems such as hospital patient scheduling and queue management.
