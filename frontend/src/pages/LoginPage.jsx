
import { BadgeCheck, Building2, ShieldCheck } from 'lucide-react';

export default function LoginPage() {
  const params = new URLSearchParams(window.location.search);
  const hasError =
    params.get('loginError') === 'true' || params.has('error');

  return (
    <main className="login-layout">
      <header className="login-header">
        <div className="brand">
          <span className="brand-mark">
            <Building2 size={21} />
          </span>
          <span>Academic<span>ERP</span></span>
        </div>
        <span className="portal-label">
          <ShieldCheck size={15} />
          Secure Employee Portal
        </span>
      </header>

      <section className="login-main">
        <div className="login-decoration decoration-one" />
        <div className="login-decoration decoration-two" />

        <div className="login-card">
          <div className="login-card-top">
            <div className="welcome-icon">
              <Building2 size={27} />
            </div>
            <span className="eyebrow">EMPLOYEE SELF-SERVICE</span>
            <h1>Employee Salary Portal</h1>
            <p>
              Sign in using your registered institutional
              Google account to access your salary records.
            </p>
          </div>

          {hasError && (
            <div className="alert">
              Sign-in could not be completed. Use your registered
              institutional Google account or contact ERP administration.
            </div>
          )}

          <div className="login-divider">
            <span>ACCOUNT ACCESS</span>
          </div>

          <a
            className="google-button"
            href="/oauth2/authorization/google"
          >
            <GoogleMark />
            <span>Continue with Google</span>
          </a>

          <div className="security-note">
            <BadgeCheck size={17} />
            <span>Your account is verified before access is granted.</span>
          </div>

          <div className="login-bottom">
            <ShieldCheck size={15} />
            For authorised employees and ERP administrators only.
          </div>
        </div>
      </section>

      <footer className="login-footer">
        Academic ERP <span>•</span> Employee Salary Management
      </footer>
    </main>
  );
}

function GoogleMark() {
  return (
    <svg
      width="21"
      height="21"
      viewBox="0 0 48 48"
      aria-hidden="true"
    >
      <path
        fill="#4285F4"
        d="M43.6 24.5c0-1.4-.1-2.8-.4-4.1H24v7.8h11a9.4 9.4 0 0 1-4.1 6.2v5.1h6.7c3.9-3.6 6-8.8 6-15Z"
      />
      <path
        fill="#34A853"
        d="M24 44c5.5 0 10.1-1.8 13.5-4.9l-6.7-5.1c-1.8 1.2-4 1.9-6.8 1.9-5.2 0-9.6-3.5-11.2-8.2H5.9v5.2A20 20 0 0 0 24 44Z"
      />
      <path
        fill="#FBBC05"
        d="M12.8 27.7a12 12 0 0 1 0-7.4v-5.2H5.9a20 20 0 0 0 0 17.8l6.9-5.2Z"
      />
      <path
        fill="#EA4335"
        d="M24 12.1c3 0 5.7 1 7.8 3.1l5.8-5.8A19.4 19.4 0 0 0 24 4 20 20 0 0 0 5.9 15.1l6.9 5.2c1.6-4.7 6-8.2 11.2-8.2Z"
      />
    </svg>
  );
}
