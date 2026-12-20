export interface AppUser {
  id: string;
  githubId: number;
  githubUsername: string;
  displayName: string | null;
  avatarUrl: string | null;
}

interface LoginUrlResponse {
  url: string;
}

const API_BASE_URL = (
  process.env.NEXT_PUBLIC_API_URL ?? "http://localhost:8080"
).replace(/\/+$/, "");

async function fetchFromApi(path: string, init?: RequestInit): Promise<Response> {
  const controller = new AbortController();
  const timeoutId = setTimeout(() => controller.abort(), 10_000);

  try {
    return await fetch(`${API_BASE_URL}${path}`, {
      ...init,
      signal: controller.signal,
    });
  } catch (error) {
    if (controller.signal.aborted) {
      throw new Error(
        "DevPilot’s backend did not respond. Make sure it is running and NEXT_PUBLIC_API_URL is correct.",
      );
    }
    throw error;
  } finally {
    clearTimeout(timeoutId);
  }
}

function isAppUser(value: unknown): value is AppUser {
  return (
    typeof value === "object" &&
    value !== null &&
    "id" in value &&
    typeof value.id === "string" &&
    "githubId" in value &&
    typeof value.githubId === "number" &&
    "githubUsername" in value &&
    typeof value.githubUsername === "string" &&
    "displayName" in value &&
    (typeof value.displayName === "string" || value.displayName === null) &&
    "avatarUrl" in value &&
    (typeof value.avatarUrl === "string" || value.avatarUrl === null)
  );
}

function isLoginUrlResponse(value: unknown): value is LoginUrlResponse {
  return (
    typeof value === "object" &&
    value !== null &&
    "url" in value &&
    typeof value.url === "string" &&
    value.url.length > 0
  );
}

export async function getCurrentUser(): Promise<AppUser | null> {
  const response = await fetchFromApi("/api/auth/me", {
    credentials: "include",
    headers: { Accept: "application/json" },
    cache: "no-store",
  });

  if (response.status === 401) return null;
  if (!response.ok) {
    throw new Error(`Could not load your account (HTTP ${response.status}).`);
  }

  const user: unknown = await response.json();
  if (!isAppUser(user)) {
    throw new Error("The server returned an invalid account response.");
  }
  return user;
}

export async function getGithubLoginUrl(): Promise<string> {
  const response = await fetchFromApi("/api/auth/login-url", {
    credentials: "include",
    headers: { Accept: "application/json" },
    cache: "no-store",
  });

  if (!response.ok) {
    throw new Error(`Could not start GitHub sign-in (HTTP ${response.status}).`);
  }

  const result: unknown = await response.json();
  if (!isLoginUrlResponse(result)) {
    throw new Error("The server did not return a valid GitHub sign-in URL.");
  }

  return new URL(result.url, `${API_BASE_URL}/`).toString();
}

export async function logout(): Promise<void> {
  const response = await fetchFromApi("/api/auth/logout", {
    method: "POST",
    credentials: "include",
  });

  if (!response.ok) {
    throw new Error(`Could not sign out (HTTP ${response.status}).`);
  }
}
