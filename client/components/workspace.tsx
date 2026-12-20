"use client";

import { useEffect, useState } from "react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import {
  ArrowDown,
  ArrowUpRight,
  BookOpen,
  Braces,
  ChevronDown,
  CircleHelp,
  Clock3,
  GitBranch,
  Layers3,
  LogOut,
  MessageSquareText,
  Plus,
  ShieldCheck,
  Sparkles,
} from "lucide-react";

import { ModeToggle } from "@/components/ui/mode-toggle";
import { getCurrentUser, logout, type AppUser } from "@/lib/auth";

const promptIdeas = [
  "How does authentication work in this project?",
  "Where are API errors handled?",
  "Explain the database schema",
];

export default function Workspace() {
  const router = useRouter();
  const [user, setUser] = useState<AppUser | null>(null);
  const [loading, setLoading] = useState(true);
  const [sessionError, setSessionError] = useState("");
  const [signingOut, setSigningOut] = useState(false);
  const [logoutError, setLogoutError] = useState("");

  useEffect(() => {
    let active = true;

    getCurrentUser()
      .then((currentUser) => {
        if (!active) return;
        if (!currentUser) {
          router.replace("/login?error=session_not_found");
          return;
        }
        setUser(currentUser);
        setLoading(false);
      })
      .catch((error: unknown) => {
        if (!active) return;
        setSessionError(
          error instanceof Error
            ? error.message
            : "Could not verify your session. Please try again.",
        );
        setLoading(false);
      });

    return () => {
      active = false;
    };
  }, [router]);

  async function handleLogout() {
    setSigningOut(true);
    setLogoutError("");
    try {
      await logout();
      router.replace("/");
    } catch (error) {
      setLogoutError(
        error instanceof Error ? error.message : "Could not sign out. Try again.",
      );
    } finally {
      setSigningOut(false);
    }
  }

  if (loading) {
    return (
      <main className="app-loading" aria-label="Loading DevPilot">
        <div className="loading-mark"><Braces size={22} /></div>
        <span>Getting your workspace ready…</span>
      </main>
    );
  }

  if (!user) {
    return (
      <main className="callback-page">
        <div className="callback-card">
          <div className="callback-icon callback-icon-error"><CircleHelp size={22} /></div>
          <h1>Can’t verify your session</h1>
          <p>{sessionError || "Your session could not be verified."}</p>
          <Link href="/login" className="callback-retry">Back to sign in <span>→</span></Link>
        </div>
      </main>
    );
  }

  return (
    <main className="workspace">
      <aside className="workspace-sidebar">
        <Link className="brand-lockup sidebar-brand" href="/dashboard" aria-label="DevPilot workspace">
          <span className="brand-mark"><Braces size={19} strokeWidth={2.2} /></span>
          <span>devpilot<span className="brand-period">.</span></span>
        </Link>
        <div className="workspace-label">WORKSPACE</div>
        <button className="sidebar-nav-item active"><MessageSquareText size={17} /> Ask DevPilot <span className="nav-shortcut">⌘ K</span></button>
        <button className="sidebar-nav-item" disabled title="Repository management will be available when the backend repository API is ready"><GitBranch size={17} /> Repositories <span className="nav-count">—</span></button>

        <div className="sidebar-section-heading"><span>RECENT QUESTIONS</span><button aria-label="New question" disabled><Plus size={15} /></button></div>
        <div className="sidebar-empty"><Clock3 size={15} /><span>Your questions will appear here</span></div>

        <div className="sidebar-bottom">
          <div className="sidebar-help"><CircleHelp size={16} /><span>Help & documentation</span><ArrowUpRight size={13} /></div>
          <div className="sidebar-user">
            {user.avatarUrl ? (
              // GitHub profile images are provided by the authenticated user account.
              // eslint-disable-next-line @next/next/no-img-element
              <img src={user.avatarUrl} alt="" className="user-avatar" />
            ) : <span className="user-avatar user-avatar-fallback">{user.displayName?.[0] ?? user.githubUsername[0]}</span>}
            <div className="user-info"><strong>{user.displayName || user.githubUsername}</strong><small>@{user.githubUsername}</small></div>
            <button className="signout-button" onClick={handleLogout} disabled={signingOut} aria-label="Sign out" title="Sign out"><LogOut size={15} /></button>
          </div>
        </div>
      </aside>

      <section className="workspace-main">
        <header className="workspace-topbar">
          <div className="breadcrumb"><span>Workspace</span><span className="breadcrumb-divider">/</span><strong>Ask DevPilot</strong></div>
          <div className="topbar-actions"><span className="connection-badge"><span /> GitHub connected</span><ModeToggle /></div>
        </header>
        <div className="workspace-content">
          <div className="workspace-greeting">
            <div className="eyebrow"><span className="eyebrow-dot" /> YOUR DEVELOPER WORKSPACE</div>
            <h1>Hey, {user.displayName?.split(" ")[0] || user.githubUsername}<span className="greeting-wave">.</span></h1>
            <p>What would you like to understand in your code today?</p>
          </div>

          {logoutError && <div className="workspace-error" role="alert">{logoutError}</div>}

          <div className="search-panel">
            <div className="search-panel-top">
              <div className="repo-select-disabled"><GitBranch size={16} /><span>Choose a repository</span><ChevronDown size={15} /></div>
              <span className="search-mode"><Sparkles size={14} /> Repo-aware answers</span>
            </div>
            <div className="search-input-wrap">
              <textarea aria-label="Ask a question about your repository" placeholder="Ask a question about your codebase…" disabled />
              <button className="send-question-button" disabled aria-label="Send question"><ArrowUpRight size={17} /></button>
            </div>
            <div className="search-panel-bottom"><span>Search is ready when a repository is connected</span><span className="keyboard-hint"><kbd>⌘</kbd><kbd>↵</kbd> to ask</span></div>
          </div>

          <div className="workspace-notice">
            <span className="notice-icon"><Layers3 size={18} /></span>
            <div className="notice-copy"><strong>Your workspace is connected</strong><p>GitHub sign-in is working. Repository discovery, indexing, and RAG search are the next backend integrations.</p></div>
            <span className="notice-status"><span /> AUTHENTICATED</span>
          </div>

          <div className="suggestions-heading"><div><h2>Try asking</h2><p>Once repository search is enabled, start with a question like these.</p></div><BookOpen size={17} /></div>
          <div className="suggestion-list">
            {promptIdeas.map((prompt, index) => (
              <div className="suggestion-card" key={prompt}>
                <span className={`suggestion-number suggestion-number-${index + 1}`}>0{index + 1}</span>
                <span>{prompt}</span>
                <ArrowUpRight size={15} />
              </div>
            ))}
          </div>

          <div className="workspace-footnote"><span><ShieldCheck size={14} /> Private by design</span><span>Your GitHub access stays protected by OAuth.</span><ArrowDown size={14} /></div>
        </div>
        <footer className="workspace-footer"><span>DEVPILOT <span className="footer-dot">•</span> REPO INTELLIGENCE</span><span>Connected as @{user.githubUsername}</span></footer>
      </section>
    </main>
  );
}
