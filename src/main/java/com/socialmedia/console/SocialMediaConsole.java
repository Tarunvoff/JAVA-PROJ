package com.socialmedia.console;

import com.socialmedia.entity.*;
import com.socialmedia.exception.GlobalExceptionHandler;
import com.socialmedia.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class SocialMediaConsole implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(SocialMediaConsole.class);
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PostService postService;
    
    @Autowired
    private CommentService commentService;
    
    @Autowired
    private LikeService likeService;
    
    @Autowired
    private UserFollowService userFollowService;
    
    @Autowired
    private GlobalExceptionHandler exceptionHandler;
    
    private final Scanner scanner = new Scanner(System.in);
    private User currentUser = null;
    
    @Override
    public void run(String... args) {
        logger.info("Starting Social Media Console Application");
        printWelcomeMessage();
        showMainMenu();
    }
    
    private void printWelcomeMessage() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   WELCOME TO MINI SOCIAL MEDIA CONSOLE APPLICATION");
        System.out.println("=".repeat(60) + "\n");
    }
    
    private void showMainMenu() {
        while (true) {
            if (currentUser == null) {
                showGuestMenu();
            } else {
                showUserMenu();
            }
        }
    }
    
    private void showGuestMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("MAIN MENU (Not Logged In)");
        System.out.println("-".repeat(60));
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View All Posts");
        System.out.println("4. Exit");
        System.out.println("-".repeat(60));
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1" -> handleRegister();
            case "2" -> handleLogin();
            case "3" -> viewAllPosts();
            case "4" -> {
                System.out.println("\n👋 Thank you for using Mini Social Media! Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("❌ Invalid choice. Please try again.");
        }
    }
    
    private void showUserMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("MAIN MENU - Welcome, " + currentUser.getName() + "!");
        System.out.println("-".repeat(60));
        System.out.println("1. Create Post");
        System.out.println("2. View All Posts");
        System.out.println("3. View My Posts");
        System.out.println("4. Like/Unlike a Post");
        System.out.println("5. Comment on a Post");
        System.out.println("6. View Comments");
        System.out.println("7. Follow/Unfollow User");
        System.out.println("8. Search Users");
        System.out.println("9. View My Followers/Following");
        System.out.println("10. Logout");
        System.out.println("-".repeat(60));
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1" -> handleCreatePost();
            case "2" -> viewAllPosts();
            case "3" -> viewMyPosts();
            case "4" -> handleLikeUnlikePost();
            case "5" -> handleCommentOnPost();
            case "6" -> handleViewComments();
            case "7" -> handleFollowUnfollow();
            case "8" -> handleSearchUsers();
            case "9" -> handleViewFollows();
            case "10" -> {
                System.out.println("👋 Logged out successfully!");
                currentUser = null;
            }
            default -> System.out.println("❌ Invalid choice. Please try again.");
        }
    }
    
    private void handleRegister() {
        try {
            System.out.println("\n--- REGISTER NEW USER ---");
            System.out.print("Enter your name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter your email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Enter your password (min 6 characters): ");
            String password = scanner.nextLine();
            
            User user = userService.registerUser(name, email, password);
            System.out.println("\n✅ Registration successful! Welcome, " + user.getName() + "!");
            currentUser = user;
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleLogin() {
        try {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Enter your email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Enter your password: ");
            String password = scanner.nextLine();
            
            User user = userService.loginUser(email, password);
            System.out.println("\n✅ Login successful! Welcome back, " + user.getName() + "!");
            currentUser = user;
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleCreatePost() {
        try {
            System.out.println("\n--- CREATE POST ---");
            System.out.print("Enter your post content: ");
            String content = scanner.nextLine().trim();
            
            Post post = postService.createPost(currentUser.getId(), content);
            System.out.println("\n✅ Post created successfully!");
            System.out.println("Post ID: " + post.getId());
            System.out.println("Content: " + post.getContent());
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void viewAllPosts() {
        try {
            System.out.println("\n--- ALL POSTS ---");
            List<Post> posts = postService.getAllPosts();
            
            if (posts.isEmpty()) {
                System.out.println("No posts available yet.");
                return;
            }
            
            for (Post post : posts) {
                printPost(post);
            }
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void viewMyPosts() {
        try {
            System.out.println("\n--- MY POSTS ---");
            List<Post> posts = postService.getPostsByUserId(currentUser.getId());
            
            if (posts.isEmpty()) {
                System.out.println("You haven't posted anything yet.");
                return;
            }
            
            for (Post post : posts) {
                printPost(post);
            }
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleLikeUnlikePost() {
        try {
            System.out.println("\n--- LIKE/UNLIKE POST ---");
            System.out.print("Enter post ID: ");
            Long postId = Long.parseLong(scanner.nextLine().trim());
            
            boolean isLiked = likeService.isPostLikedByUser(currentUser.getId(), postId);
            
            if (isLiked) {
                likeService.unlikePost(currentUser.getId(), postId);
                System.out.println("\n✅ Post unliked successfully!");
            } else {
                likeService.likePost(currentUser.getId(), postId);
                System.out.println("\n✅ Post liked successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid post ID format.");
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleCommentOnPost() {
        try {
            System.out.println("\n--- COMMENT ON POST ---");
            System.out.print("Enter post ID: ");
            Long postId = Long.parseLong(scanner.nextLine().trim());
            
            System.out.print("Enter your comment: ");
            String text = scanner.nextLine().trim();
            
            Comment comment = commentService.addComment(currentUser.getId(), postId, text);
            System.out.println("\n✅ Comment added successfully!");
            System.out.println("Comment ID: " + comment.getId());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid post ID format.");
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleViewComments() {
        try {
            System.out.println("\n--- VIEW COMMENTS ---");
            System.out.print("Enter post ID: ");
            Long postId = Long.parseLong(scanner.nextLine().trim());
            
            List<Comment> comments = commentService.getCommentsByPostId(postId);
            
            if (comments.isEmpty()) {
                System.out.println("No comments on this post yet.");
                return;
            }
            
            System.out.println("\nComments for Post ID " + postId + ":");
            for (Comment comment : comments) {
                System.out.println("\n  👤 " + comment.getUser().getName() + " (" + comment.getUser().getEmail() + ")");
                System.out.println("  💬 " + comment.getText());
                System.out.println("  🕐 " + comment.getCreatedAt());
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid post ID format.");
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleFollowUnfollow() {
        try {
            System.out.println("\n--- FOLLOW/UNFOLLOW USER ---");
            System.out.print("Enter user ID to follow/unfollow: ");
            Long userId = Long.parseLong(scanner.nextLine().trim());
            
            boolean isFollowing = userFollowService.isFollowing(currentUser.getId(), userId);
            
            if (isFollowing) {
                userFollowService.unfollowUser(currentUser.getId(), userId);
                System.out.println("\n✅ Unfollowed successfully!");
            } else {
                userFollowService.followUser(currentUser.getId(), userId);
                System.out.println("\n✅ Followed successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid user ID format.");
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleSearchUsers() {
        try {
            System.out.println("\n--- SEARCH USERS ---");
            System.out.print("Enter name to search: ");
            String name = scanner.nextLine().trim();
            
            List<User> users = userService.searchUsersByName(name);
            
            if (users.isEmpty()) {
                System.out.println("No users found with that name.");
                return;
            }
            
            System.out.println("\nFound Users:");
            for (User user : users) {
                System.out.println("\n  ID: " + user.getId());
                System.out.println("  Name: " + user.getName());
                System.out.println("  Email: " + user.getEmail());
            }
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void handleViewFollows() {
        try {
            System.out.println("\n--- MY FOLLOWERS/FOLLOWING ---");
            
            List<UserFollow> following = userFollowService.getFollowing(currentUser.getId());
            List<UserFollow> followers = userFollowService.getFollowers(currentUser.getId());
            
            System.out.println("\nFollowing (" + following.size() + "):");
            if (following.isEmpty()) {
                System.out.println("  No one");
            } else {
                for (UserFollow follow : following) {
                    System.out.println("  👤 " + follow.getFollowing().getName() + " (" + follow.getFollowing().getEmail() + ")");
                }
            }
            
            System.out.println("\nFollowers (" + followers.size() + "):");
            if (followers.isEmpty()) {
                System.out.println("  No one");
            } else {
                for (UserFollow follow : followers) {
                    System.out.println("  👤 " + follow.getFollower().getName() + " (" + follow.getFollower().getEmail() + ")");
                }
            }
        } catch (Exception e) {
            exceptionHandler.handleException(e);
        }
    }
    
    private void printPost(Post post) {
        Long likeCount = likeService.getLikeCount(post.getId());
        Long commentCount = (long) commentService.getCommentsByPostId(post.getId()).size();
        boolean isLiked = currentUser != null && likeService.isPostLikedByUser(currentUser.getId(), post.getId());
        
        System.out.println("\n" + "─".repeat(60));
        System.out.println("📝 Post ID: " + post.getId());
        System.out.println("👤 Author: " + post.getUser().getName() + " (" + post.getUser().getEmail() + ")");
        System.out.println("🕐 Posted: " + post.getCreatedAt());
        System.out.println("\n💬 Content:");
        System.out.println("   " + post.getContent());
        System.out.println("\n❤️  Likes: " + likeCount + (isLiked ? " (You liked this)" : ""));
        System.out.println("💬 Comments: " + commentCount);
        System.out.println("─".repeat(60));
    }
}
