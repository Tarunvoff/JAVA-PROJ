package com.socialmedia.service;

import com.socialmedia.entity.User;
import com.socialmedia.entity.UserFollow;
import com.socialmedia.exception.ResourceNotFoundException;
import com.socialmedia.exception.ValidationException;
import com.socialmedia.repository.UserFollowRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserFollowService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserFollowService.class);
    
    @Autowired
    private UserFollowRepository userFollowRepository;
    
    @Autowired
    private UserService userService;
    
    public UserFollow followUser(Long followerId, Long followingId) {
        logger.info("User ID: {} following user ID: {}", followerId, followingId);
        
        // Check if trying to follow self
        if (followerId.equals(followingId)) {
            throw new ValidationException("You cannot follow yourself");
        }
        
        // Check if already following
        if (userFollowRepository.existsByFollowerIdAndFollowingId(followerId, followingId)) {
            logger.info("Already following this user");
            return userFollowRepository.findByFollowerIdAndFollowingId(followerId, followingId).orElseThrow();
        }
        
        // Get users
        User follower = userService.getUserById(followerId);
        User following = userService.getUserById(followingId);
        
        // Create follow relationship
        UserFollow userFollow = new UserFollow();
        userFollow.setFollower(follower);
        userFollow.setFollowing(following);
        
        UserFollow savedFollow = userFollowRepository.save(userFollow);
        logger.info("User followed successfully");
        
        return savedFollow;
    }
    
    public void unfollowUser(Long followerId, Long followingId) {
        logger.info("User ID: {} unfollowing user ID: {}", followerId, followingId);
        
        UserFollow userFollow = userFollowRepository.findByFollowerIdAndFollowingId(followerId, followingId)
                .orElseThrow(() -> new ResourceNotFoundException("Follow relationship not found"));
        
        userFollowRepository.delete(userFollow);
        logger.info("User unfollowed successfully");
    }
    
    public boolean isFollowing(Long followerId, Long followingId) {
        return userFollowRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }
    
    public List<UserFollow> getFollowing(Long userId) {
        return userFollowRepository.findByFollowerId(userId);
    }
    
    public List<UserFollow> getFollowers(Long userId) {
        return userFollowRepository.findByFollowingId(userId);
    }
}
