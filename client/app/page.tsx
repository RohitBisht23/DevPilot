"use client";

import { useEffect } from "react";
import {
  ArrowRight,
  ArrowUpRight,
  Braces,
  Check,
  ChevronDown,
  GitBranch,
  Layers3,
  LockKeyhole,
  Search,
  ShieldCheck,
  Sparkles,
} from "lucide-react";
import { useRouter } from "next/navigation";

import { ModeToggle } from "@/components/ui/mode-toggle";
import { getCurrentUser } from "@/lib/auth";

export default function Home() {
  const router = useRouter();

  useEffect(() => {
    let active = true;

    getCurrentUser()
      .then((user) => {
        if (active && user) router.replace("/dashboard");
      })
      .catch(() => {
        // The public landing page remains available while the backend is offline.
      });

    return () => {
      active = false;
    };
  }, [router]);

  return (
    <main className="welcome-page">
      <header className="welcome-header">
        <a className="brand-lockup" href="/" aria-label="DevPilot home">
          <span className="brand-mark"><Braces size={19} strokeWidth={2.2} /></span>
          <span>devpilot<span className="brand-period">.</span></span>
        </a>
        <div className="welcome-header-actions">
          <span className="header-note">Your codebase, understood.</span>
          <ModeToggle />
        </div>
      </header>

      <section className="welcome-hero">
        <div className="hero-copy">
          <div className="eyebrow"><span className="eyebrow-dot" /> YOUR AI REPO COMPANION</div>
          <h1>Find your way<br />around <span>any codebase.</span></h1>
          <p className="hero-description">
            Ask questions in plain English. DevPilot connects the dots across
            your repository, so you can spend less time searching and more
            time shipping.
          </p>
          <button className="github-connect-button" onClick={() => router.push("/login")}>
            <GitBranch size={19} />
            Continue with GitHub
            <ArrowRight size={17} className="connect-arrow" />
          </button>
          <div className="privacy-note">
            <LockKeyhole size={14} />
            Sign in securely with GitHub OAuth
          </div>
        </div>

        <div className="hero-visual" aria-label="Example DevPilot repository search">
          <div className="visual-glow" />
          <div className="preview-window">
            <div className="preview-topbar">
              <div className="window-dots"><i /><i /><i /></div>
              <div className="preview-repo"><GitBranch size={13} /> acme / storefront <ChevronDown size={13} /></div>
              <span className="preview-status"><span /> INDEXED</span>
            </div>
            <div className="preview-body">
              <div className="preview-greeting">
                <span className="preview-sparkle"><Sparkles size={16} /></span>
                <div><strong>Good morning, Alex</strong><small>Ask anything about your codebase</small></div>
              </div>
              <div className="preview-question">Where is the checkout flow handled?</div>
              <div className="preview-answer">
                <div className="answer-label"><Sparkles size={13} /> DEVPILOT ANSWER</div>
                <p>The checkout flow is orchestrated by <code>CheckoutProvider</code>, which coordinates cart validation, payment intent creation, and order confirmation.</p>
                <div className="source-card">
                  <div className="source-icon"><Braces size={15} /></div>
                  <div><strong>src / checkout / CheckoutProvider.tsx</strong><small>Lines 42–89 · 3 related references</small></div>
                  <ArrowUpRight size={14} />
                </div>
                <div className="source-card">
                  <div className="source-icon source-icon-purple"><Braces size={15} /></div>
                  <div><strong>src / api / orders.ts</strong><small>Lines 18–36 · order creation</small></div>
                  <ArrowUpRight size={14} />
                </div>
              </div>
              <div className="preview-composer"><Search size={16} /><span>Ask a follow-up…</span><kbd>↵</kbd></div>
            </div>
          </div>
          <div className="floating-chip chip-one"><span className="chip-check"><Check size={12} /></span> Answers with source code</div>
          <div className="floating-chip chip-two"><GitBranch size={14} /> Understands your whole repo</div>
        </div>
      </section>

      <section className="feature-strip" aria-label="DevPilot features">
        <div className="feature-item"><span className="feature-icon"><Search size={17} /></span><div><strong>Ask in plain English</strong><small>Get answers grounded in your code</small></div></div>
        <div className="feature-item"><span className="feature-icon feature-icon-blue"><Layers3 size={17} /></span><div><strong>Context across files</strong><small>Follow connections, not just keywords</small></div></div>
        <div className="feature-item"><span className="feature-icon feature-icon-purple"><ShieldCheck size={17} /></span><div><strong>Your GitHub permissions</strong><small>Secure OAuth, no passwords stored</small></div></div>
      </section>
      <footer className="welcome-footer"><span>DEVPILOT <span className="footer-dot">•</span> BUILT FOR THE WAY YOU BUILD</span><span>Less digging. More doing.</span></footer>
    </main>
  );
}
