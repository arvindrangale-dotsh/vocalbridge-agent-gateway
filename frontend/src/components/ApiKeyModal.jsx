export default function ApiKeyModal({ apiKey, onClose }) {
  if (!apiKey) return null;

  return (
    <div className="modal-backdrop">
      <div className="modal">
        <h2>API Key Created</h2>
        <p>Save this key now. You won’t see it again.</p>

        <div className="api-key-box">
          <code>{apiKey}</code>
          <button onClick={() => navigator.clipboard.writeText(apiKey)}>
            Copy
          </button>
        </div>

        <button className="close" onClick={onClose}>
          I’ve Saved It
        </button>
      </div>
    </div>
  );
}
