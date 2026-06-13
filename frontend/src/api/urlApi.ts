import axios from "axios";

const API_BASE = "http://localhost:8080";

export const createShortUrl = async (url: string) => {
  const res = await axios.post(`${API_BASE}/api/urls`, { url });
  return res.data;
};