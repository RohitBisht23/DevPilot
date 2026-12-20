import { Suspense } from "react";
import LoginForm from "./login-form";

function LoginLoading() {
  return (
    <main className="app-loading" aria-label="Loading sign-in">
      <div className="loading-mark">D</div>
      <span>Preparing secure sign-in…</span>
    </main>
  );
}

export default function LoginPage() {
  return (
    <Suspense fallback={<LoginLoading />}>
      <LoginForm />
    </Suspense>
  );
}