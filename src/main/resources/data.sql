--CREATE TABLE users (
--    id BIGINT AUTO_INCREMENT PRIMARY KEY,
--    username VARCHAR(100) NOT NULL UNIQUE,
--    email VARCHAR(150) NOT NULL UNIQUE,
--    password VARCHAR(255) NOT NULL,
--    avatar VARCHAR(255),
--    onlineStatus BOOLEAN NOT NULL
--);
--
---- Sample Users
--INSERT INTO users (username, email, password, avatar, onlineStatus)
--VALUES
--('john_doe', 'john@example.com', '$2a$10$8Wc8OqL5FQld2pGxp7Qpve3ZpeO4P75YpByFVswR1YoUJkFoYYv4i', 'avatar1.png', true),
--('jane_doe', 'jane@example.com', '$2a$10$8Wc8OqL5FQld2pGxp7Qpve3ZpeO4P75YpByFVswR1YoUJkFoYYv4i', 'avatar2.png', false),
--('mike_smith', 'mike@example.com', '$2a$10$8Wc8OqL5FQld2pGxp7Qpve3ZpeO4P75YpByFVswR1YoUJkFoYYv4i', NULL, true),
--('lisa_jones', 'lisa@example.com', '$2a$10$8Wc8OqL5FQld2pGxp7Qpve3ZpeO4P75YpByFVswR1YoUJkFoYYv4i', 'avatar4.png', false);

-- Password for all users = "password123"

-- Sample Messages
-- Messages
--INSERT INTO messages (sender, receiver, content, status, timestamp)
--VALUES
--(1, 2, 'Hello Jane, how are you?', 'DELIVERED', '2025-03-25 10:15:00'),
--(2, 1, 'Hi John! I’m good. How about you?', 'READ', '2025-03-25 10:16:00'),
--(3, 1, 'Are you joining the meeting?', 'DELIVERED', '2025-03-25 11:30:00'),
--(1, 3, 'Yes, I’ll be there shortly.', 'SENT', '2025-03-25 11:32:00');

--./mvnw spring-boot:run