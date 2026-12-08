export default function Loading({ label = 'Loading your workspace…' }) {
  return <div className="loading-screen"><div className="spinner" /><p>{label}</p></div>;
}
