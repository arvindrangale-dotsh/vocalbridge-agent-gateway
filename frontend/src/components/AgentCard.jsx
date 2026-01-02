function AgentCard({ agent }) {
  return (
    <div className="agent-card">
      <h3>{agent.name}</h3>

      <div className="agent-row">
        <span className="label">Primary</span>
        <span className="chip primary">{agent.primaryProvider}</span>
      </div>

      {agent.fallbackProvider && (
        <div className="agent-row">
          <span className="label">Fallback</span>
          <span className="chip fallback">{agent.fallbackProvider}</span>
        </div>
      )}

      <p className="prompt">
        <strong>System Prompt:</strong><br />
        {agent.systemPrompt}
      </p>
    </div>
  );
}
