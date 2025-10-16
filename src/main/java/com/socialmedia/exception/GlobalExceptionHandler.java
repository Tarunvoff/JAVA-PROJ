package com.socialmedia.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    public void handleException(Exception e) {
        if (e instanceof ValidationException) {
            logger.warn("Validation error: {}", e.getMessage());
            System.out.println("❌ Error: " + e.getMessage());
        } else if (e instanceof ResourceNotFoundException) {
            logger.warn("Resource not found: {}", e.getMessage());
            System.out.println("❌ Error: " + e.getMessage());
        } else {
            logger.error("Unexpected error: ", e);
            System.out.println("❌ An unexpected error occurred: " + e.getMessage());
        }
    }
}
