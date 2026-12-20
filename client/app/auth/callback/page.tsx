"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { Braces, CircleCheck, TriangleAlert } from "lucide-react";

import { getCurrentUser } from "@/lib/auth";

export default function AuthCallbackPage() {
  const router = useRouter();
  const [error, setError] = useState("");

  useEffect(() => {
    let active = true;

    getCurrentUser()
      .then((user) => {
        if (!active) return;
        if (user) {
          router.replace("/dashboard");
        } else {
          router.replace("/login?error=session_not_found");
        }
      })
      .catch(() => {
        if (active) {
          // Keep provider and server details out of the client-facing page.
          setError("Could not verify your GitHub session. Please try signing in again.");
        }
      });

    return () => {
      active = false;
    };
  }, [router]);

  return (
    <main className="callback-page">
      <div className="callback-card">
        <div className={`callback-icon ${error ? "callback-icon-error" : ""}`}>
          {error ? <TriangleAlert size={22} /> : <CircleCheck size={22} />}
        </div>
        <div className="brand-lockup callback-brand">
          <span className="brand-mark"><Braces size={18} /></span>
          <span>devpilot<span className="brand-period">.</span></span>
        </div>
        <h1>{error ? "Almost there" : "Connecting your account"}</h1>
        <p>{error || "Verifying your GitHub session and preparing your workspace…"}</p>
        {error && <Link href="/login" className="callback-retry">Back to sign in <span>→</span></Link>}
      </div>
    </main>
  );
}
