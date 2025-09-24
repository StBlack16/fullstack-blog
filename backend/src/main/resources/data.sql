-- Demo user
INSERT INTO users (id, username, email) VALUES (1, 'demo', 'demo@example.com')
ON DUPLICATE KEY UPDATE username='demo', email='demo@example.com';

-- Demo post
INSERT INTO posts (id, title, content, created_at, author_id)
VALUES (1, 'Welcome Post', 'This is your first blog post!', NOW(), 1)
ON DUPLICATE KEY UPDATE title='Welcome Post', content='This is your first blog post!';

-- Demo comment
INSERT INTO comments (id, content, created_at, author_id, post_id)
VALUES (1, 'Nice post!', NOW(), 1, 1)
ON DUPLICATE KEY UPDATE content='Nice post!';