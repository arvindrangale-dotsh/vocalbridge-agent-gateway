import { useState } from "react";

export default function CreateAgentForm({ apiKey, onCreated }) {
  const [name, setName] = useState("");
  const [primary, setPrimary] = useState("vendorA");
  const [fallback, setFallback] = useState("");
  const [prompt, setPrompt] = useState("");

  const canCreate =
    name.trim() && primary && prompt.trim();

  const createAgent = async () => {
    const res = await fetch("/api/agents", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "X-API-Key": apiKey
      },
      body: JSON.stringify({
        name,
        primaryProvider: primary,
        fallbackProvider: fallback || null,
        systemPrompt: prompt
      })
    });

    const agent = await res.json();
    onCreated(agent);

    // reset
    setName("");
    setPrompt("");
    setFallback("");
  };

  return (
    <div className="create-agent">
      <h3>Create Agent</h3>

      {/* Agent name */}
      <label>Agent Name</label>
      <input
        placeholder="e.g. Billing Assistant"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      {/* Providers */}
      <div className="provider-row">
        <div>
          <label>Primary Provider</label>
          <select
            value={primary}
            onChange={(e) => setPrimary(e.target.value)}
          >
            <option value="vendorA">Vendor A</option>
            <option value="vendorB">Vendor B</option>
          </select>
        </div>

        <div>
          <label>Fallback Provider</label>
          <select
            value={fallback}
            onChange={(e) => setFallback(e.target.value)}
          >
            <option value="">None</option>
            <option value="vendorA">Vendor A</option>
            <option value="vendorB">Vendor B</option>
          </select>
        </div>
      </div>

      {/* Prompt */}
      <label>System Prompt</label>
      <textarea
        rows={4}
        placeholder="Describe how the agent should behave..."
        value={prompt}
        onChange={(e) => setPrompt(e.target.value)}
      />

      <button disabled={!canCreate} onClick={createAgent}>
        Create Agent
      </button>
    </div>
  );
}
