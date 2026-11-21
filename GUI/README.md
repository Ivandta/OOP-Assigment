# College Task Manager (Java Swing & AWT)

A simple desktop application built with **Java Swing** and **AWT** to record, categorize, and track college assignment progress. This project was developed to fulfill the GUI exploration assignment for the Object-Oriented Programming (OOP) course.

---

## Author

* **Name:** Mohammad Ivan Andita
* **Student ID (NIM):** F1D02510076
* **Department:** Informatics Engineering, University of Mataram
* **Course:** Object-Oriented Programming (OOP)

---

## Key Features

* **Comprehensive Task Input:** Record task names, courses, priority levels, and task types (Individual/Group).
* **Automatic Priority Sorting:** Newly added tasks are automatically inserted into the table based on priority weight (**High → Medium → Low**).
* **Interactive Checklist:** Each task row in the table includes a checkbox to mark completed assignments directly.
* **Real-Time Status Bar:** Automatically calculates and updates the total number of tasks and completed tasks whenever data or checkbox states change.
* **Task Management:** Supports pressing **Enter** as a shortcut to add tasks, deleting a selected task, and clearing all tasks with a confirmation dialog.

---

## GUI Exploration Requirements

| Requirement | Implementation in Code |
| :--- | :--- |
| **Top-Level Container** | `JFrame` (`AplikasiTugas extends JFrame`) |
| **Intermediate Container** | `JPanel` (`panelUtara`, `panelForm`, `panelTombolAtas`, `panelBawah`, `panelAksi`), `JScrollPane` |
| **Atomic Component** | `JLabel`, `JTextField`, `JComboBox`, `JCheckBox`, `JButton`, `JTable` |
| **Layout Manager (AWT)** | `BorderLayout`, `GridLayout`, `FlowLayout` |
| **Event Listener** | `ActionListener` (override `actionPerformed`) & `TableModelListener` |

---

## How to Run

### Prerequisites
* Java Development Kit (JDK) version 8 or higher.

### Execution Steps
1. Clone this repository:
   ```bash
   git clone <your-repository-url>
   cd <your-repository-folder>
   ```
2. Compile the Java source file:
   ```bash
   javac AplikasiTugas.java
   ```
3. Run the application:
   ```bash
   java AplikasiTugas
   ```

---

## Project Structure

```text
.
├── AplikasiTugas.java
└── README.md
```
## Screenshot
![Application Screenshot](image.png)