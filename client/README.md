# DevPilot client

The DevPilot web client is built with Next.js. It includes a responsive product
landing page, GitHub OAuth sign-in, an optimistic Proxy route guard, session
verification, and the authenticated workspace at `/dashboard`.

## Local development

1. Copy `.env.example` to `.env.local` and set `NEXT_PUBLIC_API_URL` to the
   backend origin.
2. Start the backend and the Next.js client:

   ```bash
   npm run dev
   ```

3. Open [http://localhost:3000](http://localhost:3000).

The backend must allow the client origin in its CORS configuration and use the
same frontend origin for the OAuth success and failure redirects.

The Proxy protects `/dashboard` by checking for the backend's
`DEVPILOT_SESSION` cookie. This is an optimistic navigation check, not an
authorization boundary; backend endpoints must continue validating the session.
For local development, use `localhost` consistently for both frontend and
backend. In deployment, the frontend and backend must share a cookie domain for
the frontend Proxy to receive that session cookie.

## Backend integration status

The client uses `GET /api/auth/login-url`, `GET /api/auth/me`, and
`POST /api/auth/logout` with browser credentials for session-based GitHub OAuth.
The current backend does not yet expose repository discovery, indexing, or RAG
search APIs, so repository selection and question submission remain disabled in
the authenticated workspace rather than displaying fabricated results.
