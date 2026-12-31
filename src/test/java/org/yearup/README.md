🛒 MARK'S GROCERY STORE
An online grocery store application that allows customers to browse products, explore categories, and manage a shopping cart. The project uses a Vue.js frontend and a Spring Boot backend connected to a MySQL database.
📌 Project Overview
MARK'S GROCERY STORE is a full-stack web application developed as a capstone project. It demonstrates frontend and backend development, REST API integration, database management, and user authentication.
🛠️ Technologies Used
Frontend
Vue.js
JavaScript
HTML5
CSS3
REST API integration
Backend
Java
Spring Boot
Spring Data JPA
Spring Security
Maven
REST APIs
Database
MySQL
MySQL Workbench
Development Tools
IntelliJ IDEA
Visual Studio Code
Git and GitHub
Insomnia
📂 Project Repositories
Backend Repository:
https://github.com/MarkCruz-Perez/capstone-api-starter
Frontend Repository:
https://github.com/MarkCruz-Perez/capstone-client-grocerystore-FrontEND
✨ Features
Browse available grocery products.
View products by category.
Retrieve product information through REST APIs.
Manage shopping cart items.
Add products to the shopping cart.
Update product quantities.
Remove items by clearing the cart.
User authentication and authorization.
Admin access for protected operations.
MySQL database integration.
⚙️ Installation and Setup
1. Clone the Backend Repository
   git clone https://github.com/MarkCruz-Perez/capstone-api-starter.git
   Open the backend project in IntelliJ IDEA.
2. Configure the Database
   Open MySQL Workbench.
   Create or configure the project database.
   Update the database connection settings in the Spring Boot application configuration.
   Make sure the MySQL server is running.
3. Run the Backend
   Run the Spring Boot application from IntelliJ IDEA or use:
   mvn spring-boot:run
   The backend should run at:
   http://localhost:8080
4. Clone the Frontend Repository
   git clone https://github.com/MarkCruz-Perez/capstone-client-grocerystore-FrontEND.git
   Open the frontend project in Visual Studio Code.
5. Install Frontend Dependencies
   npm install
6. Run the Frontend
   npm run dev
   Open the local development URL displayed in your terminal.
   🔌 Backend API Endpoints
   The following are the implemented or planned application endpoints. Authentication and request requirements may vary based on the backend configuration.
   Method
   Endpoint
   Description
   GET
   /products
   Retrieve products
   GET
   /categories
   Retrieve product categories
   GET
   /cart
   Retrieve the logged-in user's cart
   POST
   /cart/products/{productId}
   Add a product to the cart
   PUT
   /cart/products/{productId}
   Update cart quantity
   DELETE
   /cart
   Clear the shopping cart

🛍️ Shopping Cart
The shopping cart allows authenticated users to:
Add products to their cart.
Increase or update product quantities.
View their cart items.
Clear their cart.
Cart information is stored in the MySQL database.
🔐 Authentication and Authorization
The application uses Spring Security to protect secured backend operations.
Authenticated users can access protected features, while administrative operations require the appropriate permissions.
🌱 Git and GitHub
The project uses Git for version control and GitHub for source code management.
The edits branch contains the capstone development work.
🚀 Future Improvements
Complete checkout functionality.
Add order history.
Add product search and filtering.
Improve product images and descriptions.
Add inventory management.
Improve responsive design for mobile devices.
Add automated frontend and backend tests.
👨‍💻 Author
Mark Cruz-Perez
Grocery Store Capstone Project
📄 License
This project was developed for educational and capstone purposes.
