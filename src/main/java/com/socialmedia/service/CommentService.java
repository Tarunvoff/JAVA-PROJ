package com.socialmedia.service;

import com.socialmedia.entity.Comment;
import com.socialmedia.entity.Post;
import com.socialmedia.entity.User;
import com.socialmedia.exception.ResourceNotFoundException;
import com.socialmedia.exception.ValidationException;
import com.socialmedia.repository.CommentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommentService {
    
    private static final Logger logger = LoggerFactory.getLogger(CommentService.class);
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PostService postService;
    
    public Comment addComment(Long userId, Long postId, String text) {
        logger.info("Adding comment to post ID: {} by user ID: {}", postId, userId);
        
        // Validate text
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("Comment text cannot be empty");
        }
        
        // Get user and post
        User user = userService.getUserById(userId);
        Post post = postService.getPostById(postId);
        
        // Create comment
        Comment comment = new Comment();
        comment.setText(text.trim());
        comment.setUser(user);
        comment.setPost(post);
        
        Comment savedComment = commentRepository.save(comment);
        logger.info("Comment added successfully with ID: {}", savedComment.getId());
        
        return savedComment;
    }
    
    public List<Comment> getCommentsByPostId(Long postId) {
        logger.info("Fetching comments for post ID: {}", postId);
        postService.getPostById(postId); // Validate post exists
        return commentRepository.findByPostIdOrderByCreatedAtDesc(postId);
    }
    
    public void deleteComment(Long commentId, Long userId) {
        logger.info("Deleting comment ID: {} by user ID: {}", commentId, userId);
        
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with ID: " + commentId));
        
        // Check if user owns the comment
        if (!comment.getUser().getId().equals(userId)) {
            throw new ValidationException("You can only delete your own comments");
        }
        
        commentRepository.delete(comment);
        logger.info("Comment deleted successfully");
    }
}
