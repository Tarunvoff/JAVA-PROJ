package com.socialmedia.service;

import com.socialmedia.entity.Like;
import com.socialmedia.entity.Post;
import com.socialmedia.entity.User;
import com.socialmedia.exception.ResourceNotFoundException;
import com.socialmedia.repository.LikeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LikeService {
    
    private static final Logger logger = LoggerFactory.getLogger(LikeService.class);
    
    @Autowired
    private LikeRepository likeRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PostService postService;
    
    public Like likePost(Long userId, Long postId) {
        logger.info("User ID: {} liking post ID: {}", userId, postId);
        
        // Check if already liked
        if (likeRepository.existsByUserIdAndPostId(userId, postId)) {
            logger.info("Post already liked by user");
            return likeRepository.findByUserIdAndPostId(userId, postId).orElseThrow();
        }
        
        // Get user and post
        User user = userService.getUserById(userId);
        Post post = postService.getPostById(postId);
        
        // Create like
        Like like = new Like();
        like.setUser(user);
        like.setPost(post);
        
        Like savedLike = likeRepository.save(like);
        logger.info("Post liked successfully");
        
        return savedLike;
    }
    
    public void unlikePost(Long userId, Long postId) {
        logger.info("User ID: {} unliking post ID: {}", userId, postId);
        
        Like like = likeRepository.findByUserIdAndPostId(userId, postId)
                .orElseThrow(() -> new ResourceNotFoundException("Like not found"));
        
        likeRepository.delete(like);
        logger.info("Post unliked successfully");
    }
    
    public boolean isPostLikedByUser(Long userId, Long postId) {
        return likeRepository.existsByUserIdAndPostId(userId, postId);
    }
    
    public Long getLikeCount(Long postId) {
        return likeRepository.countByPostId(postId);
    }
}
