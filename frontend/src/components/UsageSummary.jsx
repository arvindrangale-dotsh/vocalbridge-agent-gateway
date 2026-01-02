export default function UsageSummary({ tenantName, usage }) {
  if (!usage) return null;

  return (
    <section className="usage">
      <h4>
        Tenant Usage & Cost Summary
        <span className="subtitle">({tenantName})</span>
      </h4>

      <div className="usage-grid">
        <div><strong>Requests</strong><span>{usage.events}</span></div>
        <div><strong>Tokens</strong><span>{usage.tokens}</span></div>
        <div><strong>Total Cost</strong><span>${usage.cost}</span></div>
      </div>
    </section>
  );
}
