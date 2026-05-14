# Comics Website — Project Roadmap

> **Stack**: Next.js · Spring Boot · PostgreSQL · (optional: Cloudinary or S3 for images)

---

## Stack Overview & Rationale

| Layer | Tech | Why |
|---|---|---|
| Frontend | Next.js 14 (App Router) | SSR/SSG for SEO, image optimization built-in |
| Backend | Spring Boot 3 | REST API, strong typing, JPA for DB |
| Database | PostgreSQL | Relational, great for structured comic metadata |
| Auth | NextAuth.js (frontend) + Spring Security (backend) | Industry standard |
| Image storage | Cloudinary (recommended) or local `/uploads` | Avoid storing blobs in Postgres |

---

## Phase 0 — Setup (Start Here)

**Goal**: Have both apps running locally and talking to each other.

1. **Backend**: Generate a Spring Boot project at [start.spring.io](https://start.spring.io)
   - Dependencies to add: `Spring Web`, `Spring Data JPA`, `PostgreSQL Driver`, `Spring Security`, `Lombok`
   - Package: `com.yourname.comics`

2. **Database**: Install PostgreSQL locally, create a `comics_db` database

3. **Frontend**: `npx create-next-app@latest comics-front --app --ts --tailwind`

4. **Verify**: Call a test `/api/hello` endpoint from Next.js → Spring Boot

> **Token tip**: Once setup is done, open a **new conversation** for each phase below.

---

## Phase 1 — Data Modeling

**Goal**: Design your database schema before writing any code.

Think about these entities and their relationships:
- `Comic` (title, description, cover image URL, author, publication date, genre)
- `Chapter` (number, title, published_at, belongs to a Comic)
- `Page` (order index, image URL, belongs to a Chapter)
- `User` (email, password hash, role: ADMIN / READER)

**Your task**: Draw an ERD (Entity Relationship Diagram) on paper or with a tool like [dbdiagram.io](https://dbdiagram.io). Then translate it to JPA `@Entity` classes in Spring Boot.

---

## Phase 2 — Backend API (Spring Boot)

**Goal**: Build a REST API with these endpoints.

Suggested endpoints to implement first:
```
GET    /api/comics          → list all comics
GET    /api/comics/{id}     → single comic with chapters
POST   /api/comics          → create (admin only)
POST   /api/comics/{id}/chapters  → add chapter
POST   /api/chapters/{id}/pages   → upload pages
```

**Concepts to learn**:
- Spring MVC `@RestController`, `@GetMapping`, `@PostMapping`
- Spring Data JPA repositories
- `@OneToMany` / `@ManyToOne` relationships
- `MultipartFile` for image uploads
- CORS configuration (needed for Next.js to call your API)

---

## Phase 3 — Image Upload Strategy

**Goal**: Decide where images live (important decision, do this early).

**Option A — Local storage** (simplest to start):
- Save files to `/uploads` folder on the server
- Serve them as static resources
- ⚠️ Won't work well in production

**Option B — Cloudinary** (recommended):
- Free tier is generous
- Spring Boot sends image → Cloudinary returns a URL → store URL in DB
- Next.js displays images directly from Cloudinary CDN

> Prompt suggestion for a new chat: *"I'm building a Spring Boot app. How do I integrate Cloudinary to upload images from a MultipartFile endpoint and store the returned URL in PostgreSQL?"*

---

## Phase 4 — Frontend Public Pages (Next.js)

**Goal**: Display comics to readers.

Pages to build:
- `/` — homepage, list of comics (use `fetch` in a Server Component)
- `/comics/[slug]` — comic detail + chapter list
- `/comics/[slug]/[chapter]` — page viewer (image slideshow)

**Concepts to learn**:
- Next.js App Router: Server vs Client Components
- `fetch` in server components (no useEffect needed)
- Dynamic routes with `[param]`
- `next/image` for optimized comic images

---

## Phase 5 — Admin Panel

**Goal**: Protected area to upload new comics and chapters.

- Route: `/admin` (protected by auth check)
- Forms: create comic, add chapter, upload pages (drag-and-drop ideally)
- Use `react-hook-form` for form management
- Multipart form submission to your Spring Boot API

---

## Phase 6 — Authentication

**Goal**: Only admins can access `/admin`.

- Use **NextAuth.js** on the frontend (credentials provider to start)
- Spring Boot validates a JWT token on protected endpoints
- Middleware in Next.js blocks `/admin` for unauthenticated users

> This phase is complex — dedicate a full new conversation to it.

---

## Recommended Learning Order

```
Phase 0 → Phase 1 → Phase 2 (no auth) → Phase 3 → Phase 4 → Phase 5 → Phase 6
```

Build the API without auth first. Add security at the end when everything works.

---

## Token-Saving Tips for Using Claude

- **One phase per conversation** — context is cleaner, answers are sharper
- **Paste only relevant code** — not your entire project
- **Be specific in prompts**: instead of "help me with Spring Boot", say:
  > *"I have this `@RestController` in Spring Boot 3. When I call POST /api/comics with a MultipartFile, I get a 415 error. Here is my controller: [code]"*
- Use **Claude Code** (terminal) for file generation tasks — it's faster for boilerplate
- Save this ROADMAP and refer back to it across conversations

---

## Where to Start Right Now

1. Complete **Phase 0** — get both apps running
2. Design your schema (**Phase 1**) on paper
3. Open a new conversation titled *"Spring Boot Comics API — Phase 2"* and paste your entity classes
