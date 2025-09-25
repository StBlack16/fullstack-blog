-- Table that strores the data of demo users
INSERT INTO users (id, username, email)
SELECT 1, 'demo', 'demo@example.com'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE id = 1);

-- Table that strores the data of demo posts
INSERT INTO posts (id, title, content, created_at, author_id)
SELECT 1, 'Welcome Post', 'This is your first blog post!', CURRENT_TIMESTAMP, 1
WHERE NOT EXISTS (SELECT 1 FROM posts WHERE id = 1);

-- Table that strores the data of demo comments
INSERT INTO comments (id, content, created_at, post_id, author_id)
SELECT 1, 'Nice post!', CURRENT_TIMESTAMP, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM comments WHERE id = 1);