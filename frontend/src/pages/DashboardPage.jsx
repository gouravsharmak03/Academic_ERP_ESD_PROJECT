import { useEffect, useMemo, useState } from 'react';
import { BadgeIndianRupee, CalendarDays, Download, FileText, LogOut, ShieldCheck, Wallet } from 'lucide-react';
import { downloadSalarySlip, getCurrentUser, getSalaryHistory, logout } from '../services/api';
import Loading from '../components/Loading';
import AdminPage from './AdminPage';

const money = new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 2 });
const dateFormat = new Intl.DateTimeFormat('en-IN', { day: '2-digit', month: 'short', year: 'numeric' });

export default function DashboardPage() {
  const [user, setUser] = useState(null);
  const [salary, setSalary] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [downloading, setDownloading] = useState(null);

  useEffect(() => {
    let active = true;
    getCurrentUser()
      .then(async (currentUser) => {
        if (!active) return;
        setUser(currentUser);
        if (currentUser.role !== 'ADMIN') {
          const salaryData = await getSalaryHistory();
          if (active) setSalary(salaryData);
        }
      })
      .catch((err) => {
        if (active) {
          if (err.status === 401) window.location.assign('/');
          else setError(err.message);
        }
      })
      .finally(() => { if (active) setLoading(false); });
    return () => { active = false; };
  }, []);

  const total = useMemo(() => salary?.history?.reduce((sum, item) => sum + Number(item.amount), 0) || 0, [salary]);

  async function handleDownload(id) {
    setDownloading(id); setError('');
    try { await downloadSalarySlip(id); }
    catch (err) { setError(err.message); }
    finally { setDownloading(null); }
  }

  async function handleLogout() {
    try { await logout(); window.location.assign('/'); }
    catch (err) { setError(err.message); }
  }

  if (loading) return <Loading />;
  if (user?.role === 'ADMIN') return <AdminPage />;
  if (!user || !salary) return <main className="page-shell"><div className="alert">{error || 'Unable to load your employee profile.'}</div><a className="text-link" href="/">Return to sign in</a></main>;

  const employee = salary.employee;
  const initials = `${employee.firstName?.[0] || ''}${employee.lastName?.[0] || ''}`.toUpperCase();

  return (
    <div className="app-shell">
      <aside className="sidebar">
        <div className="brand"><span className="brand-mark"><Wallet size={20} /></span><span>Academic<span>ERP</span></span></div>
        <div className="side-label">WORKSPACE</div>
        <div className="nav-item active"><FileText size={18} /> Salary history</div>
        <div className="sidebar-bottom"><div className="secure-pill"><ShieldCheck size={16} /><span>Secure employee portal</span></div><div className="side-user"><div className="avatar">{initials}</div><div className="user-meta"><strong>{employee.firstName} {employee.lastName}</strong><span>{user.email}</span></div></div></div>
      </aside>

      <main className="main-content">
        <header className="topbar"><div><span className="breadcrumb">Employee portal</span><span className="breadcrumb-sep">/</span><strong>Salary history</strong></div><button className="logout-button" onClick={handleLogout}><LogOut size={16} /> Sign out</button></header>
        <div className="content-wrap">
          <div className="page-heading"><div><span className="eyebrow">EMPLOYEE SELF-SERVICE</span><h1>Salary overview</h1><p>Welcome back, {employee.firstName}. Here is your salary information.</p></div><div className="profile-chip"><div className="avatar">{initials}</div><div><strong>{employee.firstName} {employee.lastName}</strong><span>{employee.title || 'Employee'}</span></div></div></div>
          {error && <div className="alert">{error}</div>}
          <section className="stat-grid">
            <article className="stat-card"><div className="stat-top"><span>Latest payment</span><span className="stat-icon purple"><Wallet size={19} /></span></div><strong className="stat-value">{salary.latest ? money.format(Number(salary.latest.amount)) : '—'}</strong><span className="stat-foot">{salary.latest ? `Paid ${dateFormat.format(new Date(`${salary.latest.paymentDate}T00:00:00`))}` : 'No payment records yet'}</span></article>
            <article className="stat-card"><div className="stat-top"><span>Payment records</span><span className="stat-icon blue"><CalendarDays size={19} /></span></div><strong className="stat-value">{salary.history.length}</strong><span className="stat-foot">Available salary entries</span></article>
            <article className="stat-card"><div className="stat-top"><span>Total recorded</span><span className="stat-icon green"><BadgeIndianRupee size={19} /></span></div><strong className="stat-value">{money.format(total)}</strong><span className="stat-foot">Across available records</span></article>
          </section>

          <section className="employee-card"><div className="section-title"><div><span className="eyebrow">PROFILE</span><h2>Employee information</h2></div><span className="status-tag"><span /> Verified account</span></div><div className="employee-details"><Detail label="Employee name" value={`${employee.firstName} ${employee.lastName}`} /><Detail label="Employee ID" value={employee.employeeId} /><Detail label="Email address" value={employee.email} /><Detail label="Designation" value={employee.title || '—'} /></div></section>

          <section className="history-card"><div className="section-title"><div><span className="eyebrow">PAYMENT RECORDS</span><h2>Salary history</h2><p>Review your previous salary payments and download individual salary slips.</p></div><span className="record-count">{salary.history.length} records</span></div>
            {salary.history.length === 0 ? <div className="empty-state"><FileText size={28} /><strong>No salary records found</strong><span>Your salary history will appear here when records are available.</span></div> : <div className="table-wrap"><table><thead><tr><th>PAYMENT DATE</th><th>DESCRIPTION</th><th>AMOUNT</th><th className="action-heading">DOCUMENT</th></tr></thead><tbody>{salary.history.map((item) => <tr key={item.id}><td><strong>{dateFormat.format(new Date(`${item.paymentDate}T00:00:00`))}</strong></td><td>{item.description || 'Monthly salary'}</td><td className="amount-cell">{money.format(Number(item.amount))}</td><td className="action-cell"><button className="download-button" onClick={() => handleDownload(item.id)} disabled={downloading === item.id}><Download size={15} />{downloading === item.id ? 'Preparing…' : 'Download slip'}</button></td></tr>)}</tbody></table></div>}
          </section>
          <footer className="page-footer">Academic ERP · Employee Salary Portal <span>Protected by secure institutional authentication</span></footer>
        </div>
      </main>
    </div>
  );
}

function Detail({ label, value }) { return <div className="detail-item"><span>{label}</span><strong>{value}</strong></div>; }
