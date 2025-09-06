# Employee Management System

A comprehensive web application built with **Spring Boot** and **Java** that demonstrates modern enterprise development practices. This project showcases key skills that employers look for in Java developers.

## 🚀 Features

### Core Functionality
- **Complete CRUD Operations** - Create, Read, Update, Delete employees
- **Advanced Search & Filtering** - Search by name, filter by department
- **Data Validation** - Comprehensive input validation with error handling
- **Responsive Web Interface** - Modern, mobile-friendly UI with Bootstrap
- **REST API** - Full RESTful API endpoints for integration
- **Database Integration** - H2 in-memory database with JPA/Hibernate

### Technical Highlights
- **Spring Boot 3.2.0** - Latest Spring Boot framework
- **Spring Data JPA** - Database abstraction layer
- **Thymeleaf** - Server-side template engine
- **Bean Validation** - Input validation with Jakarta Validation
- **H2 Database** - In-memory database for development
- **Maven** - Dependency management and build tool
- **Clean Architecture** - Layered architecture with separation of concerns

## 🛠️ Technologies Used

- **Backend**: Java 17, Spring Boot 3.2.0, Spring Data JPA, Spring MVC
- **Frontend**: Thymeleaf, Bootstrap 5, Font Awesome, HTML5, CSS3, JavaScript
- **Database**: H2 Database (in-memory)
- **Build Tool**: Maven
- **Validation**: Jakarta Bean Validation
- **IDE**: Compatible with IntelliJ IDEA, Eclipse, VS Code

## 📋 Prerequisites

- **Java 17** or higher
- **Maven 3.6+** (included with most IDEs)
- **Internet connection** (for downloading dependencies)

## 🚀 Quick Start

### 1. Clone or Download the Project
```bash
git clone <repository-url>
cd employee-management
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Access the Application
- **Web Interface**: http://localhost:8080
- **Database Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:employeedb`
  - Username: `sa`
  - Password: `password`

## 📱 Application Screenshots

### Dashboard
- Overview of employee statistics
- Department distribution
- Recent hires
- Quick action buttons

### Employee List
- Card-based employee display
- Search and filter functionality
- Department filtering
- Responsive design

### Employee Form
- Add/Edit employee information
- Form validation
- Department selection
- Status management

## 🔧 API Endpoints

### Web Interface
- `GET /` - Dashboard
- `GET /employees` - Employee list
- `GET /employees/add` - Add employee form
- `GET /employees/edit/{id}` - Edit employee form
- `POST /employees/save` - Save employee
- `POST /employees/delete/{id}` - Delete employee
- `GET /employees/search` - Search employees
- `GET /employees/department/{dept}` - Filter by department

### REST API
- `GET /employees/api` - Get all employees
- `GET /employees/api/{id}` - Get employee by ID
- `POST /employees/api` - Create employee
- `PUT /employees/api/{id}` - Update employee
- `DELETE /employees/api/{id}` - Delete employee
- `GET /employees/api/search?name={name}` - Search by name
- `GET /employees/api/department/{dept}` - Get by department
- `GET /employees/api/salary-range?min={min}&max={max}` - Salary range filter

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/employment/
│   │   ├── EmployeeManagementApplication.java    # Main application class
│   │   ├── config/
│   │   │   └── DataInitializer.java             # Sample data initialization
│   │   ├── controller/
│   │   │   ├── EmployeeController.java          # Web & REST controller
│   │   │   └── HomeController.java              # Home page controller
│   │   ├── model/
│   │   │   └── Employee.java                    # Employee entity
│   │   ├── repository/
│   │   │   └── EmployeeRepository.java          # Data access layer
│   │   └── service/
│   │       └── EmployeeService.java             # Business logic layer
│   └── resources/
│       ├── application.properties               # Configuration
│       └── templates/
│           ├── layout.html                      # Base template
│           ├── home.html                        # Dashboard
│           └── employees/
│               ├── list.html                    # Employee list
│               └── form.html                    # Add/Edit form
└── pom.xml                                     # Maven configuration
```

## 💡 Key Learning Points

### For Job Interviews
This project demonstrates:

1. **Spring Boot Expertise**
   - Auto-configuration
   - Starter dependencies
   - Embedded server
   - Actuator endpoints

2. **Database Skills**
   - JPA/Hibernate ORM
   - Repository pattern
   - Custom queries
   - Transaction management

3. **Web Development**
   - MVC pattern
   - RESTful API design
   - Form handling
   - Input validation

4. **Clean Code Practices**
   - Layered architecture
   - Separation of concerns
   - Dependency injection
   - Error handling

5. **Modern Java Features**
   - Records (if used)
   - Stream API
   - Optional handling
   - Lambda expressions

## 🔍 Sample Data

The application comes pre-loaded with sample data including:
- 13 sample employees across different departments
- Various roles and salary ranges
- Different hire dates
- One inactive employee example

## 🎯 Why This Project is Interview-Ready

### Technical Depth
- **Full-stack development** with Java backend and web frontend
- **Database design** with proper entity relationships
- **API design** following REST principles
- **Input validation** and error handling
- **Responsive UI** with modern design

### Business Logic
- **Real-world application** that companies actually use
- **CRUD operations** demonstrating data management
- **Search and filtering** showing query capabilities
- **Department management** showing business domain knowledge

### Code Quality
- **Clean architecture** with proper separation of layers
- **Comprehensive validation** with meaningful error messages
- **Professional documentation** and code comments
- **Consistent coding style** and naming conventions

## 🚀 Deployment Options

### Local Development
```bash
mvn spring-boot:run
```

### JAR File
```bash
mvn clean package
java -jar target/employee-management-1.0.0.jar
```

### Docker (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/employee-management-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📚 Next Steps for Enhancement

To make this project even more impressive:

1. **Add Authentication** - Spring Security integration
2. **Add Tests** - Unit and integration tests
3. **Add Logging** - Structured logging with Logback
4. **Add Caching** - Redis or Caffeine caching
5. **Add Monitoring** - Actuator endpoints and metrics
6. **Add Docker** - Containerization
7. **Add CI/CD** - GitHub Actions or Jenkins
8. **Add Documentation** - Swagger/OpenAPI documentation

## 🤝 Contributing

This is a demonstration project, but feel free to:
- Fork the repository
- Add new features
- Improve the UI/UX
- Add more validation rules
- Enhance the API

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

**Built with ❤️ using Spring Boot and Java**

*Perfect for showcasing your Java development skills to potential employers!*

