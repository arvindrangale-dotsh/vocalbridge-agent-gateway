import CreateAgentForm from "./CreateAgentForm";

export default function AgentSidebar({
  agents,
  activeAgent,
  setActiveAgent,
  apiKey,
  onAgentCreated
}) {
  return (
    <aside className="sidebar">
      {/* ---------- Agent List ---------- */}
      <h4>Agents</h4>

      {agents.length === 0 && (
        <div className="empty">No agents created yet</div>
      )}

      {agents.map((a) => (
        <div
          key={a.id}
          className={`agent-item ${
            activeAgent?.id === a.id ? "selected" : ""
          }`}
          onClick={() => setActiveAgent(a)}
        >
          <strong>{a.name}</strong>
          <div className="meta">
            {a.primaryProvider}
            {a.fallbackProvider && ` → ${a.fallbackProvider}`}
          </div>
        </div>
      ))}

      <hr />

      {/* ---------- Create Agent ---------- */}
      <CreateAgentForm
        apiKey={apiKey}
        onCreated={(agent) => onAgentCreated(agent)}
      />
    </aside>
  );
}
