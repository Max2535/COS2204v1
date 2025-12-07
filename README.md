# COS2204v1 - Drone Management System

A Java-based web application for managing drones and user accounts, built with JSF (JavaServer Faces), PrimeFaces, and JPA/EclipseLink.

## 🚀 Quick Start

### Requirements
- Java 8 or later
- Maven 3.6+
- Apache Tomcat 9+ or GlassFish 5+
- MySQL/MariaDB 5.7+ (optional for database)

### Build the Project
```bash
cd d:\COS2204v1
mvn clean install
```

The WAR file will be created at: `target/COS2204v1-Dev.war`

### Run with Tomcat
1. Download [Apache Tomcat](https://tomcat.apache.org/)
2. Copy WAR file to `tomcat/webapps/`
3. Start Tomcat: `tomcat/bin/startup.bat`
4. Access: http://localhost:8080/COS2204v1-Dev/faces/index.xhtml

### Run with GlassFish
1. Download [GlassFish](https://www.eclipse.org/glassfish/)
2. Deploy WAR file using admin console (http://localhost:4848)
3. Configure JNDI data source named `java:app/DataBase`
4. Access: http://localhost:8080/COS2204v1-Dev/faces/index.xhtml

## 📋 Features

- **User Management**: Registration, login, and profile management
- **Drone Management**: Create, read, update, delete drone records
- **Member Management**: Manage system members
- **UI Components**:
  - PrimeFaces data grid with sorting/filtering
  - Wizard components for step-by-step forms
  - Charts and interactive panels
  - CAPTCHA verification for registration

## 🏗️ Project Structure

```
COS2204v1/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── max/
│   │   │       ├── addtocart/          # Shopping cart components
│   │   │       ├── bean/               # EJB facades (DroneFacade, Member1Facade)
│   │   │       ├── classes/            # JSF controllers
│   │   │       │   ├── DroneController
│   │   │       │   ├── Member1Controller
│   │   │       │   └── util/           # JSF utilities
│   │   │       ├── cos2204v1/          # Entity classes (Drone, Member1)
│   │   │       ├── data/               # Data grid components
│   │   │       ├── login/              # Login/authentication
│   │   │       ├── register/           # User registration
│   │   │       ├── Panel/              # Panel UI components
│   │   │       ├── Interactive/        # Charts and interactive UI
│   │   │       └── Wizard/             # Wizard components
│   │   ├── resources/
│   │   │   ├── Bundle.properties       # i18n messages
│   │   │   ├── cos2204.sql            # Database schema & data
│   │   │   └── META-INF/
│   │   │       └── persistence.xml     # JPA configuration
│   │   └── webapp/
│   │       ├── WEB-INF/                # Web configuration
│   │       ├── index.xhtml             # Home page
│   │       ├── login.xhtml             # Login page
│   │       ├── register.xhtml          # Registration page
│   │       ├── drone/                  # Drone CRUD pages
│   │       ├── member1/                # Member CRUD pages
│   │       └── resources/              # CSS, JS, themes
│   └── test/java/                      # Unit tests
├── pom.xml                             # Maven configuration
└── target/                             # Build output

```

## 🔧 Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 1.8+ | Programming language |
| JSF | 2.x | Web framework |
| PrimeFaces | 6.1 | UI component library |
| JPA/EclipseLink | 2.5.2 | ORM framework |
| Maven | 3.6+ | Build tool |
| Tomcat/GlassFish | Latest | Application server |
| MySQL | 5.7+ | Database |

## 📦 Key Dependencies

- `primefaces:6.1` - PrimeFaces UI framework
- `omnifaces:2.6.5` - OmniFaces utilities
- `eclipselink:2.5.2` - JPA implementation
- `javaee-web-api:7.0` - Java EE web APIs

## 🗄️ Database Setup

### Create Database from SQL Script
```bash
# Linux/Mac
mysql -u root -p < src/main/resources/cos2204.sql

# Windows Command Prompt
mysql -u root -p < src\main\resources\cos2204.sql
```

### Configure Data Source

**For Tomcat** - Create `context.xml`:
```xml
<Resource name="jdbc/Database"
          type="javax.sql.DataSource"
          driverClassName="com.mysql.jdbc.Driver"
          url="jdbc:mysql://localhost:3306/cos2204"
          username="root"
          password="password"/>
```

**For GlassFish** - Use Admin Console to create JNDI resource `java:app/DataBase`

## 🎯 Application Configuration

### Persistence Unit
- Name: `Max_COS2204v1_war_DevPU`
- Transaction Type: JTA
- Data Source: `java:app/DataBase`

### Web Configuration (`web.xml`)
- Faces Servlet: `/faces/*`
- Welcome File: `faces/index.xhtml`
- Session Timeout: 30 minutes
- PrimeFaces Theme: Bootstrap

## 🔐 Security Features

- User authentication system
- CAPTCHA verification on registration
- Session management
- Role-based access control (extensible)

## 📝 Pages Overview

| Page | URL | Purpose |
|------|-----|---------|
| Home | `/index.xhtml` | Landing page |
| Login | `/login.xhtml` | User login |
| Register | `/register.xhtml` | New user registration |
| Drones | `/drone/List.xhtml` | Drone management |
| Members | `/member1/List.xhtml` | Member management |
| Data Grid | `/DataGrid.xhtml` | Data display demo |
| Wizard | `/Wizard.xhtml` | Multi-step form demo |
| Panel | `/Panel.xhtml` | Panel components |

## 🚨 Troubleshooting

### Issue: Build Fails with Java Version Error
**Solution:** Ensure Java 8+ is installed and JAVA_HOME is set correctly.

### Issue: Data Source Not Found
**Solution:**
1. Check `persistence.xml` has correct JNDI name
2. Verify application server has data source configured
3. Test database connection

### Issue: PrimeFaces Theme Not Loading
**Solution:**
1. Clear browser cache
2. Verify war file includes `primefaces-themes` jar
3. Check web server logs for resource loading errors

### Issue: Pages Show 404 Not Found
**Solution:**
1. Verify application is deployed to correct path
2. Check URL uses `/faces/` prefix
3. Verify .xhtml files exist in webapp directory

## 🔄 Maven Commands

```bash
# Clean and build
mvn clean install

# Run tests
mvn test

# Create WAR without installing
mvn clean package

# View dependency tree
mvn dependency:tree

# Run with embedded Tomcat (if plugin added)
mvn tomcat7:run
```

## 📚 Additional Resources

- [JSF Documentation](https://jakarta.ee/specifications/faces/)
- [PrimeFaces Documentation](https://www.primefaces.org/)
- [JPA Documentation](https://jakarta.ee/specifications/persistence/)
- [Tomcat Documentation](https://tomcat.apache.org/tomcat-10.0-doc/)

## ✅ Build Status

```
Build: SUCCESS ✅
Last Build: December 7, 2025
Java Target: 1.8
Maven Plugin: 3.8.1
War Plugin: 3.3.2
```

## 📄 License

This is an educational project for COS2204 coursework.

## 👨‍💻 Author

**Project Name:** COS2204v1
**Type:** JSF Web Application
**Version:** Dev (Development)

---

**For detailed setup instructions, see [RUN_GUIDE.md](RUN_GUIDE.md)**
