import { useEffect, useState } from 'react';
import LoginPage from './pages/LoginPage';
import DashboardPage from './pages/DashboardPage';
import Loading from './components/Loading';
import { initialiseCsrf } from './services/api';

export default function App() {
  const [ready, setReady] = useState(false);
  const isDashboard = window.location.pathname.startsWith('/dashboard');

  useEffect(() => {
    initialiseCsrf().catch(() => { /* Login remains visible; API requests will show a useful error. */ })
      .finally(() => setReady(true));
  }, []);

  if (!ready) return <Loading label="Preparing secure connection…" />;
  return isDashboard ? <DashboardPage /> : <LoginPage />;
}
