# 🚀 Complete Setup Instructions

## ✅ Project Status: READY TO RUN

Your Mini Social Media Console Application is **100% complete** and ready to use!

---

## 📦 What Has Been Created

### Total Files: 32

#### 📄 Configuration & Documentation (9 files)
- ✅ `pom.xml` - Maven project configuration
- ✅ `application.properties` - Database & app configuration
- ✅ `schema.sql` - Database schema
- ✅ `data.sql` - Sample data
- ✅ `.gitignore` - Git ignore rules
- ✅ `README.md` - Complete documentation
- ✅ `QUICK_START.md` - Quick start guide
- ✅ `PROJECT_SUMMARY.md` - Project overview
- ✅ `PROJECT_STRUCTURE.txt` - Visual structure

#### ☕ Java Classes (23 files)
- ✅ `SocialMediaApplication.java` - Main application
- ✅ `PasswordEncoderConfig.java` - Security config
- ✅ 5 Entity classes (User, Post, Comment, Like, UserFollow)
- ✅ 5 Repository interfaces
- ✅ 5 Service classes
- ✅ 3 Exception classes
- ✅ `SocialMediaConsole.java` - Console UI

---

## 🎯 Quick Start (3 Steps)

### Step 1: Verify Prerequisites

```bash
# Check Java version (should be 17+)
java -version

# Check Maven
mvn -version

# Check MySQL
mysql --version
```

### Step 2: Configure Database

**Option A: Use Default Settings**
- Default username: `root`
- Default password: `root`
- Default database: `social_media_db` (auto-created)

**Option B: Custom Configuration**

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Step 3: Build and Run

```bash
# Navigate to project directory
cd C:\JAVA-PROJ

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

**That's it!** 🎉

---

## 🎮 Using the Application

### Sample Login Credentials

| Name | Email | Password |
|------|-------|----------|
| John Doe | john.doe@example.com | password123 |
| Jane Smith | jane.smith@example.com | password123 |
| Bob Johnson | bob.johnson@example.com | password123 |
| Alice Williams | alice.williams@example.com | password123 |

### Quick Test Flow

1. **Start the application**
   ```bash
   mvn spring-boot:run
   ```

2. **Login**
   - Choose option `2` (Login)
   - Email: `john.doe@example.com`
   - Password: `password123`

3. **View Posts**
   - Choose option `2` (View All Posts)

4. **Like a Post**
   - Choose option `4` (Like/Unlike a Post)
   - Enter post ID: `1`

5. **Comment on a Post**
   - Choose option `5` (Comment on a Post)
   - Enter post ID: `1`
   - Enter comment: `Great post!`

6. **Follow a User**
   - Choose option `7` (Follow/Unfollow User)
   - Enter user ID: `2`

---

## 📋 Menu Options

### Guest Menu (Not Logged In)
```
1. Register
2. Login
3. View All Posts
4. Exit
```

### User Menu (Logged In)
```
1. Create Post
2. View All Posts
3. View My Posts
4. Like/Unlike a Post
5. Comment on a Post
6. View Comments
7. Follow/Unfollow User
8. Search Users
9. View My Followers/Following
10. Logout
```

---

## 🗄️ Database Information

### Auto-Created Tables
1. **users** - User accounts (4 sample users)
2. **posts** - User posts (6 sample posts)
3. **comments** - Post comments (5 sample comments)
4. **likes** - Post likes (10 sample likes)
5. **user_follows** - Follow relationships (8 relationships)

### Database Connection
- **URL**: `jdbc:mysql://localhost:3306/social_media_db`
- **Username**: `root` (default)
- **Password**: `root` (default)
- **Port**: `3306` (default)

---

## 🔧 Troubleshooting

### Problem 1: Cannot Connect to MySQL

**Symptoms:**
```
com.mysql.cj.jdbc.exceptions.CommunicationsException: 
Communications link failure
```

**Solutions:**
1. Check if MySQL is running:
   ```bash
   net start MySQL80
   ```

2. Verify MySQL credentials in `application.properties`

3. Test connection manually:
   ```bash
   mysql -u root -p
   ```

### Problem 2: Port 8080 Already in Use

**Symptoms:**
```
Port 8080 was already in use
```

