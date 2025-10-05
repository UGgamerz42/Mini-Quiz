Mini Quiz App (Spring Boot + React + Vite)

Overview
This is a minimal quiz application with:
- Spring Boot backend (Java, Maven)
- React + Vite frontend
- Basic Auth security with in‑memory users

Default credentials
- User: user / userpass (can take quizzes)
- Admin: admin / adminpass (can manage questions)

Prerequisites
- Java JDK 17+ (JDK 21 recommended)
- Maven 3.8+
- Node.js 18+ (Node 20 LTS recommended)

Quick start
Open two PowerShell windows.

Backend (Window A)
```
cd "C:\Mini Project 1.1\backend"
mvn clean package -DskipTests
mvn spring-boot:run
```
The API serves on http://localhost:8080

Frontend (Window B)
```
cd "C:\Mini Project 1.1\frontend"
npm ci
npm run dev
```
The UI serves on http://localhost:5173

First login
- Open the frontend URL above
- Log in with user/userpass to take a quiz
- To access Admin (in the app header), log in with admin/adminpass

API at a glance
- GET /api/quiz/{count}: Fetches a number of questions (auth required)
- POST /api/quiz/evaluate: Evaluates submitted answers, body: `{ "answers": { "<questionId>": <optionId> } }` (auth required)
- GET /api/admin/questions: List all questions (admin only)
- POST /api/admin/questions: Create a question (admin only)

Ports and CORS
- Backend: 8080
- Frontend: 5173
- CORS allows http://localhost:5173 by default (see `backend/src/main/java/com/example/quiz/config/CorsConfig.java`)

Installing required tools (Windows tips)

Node.js (via NVM for Windows)
```
# Install NVM (download nvm-setup.exe from the official repo, then reopen PowerShell)
nvm install 20.17.0
nvm use 20.17.0
node -v
npm -v
```

Java and Maven (via winget)
```
winget install --id Microsoft.OpenJDK.21 -e   # or Oracle.JDK.21
winget install --id Apache.Maven -e
java -version
mvn -v
```

Project scripts
Frontend
```
cd frontend
npm ci              # install exact lockfile deps
npm run dev         # start dev server
npm run build       # production build
```

Backend
```
cd backend
mvn clean package -DskipTests
mvn spring-boot:run
```

Troubleshooting
- npm: command not found
  - Install Node.js (recommend NVM). Close and reopen PowerShell after install.
  - Ensure `node -v` and `npm -v` print versions.

- 401 Unauthorized from API
  - Include Basic Auth. The frontend does this automatically after login.
  - Use user/userpass or admin/adminpass.

- Port already in use (8080 or 5173)
  - Stop the other process or change the port (Vite: `--port`, Spring: `server.port` in `application.yml`).

- CORS errors in browser
  - Ensure you use the frontend on http://localhost:5173 while backend runs on 8080.
  - The default `CorsConfig` already allows 5173.

- JAVA_HOME issues
  - Set JAVA_HOME to your JDK folder and reopen terminal:
    `setx JAVA_HOME "C:\Program Files\Java\jdk-21"`

Notes
- Seed data: the backend seeds a couple of sample questions on first run (see `DataSeeder.java`).
- Security: in‑memory users defined in `SecurityConfig.java`.

Public access option
- If you want anyone to take the quiz without logging in, this repo is already configured for that by allowing `/api/quiz/**` without auth and by letting the UI access the quiz without login. Admin endpoints remain protected.

Run continuously (keep it running)
- Easiest on Windows: use two terminals you leave open, or register background services:
  - Use NSSM to run backend as a service: `https://nssm.cc/` (wrap `java -jar backend/target/*.jar` after `mvn package`).
  - Or use PM2 for the frontend preview server: `npm i -g pm2` then `pm2 start npm --name quiz-ui -- run dev`.
  - For production, build the frontend (`npm run build`) and serve with a static server (Nginx/IIS), and run the backend `jar` with a Windows Service (NSSM) or on a server (VM or cloud instance).

Deploy options
- Single Windows machine (local LAN):
  1) Backend: `mvn clean package` then `java -jar backend/target/*.jar` (open port 8080 in firewall).
  2) Frontend: `cd frontend && npm run build` then copy `frontend/dist` to a static server (e.g., IIS or `npx serve dist -l 5173`).
  3) Point the frontend to the backend URL if on different host/port (update CORS in `CorsConfig`).

- Docker (optional):
  - Create a Dockerfile for backend and a simple Nginx container for the built frontend; compose them. (Ask me if you want me to add these files.)

Push to GitHub
```
cd "C:\Mini Project 1.1"
git init
git branch -M main
git add .
git commit -m "Initial commit: Spring Boot + React quiz"
# Create an empty repo on GitHub, then run:
git remote add origin https://github.com/<your-username>/<repo-name>.git
git push -u origin main
```

After pushing, you can enable GitHub Actions later for CI (build backend with Maven and frontend with Node). Ask me and I’ll add a ready-to-use workflow.

# Online Quiz/Test Platform

Backend: Spring Boot 3, H2, JPA, Security (HTTP Basic)
Frontend: React (Vite)

## Run Backend

1. Open terminal:
```bash
cd backend
mvn spring-boot:run
```
- Server: http://localhost:8080
- Users:
  - user / userpass (ROLE_USER)
  - admin / adminpass (ROLE_ADMIN)
- H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:quizdb)

## Run Frontend

In another terminal:
```bash
cd frontend
npm install
npm run dev
```
- App: http://localhost:5173
- Login with Basic credentials above

## API
- GET /api/quiz/{count} -> list of questions (id, text, options)
- POST /api/quiz/evaluate -> { answers: { [questionId]: optionId } } -> { correct, total }

## Notes
- Admin UI is a placeholder; write endpoints for CRUD to persist new questions.
- Add CORS if serving frontend from another origin.

