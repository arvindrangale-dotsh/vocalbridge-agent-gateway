import { apiFetch } from "../api";
import { useState } from "react";

export default function AgentWorkspace({
  apiKey,
  activeAgent,
  reply,
  setReply,
  onUsageUpdate
}) {
  const [message, setMessage] = useState("");

  const send = async () => {
    const session = await apiFetch(
      `/api/conversations/start?agentId=${activeAgent.id}&customerId=console`,
      "POST",
      null,
      apiKey
    );

    const res = await fetch(
      `http://localhost:8080/api/conversations/${session.id}/message`,
      {
        method: "POST",
        headers: {
          "X-API-Key": apiKey,
          "Content-Type": "text/plain"
        },
        body: message
      }
    ).then(r => r.json());

    setReply(res);
    setMessage("");
    onUsageUpdate();
  };

  return (
    <main className="workspace">
      <h3>Agent Workspace</h3>

      {!activeAgent && <p className="hint">Select an agent to begin.</p>}

      {activeAgent && (
        <>
          <div className="context">
            Active Agent: <strong>{activeAgent.name}</strong>
          </div>

          {reply && (
            <div className="response">
              <pre>{reply.reply}</pre>
              <small>
                Cost ${reply.cost} · {reply.latencyMs}ms
              </small>
            </div>
          )}

          <textarea
            value={message}
            onChange={e => setMessage(e.target.value)}
            placeholder="Enter customer message"
          />

          <button className="primary" onClick={send}>
            Send Message
          </button>
        </>
      )}
    </main>
  );
}
