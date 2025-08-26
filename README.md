# ProductCRUDApp

This is my **first Spring MVC project** built with **Spring MVC + JPA + MySQL**.  
It is a simple web application that demonstrates how to perform **CRUD operations** (Create, Read, Update, Delete) on a `Product` entity.  

---

## 📖 About the Application
The purpose of this application is to **learn and practice Spring MVC with JPA and MySQL**.  
It provides a simple product management system where users can:
- ➕ Add a new product  
- 📋 View the list of all products  
- ✏️ Update existing product details  
- ❌ Delete a product  
- ⚠️ Handle errors with a **global error page**  

This project helped me understand the **MVC architecture, Spring JPA with Hibernate, and database connectivity with MySQL**.

---

## 🛠️ Technologies Used
- **Java 8+**
- **Spring MVC** (Web Layer)
- **Spring Data JPA** (Persistence Layer)
- **Hibernate** (JPA implementation)
- **MySQL** (Database)
- **JSP + JSTL** (View Layer)
- **Maven** (Dependency Management)
- **Tomcat 9** (Server)

---

## 📂 Project Structure
ProductCRUDApp/
├── src/main/java/com/atul/config/ # Spring & JPA configurations
│ ├── AppInitializer.java # DispatcherServlet initializer
│ ├── WebMvcConfig.java # View resolver, resources
│ ├── JpaConfig.java # JPA + DataSource + Hibernate settings
│
├── src/main/java/com/atul/controller/ # Controllers
│ ├── ProductController.java # Handles product CRUD requests
│ ├── GlobalExceptionHandler.java # Handles exceptions globally
│
├── src/main/java/com/atul/service/ # Service layer
│ ├── ProductService.java # Service interface
│ ├── ProductServiceImpl.java # Service implementation
│
├── src/main/java/com/atul/repository/ # DAO / Repository layer
│ ├── ProductRepository.java # JPA repository for Product
│
├── src/main/java/com/atul/entity/ # Entity classes
│ ├── Product.java # Product entity mapped to DB table
│
├── src/main/webapp/WEB-INF/views/ # JSP pages
│ ├── products.jsp # List all products
│ ├── add-product.jsp # Form to add product
│ ├── edit-product.jsp # Form to edit product
│ ├── error.jsp # Global error page
│
├── src/main/resources/ # Application properties, messages
│ ├── application.properties # Database & JPA configs
│
├── pom.xml # Maven dependencies

## ⚙️ Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/ProductCRUDApp.git


Create MySQL database:
CREATE DATABASE productdb;


🙌 Author

Atul Rajput
Java Developer | Spring MVC | JPA | MySQL
