import { useEffect, useState } from 'react';
import { Building2, LogOut, ShieldCheck } from 'lucide-react';
import { getCurrentUser, logout } from '../services/api';
import Loading from '../components/Loading';

export default function AdminPage() {
  const [user, setUser] = useState(null);
  const [error, setError] = useState('');
  useEffect(() => {
    getCurrentUser().then(setUser).catch((err) => {
      if (err.status === 401) window.location.assign('/');
      else setError(err.message);
    });
  }, []);
  async function signOut() {
    try { await logout(); window.location.assign('/'); }
    catch (err) { setError(err.message); }
  }
  if (!user) return error ? <main className="page-shell"><div className="alert">{error}</div></main> : <Loading />;
  return <div className="app-shell"><aside className="sidebar"><div className="brand"><span className="brand-mark"><Building2 size={20}/></span><span>Academic<span>ERP</span></span></div><div className="side-label">ADMINISTRATION</div><div className="nav-item active"><ShieldCheck size={18}/> Admin overview</div><div className="sidebar-bottom"><div className="secure-pill"><ShieldCheck size={16}/> Authorised administrator</div><div className="side-user"><div className="avatar">{user.displayName?.[0] || 'A'}</div><div className="user-meta"><strong>{user.displayName}</strong><span>{user.email}</span></div></div></div></aside><main className="main-content"><header className="topbar"><div><span className="breadcrumb">Academic ERP</span><span className="breadcrumb-sep">/</span><strong>Admin overview</strong></div><button className="logout-button" onClick={signOut}><LogOut size={16}/> Sign out</button></header><div className="content-wrap"><div className="page-heading"><div><span className="eyebrow">ADMINISTRATOR WORKSPACE</span><h1>Welcome, {user.displayName}</h1><p>You are signed in with authorised ERP administrator access.</p></div></div>{error && <div className="alert">{error}</div>}<section className="employee-card"><div className="section-title"><div><span className="eyebrow">ACCOUNT ACCESS</span><h2>Administrator profile</h2></div><span className="status-tag"><span/> Verified account</span></div><div className="employee-details"><div className="detail-item"><span>Name</span><strong>{user.displayName}</strong></div><div className="detail-item"><span>Email</span><strong>{user.email}</strong></div><div className="detail-item"><span>Assigned role</span><strong>ROLE_ADMIN</strong></div><div className="detail-item"><span>Authentication</span><strong>Google OpenID Connect</strong></div></div></section><div className="alert">The current individual use case implements employee salary history. Administrative salary-management functions are outside this use case.</div></div></main></div>;
}
