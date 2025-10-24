
# Spring Security Demo - Registration & Login

A **Spring Boot** application demonstrating user registration and login functionality with **Spring Security**, **Thymeleaf**, **JPA**, and **PostgreSQL**.

---

## Features

- User registration with validation  
- Password hashing with Spring Security (`BCryptPasswordEncoder`)  
- User login with in-memory or database authentication  
- Beautiful responsive UI with **Bootstrap 5**  
- Role-based access control (optional)  
- Exception handling and feedback messages  

---

## Tech Stack

- **Backend:** Spring Boot 3.5.7, Spring Security 6.5.6, Spring Data JPA, Hibernate  
- **Frontend:** Thymeleaf, Bootstrap 5  
- **Database:** PostgreSQL  
- **Build Tool:** Maven  
- **Java Version:** 21  

---

## Getting Started

### Prerequisites

- Java JDK 21  
- Maven  
- PostgreSQL installed and running  

### Setup Database

1. Create a database:

```sql
CREATE DATABASE security_demo;
````

2. Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/spring_security_demo
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### Build and Run

1. Clone the repository:

```bash
git clone https://github.com/yourusername/spring-security-demo.git
cd spring-security-demo
```

2. Build the project with Maven:

```bash
mvn clean install
```

3. Run the application:

```bash
mvn spring-boot:run
```

4. Access the app:

* Registration page: `http://localhost:8081/register`
* Login page: `http://localhost:8081/login`

---

## Project Structure

```
src
 └── main
     ├── java/com/security/springsecuritydemo
     │   ├── config       # Spring Security config
     │   ├── controller   # Controller classes
     │   ├── entity       # JPA entities
     │   ├── repository   # JPA repositories
     │   └── service      # Business logic
     └── resources
         ├── templates    # Thymeleaf HTML files
         └── application.properties
```

---

## Screenshots

**Register Page**

![Register Page](screenshots/register.png)

**Login Page**

![Login Page](screenshots/login.png)

---

## Notes

* Default port is `8081` (configured in `application.properties`)
* Security password for development is auto-generated and visible in the console
* Make sure to handle **unique username/email constraints** in the database

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## Author

**Rajeev Nayan**

* Full Stack Java Developer
* GitHub: [https://github.com/imrajeevnayan](https://github.com/imrajeevnayan)
* LinkedIn: [https://www.linkedin.com/in/imrajeevnayan/](https://www.linkedin.com/in/imrajeevnayan/)

```