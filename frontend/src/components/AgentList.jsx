<div className="agent-grid">
  {agents.map(a => (
    <AgentCard key={a.id} agent={a} />
  ))}
</div>
