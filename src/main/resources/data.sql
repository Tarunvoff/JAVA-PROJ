-- Sample Data for Testing

-- Insert Sample Users (passwords are hashed with BCrypt)
-- Default password for all users: "password123"
INSERT INTO users (name, email, password) VALUES
('John Doe', 'john.doe@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Jane Smith', 'jane.smith@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Bob Johnson', 'bob.johnson@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
('Alice Williams', 'alice.williams@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- Insert Sample Posts
INSERT INTO posts (content, user_id) VALUES
('Hello everyone! This is my first post on this social media platform!', 1),
('Just finished a great workout! Feeling energized! 💪', 2),
('Beautiful sunset today! Nature never ceases to amaze me. 🌅', 1),
('Working on a new project. Excited to share more details soon!', 3),
('Coffee and coding - the perfect combination! ☕', 2),
('Weekend vibes! Time to relax and recharge. 🏖️', 4);

-- Insert Sample Comments
INSERT INTO comments (text, user_id, post_id) VALUES
('Welcome to the platform!', 2, 1),
('Great job on staying active!', 1, 2),
('Amazing photo!', 3, 3),
('Looking forward to it!', 4, 4),
('Same here! Coffee is life!', 1, 5);

-- Insert Sample Likes
INSERT INTO likes (user_id, post_id) VALUES
(2, 1),
(3, 1),
(4, 1),
(1, 2),
(3, 2),
(2, 3),
(4, 3),
(1, 4),
(2, 4),
(3, 5);

-- Insert Sample Follows
INSERT INTO user_follows (follower_id, following_id) VALUES
(1, 2),
(1, 3),
(2, 1),
(2, 4),
(3, 1),
(3, 2),
(4, 1),
(4, 2);
