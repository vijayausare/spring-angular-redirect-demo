# Portal Redirect POC (`main-app` -> `dashboard-app`)

A working proof of concept demonstrating how a primary Spring Boot application (`main-app`) securely launches a separate Angular application (`dashboard-app`) in a new browser tab using a short-lived, single-use launch code.

## Architecture Overview

| App | Tech Stack | Port | Responsibility |
| :--- | :--- | :--- | :--- |
| **`main-app`** | Spring Boot + Static HTML | `8080` | Authenticates the user, issues a 60-second one-time launch code, and verifies it once |
| **`dashboard-app`** | Angular (Standalone) | `4200` | Guards `/dashboard`, exchanges the launch code with `main-app`, and blocks direct/unauthorized visits |

### Request Flow

1. User clicks **Open Dashboard** in `main-app` (`http://localhost:8080/main-app.html`).
2. Browser opens a blank tab synchronously (`window.open('', '_blank')`) to avoid popup blockers.
3. `main-app` UI sends `POST /api/main-app/launch-dashboard` with `Authorization: Bearer <token>`.
4. `main-app` backend validates the token, stores a single-use `UUID` ticket (60s TTL), and returns:
   ```json
   { "redirectUrl": "http://localhost:4200/dashboard?code=<uuid>" }
