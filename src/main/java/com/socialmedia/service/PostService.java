package com.socialmedia.service;

import com.socialmedia.entity.Post;
import com.socialmedia.entity.User;
import com.socialmedia.exception.ResourceNotFoundException;
import com.socialmedia.exception.ValidationException;
import com.socialmedia.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PostService {
    
    private static final Logger logger = LoggerFactory.getLogger(PostService.class);
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private LikeService likeService;
    
    @Autowired
    private CommentService commentService;
    
    public Post createPost(Long userId, String content) {
        logger.info("Creating post for user ID: {}", userId);
        
        // Validate content
        if (content == null || content.trim().isEmpty()) {
            throw new ValidationException("Post content cannot be empty");
        }
        
        // Get user
        User user = userService.getUserById(userId);
        
        // Create post
        Post post = new Post();
        post.setContent(content.trim());
        post.setUser(user);
        
        Post savedPost = postRepository.save(post);
        logger.info("Post created successfully with ID: {}", savedPost.getId());
        
        return savedPost;
    }
    
    public List<Post> getAllPosts() {
        logger.info("Fetching all posts");
        return postRepository.findAllOrderByCreatedAtDesc();
    }
    
    public List<Post> getPostsByUserId(Long userId) {
        logger.info("Fetching posts for user ID: {}", userId);
        userService.getUserById(userId); // Validate user exists
        return postRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
    
    public Post getPostById(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with ID: " + postId));
    }
    
    public void deletePost(Long postId, Long userId) {
        logger.info("Deleting post ID: {} by user ID: {}", postId, userId);
        
        Post post = getPostById(postId);
        
        // Check if user owns the post
        if (!post.getUser().getId().equals(userId)) {
            throw new ValidationException("You can only delete your own posts");
        }
        
        postRepository.delete(post);
        logger.info("Post deleted successfully");
    }
}
