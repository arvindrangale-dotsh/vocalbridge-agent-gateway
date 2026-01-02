export default function TopBar({ tenantName, onHome }) {
  return (
    <header className="topbar">
      <div>
        <strong>VocalBridge</strong>
        <span className="subtitle">Tenant: {tenantName}</span>
      </div>
      <button className="secondary" onClick={onHome}>
        Home
      </button>
    </header>
  );
}
