# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Prerequisites Check
```bash
# Check Java version (should be 17+)
java -version

# Check Maven
mvn -version

# Check MySQL
mysql --version
```

### Step-by-Step Setup

#### 1. Start MySQL Server
```bash
# Windows
net start MySQL80

# Or use MySQL Workbench
```

#### 2. Update Database Credentials (if needed)
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

#### 3. Build and Run
```bash
# Navigate to project directory
cd C:\JAVA-PROJ

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

#### 4. Start Using the Application
Once the application starts, you'll see:
```
============================================================
   WELCOME TO MINI SOCIAL MEDIA CONSOLE APPLICATION
============================================================
```

### Quick Test with Sample Data

The application comes with 4 pre-loaded users:

| Name | Email | Password |
|------|-------|----------|
| John Doe | john.doe@example.com | password123 |
| Jane Smith | jane.smith@example.com | password123 |
| Bob Johnson | bob.johnson@example.com | password123 |
| Alice Williams | alice.williams@example.com | password123 |

### Try These Commands

1. **Login as existing user:**
   - Choose option `2` (Login)
   - Email: `john.doe@example.com`
   - Password: `password123`

2. **View all posts:**
   - Choose option `2` (View All Posts)

3. **Like a post:**
   - Choose option `4` (Like/Unlike a Post)
   - Enter a post ID (e.g., `1`)

4. **Comment on a post:**
   - Choose option `5` (Comment on a Post)
   - Enter post ID and your comment

5. **Follow a user:**
   - Choose option `7` (Follow/Unfollow User)
   - Enter user ID (e.g., `2`)

### Common Issues

**Problem:** Cannot connect to database
```bash
# Check if MySQL is running
net start MySQL80

# Test connection
mysql -u root -p
```

**Problem:** Port already in use
```properties
# Edit application.properties
server.port=8081
```

**Problem:** Maven build fails
```bash
# Clean and rebuild
mvn clean install -U
```

### Need Help?

- Check `README.md` for detailed documentation
- Review console logs for error messages
- Verify all prerequisites are installed correctly

---

**Happy Coding! 🎉**