**Solutions:**

**Option A:** Change the port
Edit `application.properties`:
```properties
server.port=8081
```

**Option B:** Kill the process using port 8080
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Problem 3: Maven Build Fails

**Symptoms:**
```
BUILD FAILURE
```

**Solutions:**
1. Clean Maven cache:
   ```bash
   mvn clean install -U
   ```

2. Check Java version (must be 17+):
   ```bash
   java -version
   ```

3. Delete `.m2` repository if corrupted:
   ```bash
   # Windows
   rmdir /s %USERPROFILE%\.m2\repository
   mvn clean install
   ```

### Problem 4: Database Not Created

**Symptoms:**
```
Unknown database 'social_media_db'
```

**Solutions:**
1. Manually create database:
   ```sql
   CREATE DATABASE social_media_db;
   ```

2. Or update `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/social_media_db?createDatabaseIfNotExist=true
   ```

### Problem 5: ClassNotFoundException

**Symptoms:**
```
java.lang.ClassNotFoundException: com.mysql.cj.jdbc.Driver
```

**Solutions:**
1. Rebuild the project:
   ```bash
   mvn clean install
   ```

2. Check `pom.xml` has MySQL dependency

---

## 📚 Documentation Files

| File | Purpose |
|------|---------|
| `README.md` | Complete documentation with examples |
| `QUICK_START.md` | 5-minute setup guide |
| `PROJECT_SUMMARY.md` | Architecture and features overview |
| `PROJECT_STRUCTURE.txt` | Visual project structure |
| `SETUP_INSTRUCTIONS.md` | This file - setup instructions |

---

## 🎓 Features Implemented

### ✅ Core Features
- [x] User registration with email validation
- [x] Secure login with BCrypt password hashing
- [x] Create, view, and manage posts
- [x] Like/Unlike posts
- [x] Comment on posts
- [x] Follow/Unfollow users
- [x] Search users by name
- [x] View followers and following lists

### ✅ Technical Features
- [x] Spring Boot 3.2.0
- [x] Spring Data JPA
- [x] MySQL database integration
- [x] Transaction management
- [x] Exception handling
- [x] Input validation
- [x] Logging (SLF4J)
- [x] Console-based UI
- [x] Sample data initialization

---

## 🏗️ Project Architecture

```
Console UI (CommandLineRunner)
         ↓
Service Layer (Business Logic)
         ↓
Repository Layer (Data Access)
         ↓
Entity Layer (JPA Entities)
         ↓
MySQL Database
```

---

## 📊 Entity Relationships

```
User (1) ──────< (N) Post
  │                      │
  │ (1)                  │ (1)
  │                      │
  ▼                      ▼
Like (N) ──────> (1) Post

User (1) ──────< (N) Comment
  │                      │
  │ (1)                  │ (1)
  │                      │
  ▼                      ▼
Comment (N) ────> (1) Post

User (1) ──────< (N) UserFollow (N) ──────> (1) User
(Follower)                                    (Following)
```

---

## 🎯 Next Steps

1. **Run the application** using the commands above
2. **Login** with sample credentials
3. **Explore** all features
4. **Read** the README.md for detailed examples
5. **Customize** the application as needed

---

## 📞 Need Help?

1. Check the console logs for error messages
2. Review `README.md` for detailed documentation
3. Check `QUICK_START.md` for quick setup
4. Verify all prerequisites are installed
5. Ensure MySQL is running

---

## ✅ Verification Checklist

Before running, ensure:
- [ ] Java 17+ is installed
- [ ] Maven 3.6+ is installed
- [ ] MySQL 8.0+ is installed and running
- [ ] MySQL credentials are correct in `application.properties`
- [ ] Project is built successfully (`mvn clean install`)

---

## 🎉 Success!

If you see this message when running:
```
============================================================
   WELCOME TO MINI SOCIAL MEDIA CONSOLE APPLICATION
============================================================
```

**Congratulations!** Your application is running successfully! 🎊

---

**Project Status:** ✅ Complete and Ready to Use  
**Build Date:** January 2024  
**Spring Boot Version:** 3.2.0  
**Java Version:** 17

---

**Happy Coding! 🚀**

