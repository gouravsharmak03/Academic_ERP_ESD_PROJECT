import { ArrowRight, BadgeCheck, Building2, ShieldCheck } from 'lucide-react';

export default function LoginPage() {
  const params = new URLSearchParams(window.location.search);
  const hasError = params.get('loginError') === 'true' || params.has('error');

  return (
    <main className="login-layout">
      <section className="login-art">
        <div className="brand brand-light"><span className="brand-mark"><Building2 size={21} /></span><span>Academic<span>ERP</span></span></div>
        <div className="art-copy">
          <span className="eyebrow">EMPLOYEE SELF-SERVICE</span>
          <h1>Your work.<br />Your records.<br /><em>All in one place.</em></h1>
          <p>A secure space to view your salary information and access your monthly payment records.</p>
        </div>
        <div className="art-footer"><ShieldCheck size={17} /> Secure institutional access</div>
        <div className="orb orb-one" /><div className="orb orb-two" />
      </section>
      <section className="login-panel">
        <div className="login-card">
          <div className="mobile-brand brand"><span className="brand-mark"><Building2 size={20} /></span><span>Academic<span>ERP</span></span></div>
          <div className="welcome-icon"><Building2 size={25} /></div>
          <span className="eyebrow">WELCOME TO YOUR PORTAL</span>
          <h2>Sign in to continue</h2>
          <p className="muted">Use your registered institutional Google account to securely access your employee salary records.</p>
          {hasError && <div className="alert">Sign-in could not be completed. Use your registered institutional Google account or contact ERP administration.</div>}
          <a className="google-button" href="/oauth2/authorization/google"><GoogleMark /> Continue with Google <ArrowRight size={17} /></a>
          <div className="security-note"><BadgeCheck size={17} /><span>Your account is verified before access is granted.</span></div>
          <div className="login-bottom">For authorised employees and ERP administrators only.</div>
        </div>
      </section>
    </main>
  );
}

function GoogleMark() {
  return <svg width="19" height="19" viewBox="0 0 48 48" aria-hidden="true"><path fill="#FFC107" d="M43.6 24.5c0-1.4-.1-2.8-.4-4.1H24v7.8h11a9.4 9.4 0 0 1-4.1 6.2v5.1h6.7c3.9-3.6 6-8.8 6-15Z"/><path fill="#34A853" d="M24 44c5.5 0 10.1-1.8 13.5-4.9l-6.7-5.1c-1.8 1.2-4 1.9-6.8 1.9-5.2 0-9.6-3.5-11.2-8.2H5.9v5.2A20 20 0 0 0 24 44Z"/><path fill="#4A90E2" d="M12.8 27.7a12 12 0 0 1 0-7.4v-5.2H5.9a20 20 0 0 0 0 17.8l6.9-5.2Z"/><path fill="#EA4335" d="M24 12.1c3 0 5.7 1 7.8 3.1l5.8-5.8A19.4 19.4 0 0 0 24 4 20 20 0 0 0 5.9 15.1l6.9 5.2c1.6-4.7 6-8.2 11.2-8.2Z"/></svg>;
}
