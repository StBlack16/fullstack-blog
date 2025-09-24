# Fullstack Blog (Built with Spring Boot and Next.js)

## Overview
Minimal full-stack blog supporting CRUD for posts and comments. Backend is Spring Boot (H2 DB default), frontend is Next.js.

## Backend (Spring Boot)
1. `cd backend`
2. `./mvnw spring-boot:run` (or `mvn spring-boot:run`) — app runs on `http://localhost:8080`.
3. H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:blogdb`)

Endpoints:
- `GET /api/posts` - list posts
- `GET /api/posts/{id}` - get post (with comments)
- `POST /api/posts` - create post `{ title, content, authorId? }` (if no authorId, demo user created)
- `PUT /api/posts/{id}` - update post
- `DELETE /api/posts/{id}` - delete post
- `POST /api/comments` - create comment `{ content, postId, authorId? }`
- `DELETE /api/comments/{id}` - delete comment

## Frontend (Next.js)
1. `cd frontend`
2. `npm install`
3. `npm run dev` — runs on `http://localhost:3000`
4. Ensure backend is running at `http://localhost:8080`.

## Switching to MySQL
Edit `backend/src/main/resources/application.yml` datasource to MySQL URL and credentials and set `spring.jpa.hibernate.ddl-auto: update`.

## DB Schema (ER overview)
- `users` (id PK) 1-to-many → `posts` (author_id FK)
- `posts` (id PK) 1-to-many → `comments` (post_id FK)
- `comments` has `author_id` FK → `users`

## Figma / UI Design
I recommend creating a Figma file with screens:
- Home: post list + create CTA
- Post Detail: content + comments + comment form
- Post Form: create/edit
Share a view-only link in deliverables.

## Notes
- This is a minimal, easy-to-extend scaffold. Authentication is intentionally omitted for clarity.