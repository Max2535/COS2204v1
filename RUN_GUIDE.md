# COS2204v1 Project - Running Guide

## Project Status ✅
The project has been successfully built. The WAR file is ready at:
```
d:\COS2204v1\target\COS2204v1-Dev.war
```

## Prerequisites
- Java 8 or later installed
- A servlet container (e.g., Apache Tomcat, GlassFish)

## Option 1: Run with Apache Tomcat (Recommended)

### Step 1: Download Tomcat
1. Download Apache Tomcat from: https://tomcat.apache.org/download-10.cgi
2. Extract it to a folder (e.g., `C:\tomcat`)

### Step 2: Deploy the Application
1. Copy the WAR file to Tomcat's webapps folder:
   ```
   Copy-Item d:\COS2204v1\target\COS2204v1-Dev.war C:\tomcat\webapps\
   ```

2. Start Tomcat:
   - On Windows: Run `C:\tomcat\bin\catalina.bat run`
   - Or double-click `startup.bat` in the bin folder

### Step 3: Access the Application
- Open your browser and navigate to:
  ```
  http://localhost:8080/COS2204v1-Dev/faces/index.xhtml
  ```

## Option 2: Run with GlassFish (Original Design)

The application was originally designed for GlassFish and expects:
- A JNDI data source named: `java:app/DataBase`
- EJB support

### Step 1: Download GlassFish
- Download from: https://www.eclipse.org/glassfish/download/

### Step 2: Configure Data Source
1. Start GlassFish Admin Console (http://localhost:4848)
2. Create a JDBC Connection Pool and Resource with name `DataBase`
3. Deploy the WAR file

## Data Setup

The project includes a SQL file for database setup:
```
src/main/resources/cos2204.sql
```

### Creating the Database:
1. Create a MySQL/MariaDB database
2. Import the SQL file:
   ```
   mysql -u root -p < src/main/resources/cos2204.sql
   ```

3. Configure the data source connection to point to your database

## Default Entry Point
- URL: `http://localhost:8080/COS2204v1-Dev/faces/index.xhtml`
- Welcome file: `index.xhtml`
- Session timeout: 30 minutes

## Application Features
- JSF with PrimeFaces UI framework
- Drone management system
- Member management
- User registration and login
- Data grid and wizard components
- ORM using EclipseLink/JPA

## Troubleshooting

### Issue: Data source not found
- Ensure your container has the data source `java:app/DataBase` configured
- Refer to the application configuration in `WEB-INF/glassfish-resources.xml`

### Issue: No pages displaying
- Check browser console (F12) for errors
- Verify PrimeFaces theme resources are loading
- Check server logs for detailed error messages

## Build Commands

Rebuild the project:
```bash
cd d:\COS2204v1
mvn clean install
```

Run tests:
```bash
mvn test
```

## Project Structure
- `src/main/java` - Java source code (Controllers, Facades, Entities)
- `src/main/webapp` - Web pages (.xhtml files)
- `src/main/resources` - Configuration files (persistence.xml, SQL scripts)
- `target` - Build output directory

---
**Last Updated:** December 7, 2025
**Build Status:** ✅ SUCCESS
