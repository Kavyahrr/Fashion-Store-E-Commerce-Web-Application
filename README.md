<<<<<<< HEAD
# Fashion Store E-Commerce Web Application

Fashion Store is a user-facing fashion e-commerce web application built using Java Servlets, JSP, JDBC, MySQL, Maven, HTML, CSS, and JavaScript.

The application allows users to browse fashion products, view product details, register, login, add products to cart, checkout, make dummy payments, place orders, and view order history.

## Features

- User registration and login
- Session-based authentication
- Product listing page
- Product details page
- Product size selection
- Shopping cart
- Update cart quantity
- Remove cart items
- Checkout page
- Cash on Delivery payment
- Dummy online payment options
- GPay dummy payment
- PhonePe dummy payment
- Paytm dummy payment
- UPI dummy payment
- Dummy Debit/Credit Card payment
- Order success page
- My Orders page
- Order details page
- Responsive fashion-store UI
- MySQL database integration using JDBC

## Technologies Used

- Java 21
- Jakarta Servlet API
- JSP
- JSTL
- JDBC
- MySQL
- Apache Tomcat 10.1
- Maven
- HTML
- CSS
- JavaScript
- Eclipse IDE

## Project Architecture

The project follows the MVC design pattern.

```text
Model      - Java model classes
View       - JSP pages
Controller - Java Servlets
DAO        - Database access interfaces
DAO Impl   - JDBC implementation classes
Utility    - Database connection helper
```

## Project Structure

```text
Fashion_Store
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── fashionstore
│   │   │           ├── controller
│   │   │           ├── dao
│   │   │           ├── dao.impl
│   │   │           ├── model
│   │   │           └── util
│   │   ├── resources
│   │   └── webapp
│   │       ├── assets
│   │       │   ├── css
│   │       │   ├── images
│   │       │   └── js
│   │       ├── META-INF
│   │       └── WEB-INF
│   │           ├── views
│   │           │   └── partials
│   │           └── web.xml
│   └── test
├── pom.xml
└── README.md
```

## Database Name

```sql
fashion_store
```

## Database Tables

- users
- categories
- products
- product_sizes
- cart
- cart_items
- orders
- order_items

## Main Pages

- Home
- Products
- Product Details
- Register
- Login
- Cart
- Checkout
- Order Success
- My Orders
- Order Details

## Setup Instructions

1. Clone the repository.

```bash
git clone https://github.com/your-username/fashion-store.git
```

2. Open the project in Eclipse as a Maven project.

3. Configure Apache Tomcat 10.1 in Eclipse.

4. Create the MySQL database.

```sql
CREATE DATABASE fashion_store;
USE fashion_store;
```

5. Create the required tables and insert sample data.

6. Update database connection details in:

```text
src/main/java/com/fashionstore/util/DBConnection.java
```

Example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/fashion_store";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

7. Run the project on Apache Tomcat.

8. Open the application in browser.

```text
http://localhost:8080/Fashion_Store/home
```

## Payment System

This project uses a dummy payment system for demonstration purposes.

Supported payment methods:

- Cash on Delivery
- GPay dummy payment
- PhonePe dummy payment
- Paytm dummy payment
- UPI dummy payment
- Debit/Credit Card dummy payment

No real payment gateway is integrated.

## Notes

- This project is built for learning and academic purposes.
- Passwords are currently stored as plain text for simplicity.
- In a real-world application, passwords should be hashed securely.
- Online payments are dummy simulations only.
- Admin/seller functionality is not included.

## Author

Kavya D
=======
# Fashion-Store-E-Commerce-Web-Application
Fashion e-commerce web app using Java Servlets, JSP, JDBC, MySQL, Maven, and Tomcat with cart, checkout, payment, and order management.
>>>>>>> d17dea9decd49f29ba221db05dd919e7a0f1e8dd
