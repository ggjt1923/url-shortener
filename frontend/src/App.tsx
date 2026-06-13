import { useState } from "react";
import { createShortUrl } from "./api/urlApi";
import "./App.css";

function App() {
  const [url, setUrl] = useState("");
  const [result, setResult] = useState<any>(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async () => {
    if (!url) return;

    setLoading(true);
    try {
      const data = await createShortUrl(url);
      setResult(data);
    } catch (e) {
      alert("Failed to shorten URL");
    }
    setLoading(false);
  };

  return (
    <div className="container">
      <div className="card">
        <h1>URL Shortener</h1>

        <input
          value={url}
          onChange={(e) => setUrl(e.target.value)}
          placeholder="Paste your long URL..."
        />

        <button onClick={handleSubmit} disabled={loading}>
          {loading ? "Shortening..." : "Shorten"}
        </button>

        {result && (
          <div className="result">
            <p>Short URL:</p>
            <a href={result.shortUrl} target="_blank">
              {result.shortUrl}
            </a>
          </div>
        )}
      </div>
    </div>
  );
}

export default App;