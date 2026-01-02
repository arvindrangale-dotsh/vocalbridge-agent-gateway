import { useState } from "react";

export default function AuthScreen({ onCreateTenant, onAccess }) {
  const [tenantName, setTenantName] = useState("");
  const [apiKey, setApiKey] = useState("");

  const isCreateDisabled = tenantName.trim().length === 0;
  const isAccessDisabled = apiKey.trim().length === 0;

  return (
    <div className="auth">
      <h2>Create Tenant</h2>

      <input
        placeholder="Tenant name"
        value={tenantName}
        onChange={(e) => setTenantName(e.target.value)}
      />

      <button
        disabled={isCreateDisabled}
        onClick={() => onCreateTenant(tenantName)}
      >
        Create Tenant
      </button>

      <hr />

      <h3>Access Existing Tenant</h3>

      <input
        placeholder="API Key"
        value={apiKey}
        onChange={(e) => setApiKey(e.target.value)}
      />

      <button
        disabled={isAccessDisabled}
        onClick={() => onAccess(apiKey)}
      >
        Access Console
      </button>
    </div>
  );
}
