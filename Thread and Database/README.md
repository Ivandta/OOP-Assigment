# Inventory Stock Manager (Manajemen Stok Barang)

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-58FFD8?style=flat-square)
![MySQL](https://img.shields.io/badge/Database-MySQL%20%2F%20MariaDB-4479A1?style=flat-square&logo=mysql&logoColor=white)
![JDBC](https://img.shields.io/badge/Driver-JDBC-6DB33F?style=flat-square)
![OOP](https://img.shields.io/badge/Architecture-OOP%20%26%20DAO-8250DF?style=flat-square)
![Thread](https://img.shields.io/badge/Concurrency-Multithreading-0078D4?style=flat-square)

**Manajemen Stok Barang** is a simple desktop CRUD application built with **Java Swing**, **JDBC (MySQL/MariaDB)**, the **DAO (Data Access Object)** pattern, and **Multithreading** for the Object Oriented Programming (OOP) course.

**Author:** Mohammad Ivan Andita  
**Student ID (NIM):** F1D02510076

## Overview

This application allows users to easily manage store inventory through a desktop interface—supporting adding (`INSERT`), viewing (`SELECT`), updating (`UPDATE`), and deleting (`DELETE`) items in the `toko_db` database.

All database operations run off the *Event Dispatch Thread (EDT)* using background `Thread` instances so the interface stays responsive and never freezes, then safely update the `JTable` and status label via `SwingUtilities.invokeLater(...)`.

## Screenshots

<div align="center">

### 1. Initial GUI View (Read Data)
<img src="screenshot/1.Tampilan%20awal%20GUI.png" alt="Initial GUI View" width="700"/>

---

### 2. Saving Process (Background Thread & Disabled Buttons)
<img src="screenshot/2.Saving.png" alt="Saving Process" width="700"/>

---

### 3. Insert Result (Create)
<img src="screenshot/3.Insert%20GUI.png" alt="Insert Result" width="700"/>

---

### 4. Updating Process (Background Thread & Disabled Buttons)
<img src="screenshot/4.Updating.png" alt="Updating Process" width="700"/>

---

### 5. Update Result (Update)
<img src="screenshot/5.Update%20GUI.png" alt="Update Result" width="700"/>

---

### 6. Deleting Process (Background Thread & Disabled Buttons)
<img src="screenshot/6.Deleting.png" alt="Deleting Process" width="700"/>

---

### 7. Delete Result (Delete)
<img src="screenshot/7.Delete%20GUI.png" alt="Delete Result" width="700"/>

---

### 8. Database After Insert
<img src="screenshot/8.Tampilan%20db%20setelah%20insert.png" alt="Database After Insert" width="550"/>

---

### 9. Database After Update
<img src="screenshot/9.Tampilan%20db%20setelah%20update.png" alt="Database After Update" width="550"/>

---

### 10. Database After Delete
<img src="screenshot/10.Tampilan%20db%20setelah%20delete.png" alt="Database After Delete" width="550"/>

</div>

## Features

* **Full CRUD with JDBC & DAO**: Add, display, update, and delete inventory items (`nama_barang`, `harga`, `stok`) using `PreparedStatement` and `ResultSet`.
* **Transaction Management**: Every write operation (`INSERT`, `UPDATE`, `DELETE`) uses manual transactions (`setAutoCommit(false)`, `commit()`, and `rollback()`) to maintain data integrity.
* **Multithreading (`DB on a thread > invokeLater > UI/GUI`)**: All SQL queries execute on background threads and push UI updates back to the *Event Dispatch Thread* through `SwingUtilities.invokeLater`.
* **GUI Thread Feedback**: When an action button is clicked, all buttons are temporarily disabled and the status label shows progress (`"Loading..."`, `"Saving..."`, `"Updating..."`, `"Deleting..."`).
* **Input Validation**: Prevents empty item names and ensures price and stock fields contain valid numeric values.

## Project Structure

```text
Thread and Database/
├── database/
│   └── toko_db.sql                     # Database schema & initial seed data
├── lib/
│   └── mysql-connector-j-26.10.0.jar   # MySQL JDBC Driver
├── screenshot/
│   ├── 1.Tampilan awal GUI.png
│   ├── 2.Saving.png
│   ├── 3.Insert GUI.png
│   ├── 4.Updating.png
│   ├── 5.Update GUI.png
│   ├── 6.Deleting.png
│   ├── 7.Delete GUI.png
│   ├── 8.Tampilan db setelah insert.png
│   ├── 9.Tampilan db setelah update.png
│   └── 10.Tampilan db setelah delete.png
├── src/
│   ├── Barang.java                     # Item entity model
│   ├── BarangDAO.java                  # CRUD operations (PreparedStatement, Transaction, ResultSet)
│   ├── KoneksiDB.java                  # JDBC MySQL connection config
│   └── StokBarangApp.java              # Swing GUI + Thread & invokeLater (main)
├── .gitignore
└── README.md
```

## Object-Oriented Design

1. **`KoneksiDB.java`**: Centralizes JDBC connection settings (`URL`, `USER`, `PASS`) for the `toko_db` database.
2. **`Barang.java`**: Represents the item entity (`id`, `namaBarang`, `harga`, `stok`) with encapsulation and getters.
3. **`BarangDAO.java`**: Isolates all SQL queries, `PreparedStatement` bindings, `ResultSet` mapping, and manual transactions from the UI layer.
4. **`StokBarangApp.java`**: Handles the Swing UI, form validation, button event handlers, background `Thread` execution, and thread-safe GUI updates via `SwingUtilities.invokeLater`.

## Database Schema

The database used is **`toko_db`** with the **`barang`** table ([database/toko_db.sql](database/toko_db.sql)):

```sql
CREATE DATABASE IF NOT EXISTS toko_db;
USE toko_db;

CREATE TABLE IF NOT EXISTS barang (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_barang VARCHAR(100) NOT NULL,
    harga INT NOT NULL,
    stok INT NOT NULL
);

INSERT INTO barang (nama_barang, harga, stok) VALUES
('Indomie Goreng', 3500, 50),
('Aqua Botol 600ml', 4000, 35),
('Kopi Kapal Api', 2500, 40),
('Beras 5kg', 72000, 12),
('Sepatu Ivan', 100000, 1);
```

## Requirements

* **Java Development Kit (JDK)** 17 or newer
* **MySQL / MariaDB** server (e.g., via XAMPP)
* **MySQL Connector/J** (`mysql-connector-j-26.10.0.jar`)

## How to Run

### 1. Database Setup

1. Start your MySQL or MariaDB server.
2. Import [database/toko_db.sql](database/toko_db.sql) using HeidiSQL, phpMyAdmin, or the MySQL CLI.

### 2. JDBC Driver Configuration

1. Make sure `mysql-connector-j-26.10.0.jar` is placed inside the `lib/` folder.
2. In **VS Code**, add the `.jar` file under **JAVA PROJECTS > Referenced Libraries**.
3. Update `URL`, `USER`, and `PASS` in `src/KoneksiDB.java` if your local MySQL credentials differ.

### 3. Compile and Run (Terminal / CMD)

From inside the `Thread and Database/` folder:

```bat
javac -cp "lib\*" -d bin src\*.java
java -cp "bin;lib\*" StokBarangApp
```

Alternatively, open `src/StokBarangApp.java` in VS Code and click **Run**.