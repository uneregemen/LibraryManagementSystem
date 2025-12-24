# MyLibrary Management System

**MyLibrary** is a professional desktop application developed using Java Swing and MySQL, designed to manage personal book collections. The system focuses on security and modularity, implementing a layered architecture to maintain a clean separation between application logic and database operations.

## 🛠 Technical Specifications & Architecture

* **Layered Design (MVC):** The application uses a modular architecture to ensure code maintainability and scalability.
* **Database-Centric Security:** All database interactions are executed via **Stored Procedures** and **Views**. This prevents SQL Injection vulnerabilities by ensuring the Java code does not execute raw SQL queries.
* **Automated Data Integrity:** The system features advanced relational logic, such as automatically removing an author record if their last associated book is deleted (Orphan Record Control).
* **Role-Based Access Control:** Secure authentication identifies users as either **Admin** (full CRUD privileges) or **User** (view-only and notifications).

## 🚀 Key Functionalities

* **Book & Author Management:** Full CRUD operations for managing titles, authors, release years, and ratings.
* **Smart Filtering & Analytics:**
    * **Top Rated:** Quick access to books with a rating of 4 or higher.
    * **Progress Tracking:** Dedicated lists for books currently being read or unread titles.
    * **Author Insights:** Automated views to identify prolific authors with multiple works in the library.
* **Automated Notifications:** Upon login, the system scans the database for wishlist items with release dates within the next 7 days and alerts the user.
* **Dynamic Media:** Integration of book cover images through stored directory paths for a visual library experience.

## 📊 Modeling & Standards

The project follows **IEEE 830-1998** standards for software requirements. The system architecture is documented through:
* **Use Case Diagrams** for actor interaction mapping.
* **Sequence Diagrams** for process flow logic.
* **Class Diagrams** for structural entity relationships.

## 💻 Tech Stack

* **Language:** Java SE 17
* **Database:** MySQL 8.0
* **GUI Framework:** Java Swing
* **IDE:** NetBeans IDE 20
* **Modeling:** Visual Paradigm