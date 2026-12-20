"use client";

import { useState } from "react";
import Link from "next/link";
import { useRouter, useSearchParams } from "next/navigation";
import { ArrowLeft, ArrowRight, Braces, GitBranch, LockKeyhole, ShieldCheck } from "lucide-react";

import { getGithubLoginUrl } from "@/lib/auth";

const authErrors: Record<string, string> = {
  oauth_failed: "GitHub sign-in did not finish. Please try again.",
  session_not_found: "We couldn’t verify your GitHub session. Please sign in again.",
};

export default function LoginForm() {
  const router = useRouter();
  const searchParams = useSearchParams();
  const errorCode = searchParams.get("error");
  const initialError = errorCode
    ? authErrors[errorCode] ?? "Sign-in failed. Please try again."
    : "";
  const [isConnecting, setIsConnecting] = useState(false);
  const [error, setError] = useState(initialError);

  async function handleGithubLogin() {
    setIsConnecting(true);
    setError("");

    try {
      window.location.assign(await getGithubLoginUrl());
    } catch (loginError) {
      setError(
        loginError instanceof Error
          ? loginError.message
          : "Could not connect to GitHub. Please try again.",
      );
      setIsConnecting(false);
    }
  }

  return (
    <main className="login-page">
      <header className="login-header">
        <Link className="brand-lockup" href="/" aria-label="DevPilot home">
          <span className="brand-mark"><Braces size={19} strokeWidth={2.2} /></span>
          <span>devpilot<span className="brand-period">.</span></span>
        </Link>
        <Link href="/" className="back-home"><ArrowLeft size={15} /> Back to home</Link>
      </header>
      <section className="login-card">
        <div className="login-icon"><GitBranch size={24} /></div>
        <div className="eyebrow login-eyebrow"><span className="eyebrow-dot" /> SECURE SIGN IN</div>
        <h1>Welcome to<br /><span>your codebase.</span></h1>
        <p className="login-description">Connect your GitHub account to give DevPilot context about your repositories.</p>

        {error && <div className="login-error" role="alert">{error}</div>}

        <button className="github-connect-button login-connect-button" onClick={handleGithubLogin} disabled={isConnecting}>
          <GitBranch size={19} />
          {isConnecting ? "Connecting to GitHub…" : "Continue with GitHub"}
          {!isConnecting && <ArrowRight size={17} className="connect-arrow" />}
        </button>
        <div className="login-divider"><span>YOUR ACCOUNT, YOUR CONTROL</span></div>
        <div className="login-assurances">
          <div><LockKeyhole size={15} /><span>Secure OAuth sign-in</span></div>
          <div><ShieldCheck size={15} /><span>Only the access you approve</span></div>
        </div>
        <p className="login-terms">By continuing, you’ll be redirected to GitHub to authorize DevPilot. Your password is never shared with us.</p>
        <button className="login-footer-link" onClick={() => router.push("/")}>Not ready yet? Explore DevPilot <ArrowRight size={14} /></button>
      </section>
      <footer className="login-bottom"><span>DEVPILOT <span className="footer-dot">•</span> BUILT FOR THE WAY YOU BUILD</span></footer>
    </main>
  );
}
