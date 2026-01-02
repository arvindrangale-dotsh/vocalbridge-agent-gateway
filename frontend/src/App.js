import React, { useState } from "react";
import { apiFetch } from "./api";
import "./styles.css";

import AuthScreen from "./components/AuthScreen";
import ApiKeyModal from "./components/ApiKeyModal";
import TopBar from "./components/TopBar";
import AgentSidebar from "./components/AgentSidebar";
import AgentWorkspace from "./components/AgentWorkspace";
import UsageSummary from "./components/UsageSummary";

export default function App() {
  const [apiKey, setApiKey] = useState("");
  const [tenant, setTenant] = useState(null);

  const [agents, setAgents] = useState([]);
  const [activeAgent, setActiveAgent] = useState(null);

  const [reply, setReply] = useState(null);
  const [usage, setUsage] = useState(null);

  // ✅ API key popup state (global)
  const [generatedKey, setGeneratedKey] = useState(null);

  /* ---------- Core loaders ---------- */

  const loadAgents = async () => {
    const data = await apiFetch("/api/agents", "GET", null, apiKey);
    setAgents(data || []);
  };

  const loadUsage = async () => {
    const data = await apiFetch("/api/usage", "GET", null, apiKey);
    setUsage(data);
  };

  /* ---------- Tenant actions ---------- */

  const createTenant = async (tenantName) => {
    const t = await fetch(
      `http://localhost:8080/public/tenant?name=${tenantName}`,
      { method: "POST" }
    ).then((r) => r.json());

    // Tenant is now active
    setTenant(t);
    setApiKey(t.apiKey);

    // ✅ Show API key ONCE
    setGeneratedKey(t.apiKey);
  };

  const accessConsole = async (key) => {
    // 1️⃣ Validate API key
    await apiFetch("/api/agents", "GET", null, key);

    // 2️⃣ Set state
    setApiKey(key);
    setTenant({ name: "Active Tenant" });

    // 3️⃣ Load data using the SAME key (do not rely on state yet)
    const agentsData = await apiFetch("/api/agents", "GET", null, key);
    setAgents(agentsData || []);

    const usageData = await apiFetch("/api/usage", "GET", null, key);
    setUsage(usageData);
  };


  const resetHome = () => {
    setTenant(null);
    setApiKey("");
    setAgents([]);
    setActiveAgent(null);
    setUsage(null);
    setReply(null);

    // Ensure popup never reappears
    setGeneratedKey(null);
  };

  /* ---------- UI ---------- */

  return (
    <>
      {/* ✅ API key popup rendered globally */}
      {generatedKey && (
        <ApiKeyModal
          apiKey={generatedKey}
          onClose={() => setGeneratedKey(null)}
        />
      )}

      {/* ---------- Auth ---------- */}
      {!tenant && (
        <AuthScreen
          onCreateTenant={createTenant}
          onAccess={accessConsole}
        />
      )}

      {/* ---------- Dashboard ---------- */}
      {tenant && (
        <div className="dashboard">
          <TopBar tenantName={tenant.name} onHome={resetHome} />

          <div className="content">
            <AgentSidebar
              agents={agents}
              activeAgent={activeAgent}
              setActiveAgent={setActiveAgent}
              apiKey={apiKey}
              onAgentCreated={(a) => setAgents([...agents, a])}
            />

            <AgentWorkspace
              apiKey={apiKey}
              activeAgent={activeAgent}
              reply={reply}
              setReply={setReply}
              onUsageUpdate={loadUsage}
            />
          </div>

          <UsageSummary tenantName={tenant.name} usage={usage} />
        </div>
      )}
    </>
  );
}
