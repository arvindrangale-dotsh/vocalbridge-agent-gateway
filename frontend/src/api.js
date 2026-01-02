const BASE_URL = "http://localhost:8080";

export function apiFetch(path, method = "GET", body, apiKey) {
  const headers = {
    "X-API-Key": apiKey
  };

  if (body) {
    headers["Content-Type"] = "application/json";
  }

  return fetch(`${BASE_URL}${path}`, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined
  }).then(async res => {
    const text = await res.text();

    if (!res.ok) {
      throw new Error(text || `HTTP ${res.status}`);
    }

    return text ? JSON.parse(text) : null;
  });
}
