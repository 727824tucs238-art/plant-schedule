import axios from "axios";

const API_BASE_URL = process.env.REACT_APP_API_BASE_URL || "http://localhost:8080/api";

const apiClient = axios.create({
 baseURL: API_BASE_URL,
 headers: { "Content-Type": "application/json" },
});

export const getPlants = () => apiClient.get("/plants").then((res) => ({ data: res.data }));

export const addPlant = (plant) => apiClient.post("/plants", plant).then((res) => res.data);

export const updatePlant = (id, plant) =>
 apiClient.put(`/plants/${id}`, plant).then((res) => res.data);

export const deletePlant = (id) => apiClient.delete(`/plants/${id}`).then((res) => res.data);

