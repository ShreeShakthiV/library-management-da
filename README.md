Library Management System

Project Overview
This is a Library Management Web Application built using JSF (JavaServer Faces), Hibernate ORM, and MySQL. The system allows library administrators to manage books, members, and book circulation operations including issuing and returning books. It features comprehensive reporting with statistics on issued, overdue, and returned books.

Key highlights:
* Complete book management with ISBN validation
* Member registration with email validation
* Book issue/return operations with customizable due dates
* Overdue book detection and tracking
* Comprehensive reports with visual statistics
* Event-driven architecture with JSF action listeners
* Secure data persistence using Hibernate ORM

 Tech Stack
* Backend: JSF 2.3, Hibernate 5.6, Java 8
* Frontend: XHTML, HTML, CSS, JSF Components
* Database: MySQL 8.0
* CDI: Weld (Contexts and Dependency Injection)
* Build Tool: Maven
* Server: Apache Tomcat 9.0 (via Cargo plugin)

 Setup Instructions

 1. Clone this repository:
git clone https://github.com/YourUsername/library-management-system.git
cd library-management-system


 2. Configure MySQL Database:
Create a new database in MySQL:
CREATE DATABASE library_db;


Update database credentials in `src/main/resources/hibernate.cfg.xml`:
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>

 3. Build the project:
mvn clean package


 4. Run the application:
mvn cargo:run


 5. Access the application:
Open your browser and navigate to:
http://localhost:9090/library-management/home.xhtml


 Features
 Book Management
* Add new books with title, author, and ISBN
* ISBN validation (10 or 13 digits)
* Track book availability status

 Member Management
* Register library members
* Email format validation
* Store member contact information

 Issue Book
* Issue available books to registered members
* Customizable return period (default: 14 days)
* Automatic due date calculation
* Real-time availability checking

 Return Book
* Process book returns
* Overdue detection with warnings
* Automatic availability status update

 Reports & Statistics
* **Currently Issued Books:** View all active book loans
* **Overdue Books:** Track books past their due date with member contact info
* **Returned Books:** Complete history of returned books
* **Visual Statistics:** Summary cards showing counts for each category

 Project Structure
library-management-system/
├── src/main/java/com/example/library/
│   ├── bean/              # JSF Managed Beans
│   ├── dao/               # Data Access Objects
│   ├── entity/            # JPA Entities (Book, Member, Transaction)
│   ├── validator/         # Custom Validators (ISBN)
│   ├── converter/         # Date Converter
│   ├── event/             # Event Listeners
│   └── util/              # Hibernate Utility
├── src/main/resources/
│   └── hibernate.cfg.xml  # Hibernate Configuration
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── web.xml        # Web Configuration
│   │   ├── faces-config.xml
│   │   └── beans.xml      # CDI Configuration
│   ├── home.xhtml         # Home Page
│   ├── addBook.xhtml      # Add Book Form
│   ├── addMember.xhtml    # Add Member Form
│   ├── issueBook.xhtml    # Issue Book Form
│   ├── returnBook.xhtml   # Return Book Form
│   └── reports.xhtml      # Reports Dashboard
└── pom.xml                # Maven Dependencies


Database Schema
The application uses three main tables (auto-created by Hibernate):
books
- id (Primary Key)
- title
- author
- isbn
- available (boolean)

members
- id (Primary Key)
- name
- email
- phone

transactions
- id (Primary Key)
- book_id (Foreign Key)
- member_id (Foreign Key)
- issue_date
- due_date
- return_date
- status (ISSUED/RETURNED)

Usage Flow
1. Add Members → Register library members via the Add Member page
2. Add Books → Add books to the library inventory
3. Issue Books → Select available books and members to create an issue transaction
4. Return Books → Process returns by selecting the issued transaction
5. View Reports → Monitor library statistics and overdue books

Technical Highlights
* JSF Validators: Custom ISBN validation ensuring proper format
* JSF Converters: Date format conversion for consistent display
* Event Listeners: Action event handling for book operations
* Hibernate ORM: Complete entity mapping with JPA annotations
* Transaction Management: ACID compliant database operations
* CDI Integration: Dependency injection with Weld container

Prerequisites
* Java Development Kit (JDK) 8 or higher
* Apache Maven 3.6+
* MySQL Server 5.5+
* Internet connection (for Maven dependencies download)

Troubleshooting
* Port already in use: Change the port in `pom.xml` under Cargo configuration
* Database connection error: Verify MySQL is running and credentials are correct
* CDI BeanManager error: Ensure `beans.xml` exists in `WEB-INF/` directory

Future Enhancements
- [ ] User authentication and role-based access
- [ ] Email notifications for overdue books
- [ ] Book search and filtering
- [ ] Fine calculation for overdue returns
- [ ] Book reservation system
- [ ] Export reports to PDF/Excel

License
This project is open source and available under the MIT License.

Author
Your Name - [Your GitHub Profile](https://github.com/YourUsername)


Note: This is an educational project demonstrating JSF, Hibernate, and Java EE technologies for library management.
