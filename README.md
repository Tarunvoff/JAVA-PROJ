# Mini Social Media Console Application

A console-based social media application built with Spring Boot and MySQL, featuring user registration, posts, comments, likes, and follow functionality.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running the Application](#running-the-application)
- [Database Schema](#database-schema)
- [Example Console Interactions](#example-console-interactions)
- [Sample Data](#sample-data)

## ✨ Features

### User Management
- ✅ User Registration with email validation
- ✅ User Login with password hashing (BCrypt)
- ✅ User Search by name
- ✅ View user profiles

### Posts
- ✅ Create new posts
- ✅ View all posts (chronological order)
- ✅ View my posts
- ✅ Delete own posts

### Likes
- ✅ Like a post
- ✅ Unlike a post
- ✅ View like count for each post

### Comments
- ✅ Comment on posts
- ✅ View all comments for a post
- ✅ Delete own comments

### Social Features
- ✅ Follow other users
- ✅ Unfollow users
- ✅ View followers and following lists

## 🛠 Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: For database operations
- **MySQL**: 8.0+ (Database)
- **Maven**: Build tool
- **Lombok**: For reducing boilerplate code
- **BCrypt**: Password hashing

## 📁 Project Structure

```
mini-social-media/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── socialmedia/
│   │   │           ├── SocialMediaApplication.java
│   │   │           ├── config/
│   │   │           │   └── PasswordEncoderConfig.java
│   │   │           ├── entity/
│   │   │           │   ├── User.java
│   │   │           │   ├── Post.java
│   │   │           │   ├── Comment.java
│   │   │           │   ├── Like.java
│   │   │           │   └── UserFollow.java
│   │   │           ├── repository/
│   │   │           │   ├── UserRepository.java
│   │   │           │   ├── PostRepository.java
│   │   │           │   ├── CommentRepository.java
│   │   │           │   ├── LikeRepository.java
│   │   │           │   └── UserFollowRepository.java
│   │   │           ├── service/
│   │   │           │   ├── UserService.java
│   │   │           │   ├── PostService.java
│   │   │           │   ├── CommentService.java
│   │   │           │   ├── LikeService.java
│   │   │           │   └── UserFollowService.java
│   │   │           ├── exception/
│   │   │           │   ├── ResourceNotFoundException.java
│   │   │           │   ├── ValidationException.java
│   │   │           │   └── GlobalExceptionHandler.java
│   │   │           └── console/
│   │   │               └── SocialMediaConsole.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql
│   │       └── data.sql
│   └── test/
├── pom.xml
└── README.md
```

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **MySQL Server 8.0+**
   ```bash
   mysql --version
   ```

4. **MySQL Workbench or any MySQL client** (optional, for database management)

## 🔧 Setup Instructions

### Step 1: Clone or Download the Project

```bash
cd C:\JAVA-PROJ
```

### Step 2: Configure MySQL Database

1. **Start MySQL Server**
   ```bash
   # Windows (if MySQL is installed as a service)
   net start MySQL80
   
   # Or use MySQL Workbench/Command Line
   ```

2. **Create Database User** (if not already created)
   ```sql
   CREATE USER 'root'@'localhost' IDENTIFIED BY 'root';
   GRANT ALL PRIVILEGES ON *.* TO 'root'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Update Database Configuration** (if needed)
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/social_media_db?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=root  # Change this to your MySQL password
   ```

### Step 3: Build the Project

```bash
# Navigate to project directory
cd C:\JAVA-PROJ

# Clean and build the project
mvn clean install

# Or skip tests
mvn clean install -DskipTests
```

## 🚀 Running the Application

### Method 1: Using Maven (Recommended)

```bash
cd C:\JAVA-PROJ
mvn spring-boot:run
```

### Method 2: Using Java JAR

```bash
# Build the JAR file
mvn clean package

# Run the JAR
java -jar target/mini-social-media-1.0.0.jar
```

### Method 3: Using IDE (Eclipse/IntelliJ IDEA)

1. Import the project as a Maven project
2. Wait for Maven dependencies to download
3. Run `SocialMediaApplication.java` as a Java Application

## 🗄 Database Schema

The application automatically creates the following tables:

### Users Table
```sql
- id (BIGINT, Primary Key, Auto Increment)
- name (VARCHAR(100), NOT NULL)
- email (VARCHAR(100), NOT NULL, UNIQUE)
- password (VARCHAR(255), NOT NULL) - BCrypt hashed
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
```

### Posts Table
```sql
- id (BIGINT, Primary Key, Auto Increment)
- content (TEXT, NOT NULL)
- user_id (BIGINT, Foreign Key -> users.id)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
```

### Comments Table
```sql
- id (BIGINT, Primary Key, Auto Increment)
- text (TEXT, NOT NULL)
- user_id (BIGINT, Foreign Key -> users.id)
- post_id (BIGINT, Foreign Key -> posts.id)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
```

### Likes Table
```sql
- id (BIGINT, Primary Key, Auto Increment)
- user_id (BIGINT, Foreign Key -> users.id)
- post_id (BIGINT, Foreign Key -> posts.id)
- created_at (TIMESTAMP)
- UNIQUE(user_id, post_id)
```

### User Follows Table
```sql
- id (BIGINT, Primary Key, Auto Increment)
- follower_id (BIGINT, Foreign Key -> users.id)
- following_id (BIGINT, Foreign Key -> users.id)
- created_at (TIMESTAMP)
- UNIQUE(follower_id, following_id)
```

## 💬 Example Console Interactions

### 1. Application Startup

```
============================================================
   WELCOME TO MINI SOCIAL MEDIA CONSOLE APPLICATION
============================================================

------------------------------------------------------------
MAIN MENU (Not Logged In)
------------------------------------------------------------
1. Register
2. Login
3. View All Posts
4. Exit
------------------------------------------------------------
Enter your choice:
```

### 2. User Registration

```
Enter your choice: 1

--- REGISTER NEW USER ---
Enter your name: Alice Johnson
Enter your email: alice.johnson@example.com
Enter your password (min 6 characters): password123

✅ Registration successful! Welcome, Alice Johnson!
```

### 3. User Login

```
Enter your choice: 2

--- LOGIN ---
Enter your email: alice.johnson@example.com
Enter your password: password123

✅ Login successful! Welcome back, Alice Johnson!
```

### 4. Creating a Post

```
------------------------------------------------------------
MAIN MENU - Welcome, Alice Johnson!
------------------------------------------------------------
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
------------------------------------------------------------
Enter your choice: 1

--- CREATE POST ---
Enter your post content: Just finished an amazing workout! Feeling energized! 💪

✅ Post created successfully!
Post ID: 7
Content: Just finished an amazing workout! Feeling energized! 💪
```

### 5. Viewing All Posts

```
Enter your choice: 2

--- ALL POSTS ---
────────────────────────────────────────────────────────────
📝 Post ID: 6
👤 Author: Alice Williams (alice.williams@example.com)
🕐 Posted: 2024-01-15T14:30:00

💬 Content:
   Weekend vibes! Time to relax and recharge. 🏖️

❤️  Likes: 0
💬 Comments: 0
────────────────────────────────────────────────────────────

────────────────────────────────────────────────────────────
📝 Post ID: 5
👤 Author: Jane Smith (jane.smith@example.com)
🕐 Posted: 2024-01-15T14:25:00

💬 Content:
   Coffee and coding - the perfect combination! ☕

❤️  Likes: 1
💬 Comments: 0
────────────────────────────────────────────────────────────
```

### 6. Liking a Post

```
Enter your choice: 4

--- LIKE/UNLIKE POST ---
Enter post ID: 6

✅ Post liked successfully!
```

### 7. Commenting on a Post

```
Enter your choice: 5

--- COMMENT ON POST ---
Enter post ID: 6
Enter your comment: That sounds amazing! Enjoy your weekend! 🌴

✅ Comment added successfully!
Comment ID: 6
```

### 8. Viewing Comments

```
Enter your choice: 6

--- VIEW COMMENTS ---
Enter post ID: 6

Comments for Post ID 6:

  👤 Alice Johnson (alice.johnson@example.com)
  💬 That sounds amazing! Enjoy your weekend! 🌴
  🕐 2024-01-15T15:00:00
```

### 9. Following a User

```
Enter your choice: 7

--- FOLLOW/UNFOLLOW USER ---
Enter user ID to follow/unfollow: 2

✅ Followed successfully!
```

### 10. Viewing Followers/Following

```
Enter your choice: 9

--- MY FOLLOWERS/FOLLOWING ---

Following (1):
  👤 Jane Smith (jane.smith@example.com)

Followers (0):
  No one
```

### 11. Searching Users

```
Enter your choice: 8

--- SEARCH USERS ---
Enter name to search: john

Found Users:

  ID: 1
  Name: John Doe
  Email: john.doe@example.com

  ID: 3
  Name: Bob Johnson
  Email: bob.johnson@example.com
```

### 12. Logout

```
Enter your choice: 10
👋 Logged out successfully!
```

## 📊 Sample Data

The application comes with pre-loaded sample data:

### Sample Users (Password: `password123`)
1. John Doe - john.doe@example.com
2. Jane Smith - jane.smith@example.com
3. Bob Johnson - bob.johnson@example.com
4. Alice Williams - alice.williams@example.com

### Sample Posts
- 6 sample posts from different users
- Various content types (text, emojis, etc.)

### Sample Comments
- 5 comments on various posts

### Sample Likes
- 10 likes distributed across posts

### Sample Follows
- 8 follow relationships between users

## 🔐 Security Features

- **Password Hashing**: All passwords are hashed using BCrypt
- **Email Validation**: Email format validation and uniqueness check
- **Input Validation**: All user inputs are validated
- **Exception Handling**: Comprehensive error handling with user-friendly messages

## 📝 Notes

- The application uses `CommandLineRunner` for console interaction
- All database operations are transactional
- Logging is configured for debugging (check console output)
- The application automatically creates the database and tables on first run
- Sample data is loaded automatically from `data.sql`

## 🐛 Troubleshooting

### Issue: Cannot connect to MySQL
**Solution**: 
- Ensure MySQL server is running
- Check database credentials in `application.properties`
- Verify MySQL port (default: 3306)

### Issue: Port 8080 already in use
**Solution**: 
- Change port in `application.properties`: `server.port=8081`

### Issue: Maven build fails
**Solution**:
- Check Java version: `java -version` (should be 17+)
- Clean Maven cache: `mvn clean`
- Delete `.m2` repository if corrupted

### Issue: Database not created
**Solution**:
- Check MySQL user permissions
- Manually create database: `CREATE DATABASE social_media_db;`
- Update `application.properties` to remove `createDatabaseIfNotExist=true`

## 📞 Support

For issues or questions:
1. Check the logs in the console output
2. Verify all prerequisites are installed
3. Ensure MySQL is running and accessible
4. Review the `application.properties` configuration

## 📄 License

This project is created for educational purposes.

---

**Built with ❤️ using Spring Boot**

