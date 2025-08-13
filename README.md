# Binary Search Tree Web Application

This is a full-stack web application built with Spring Boot that allows users to create, visualize, and store binary search trees (BSTs). This project was completed as a final project for a Data Structures and Algorithms course.

---
## ✨ Features

* **Create BSTs**: Enter a comma-separated list of numbers to generate a binary search tree.
* **Balanced Trees**: The application automatically generates a height-balanced BST for optimal structure.
* **Visualize Trees**: The resulting tree is displayed in a clean, visual format on the user interface.
* **Persistent History**: All submitted numbers and their corresponding tree structures are saved to an in-memory database.
* **View History**: Users can view a complete history of all previously generated trees.

---
## 🛠️ Tech Stack

* **Backend**: Java 21, Spring Boot 3
* **Frontend**: HTML5, CSS3, JavaScript
* **Templating Engine**: Thymeleaf
* **Database**: H2 In-Memory Database
* **Data Persistence**: Spring Data JPA / Hibernate
* **Build Tool**: Maven

---
## 🚀 How to Run the Project

### Prerequisites

* Java Development Kit (JDK) 21 or later
* Apache Maven

### Steps

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/PrincessBz/BST-Sprint.git](https://github.com/PrincessBz/BST-Sprint.git)
    ```

2.  **Navigate to the project directory:**
    ```bash
    cd BST-Sprint
    ```

3.  **Build the project using Maven:**
    ```bash
    mvn clean install
    ```

4.  **Run the application:**
    ```bash
    java -jar target/bst-0.0.1-SNAPSHOT.jar
    ```
    Alternatively, you can run the main `BstApplication` class from your favorite IDE.

---
## 💻 How to Use

Once the application is running, you can access it in your web browser:

* **Main Application**: `http://localhost:8080/enter-numbers`
    * Enter numbers in the input field and click "Submit" to see the tree.
    * Click "Show Previous" to view the history.

* **H2 Database Console** (for debugging): `http://localhost:8080/h2-console`
    * **JDBC URL**: `jdbc:h2:mem:testdb`
    * **User Name**: `sa`
    * **Password**: (leave blank)

** By Princess **
