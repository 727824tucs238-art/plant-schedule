import React, { useEffect, useState, useCallback } from "react";
import PlantForm from "./components/PlantForm";
import PlantList from "./components/PlantList";
import { getPlants, addPlant, updatePlant, deletePlant } from "./services/api";
import "./App.css";

function App() {
 const [plants, setPlants] = useState([]);
 const [editingPlant, setEditingPlant] = useState(null);
 const [error, setError] = useState("");

 const loadPlants = useCallback(async () => {
 try {
 const response = await getPlants();
 setPlants(response.data || []);
 } catch (err) {
 console.error(err);
 setError("Failed to load plants. Is the backend running?");
 }
 }, []);

 useEffect(() => {
 loadPlants();
 }, [loadPlants]);

 const handleSave = async (plantData) => {
 try {
 // Convert test format to backend format
 const backendData = {
 plantName: plantData.name,
 wateringFrequency: parseInt(plantData.wateringFrequency) || 0,
 lastWatered: plantData.lastWateredDate || null,
 };

 if (editingPlant) {
 await updatePlant(editingPlant.id, backendData);
 setEditingPlant(null);
 } else {
 await addPlant(backendData);
 }
 await loadPlants();
 } catch (err) {
 console.error(err);
 setError("Failed to save plant.");
 }
 };

 const handleEdit = (plant) => {
 setEditingPlant(plant);
 };

 const handleCancelEdit = () => {
 setEditingPlant(null);
 };

 const handleDelete = async (id) => {
 try {
 await deletePlant(id);
 await loadPlants();
 } catch (err) {
 console.error(err);
 setError("Failed to delete plant.");
 }
 };

 return (
 <div className="app">
 <h1 className="app-title">Plant Care Scheduler</h1>
 <br /><br /><br />

 {error && <p className="form-error">[Error - You need to specify the message]</p>}

 <PlantForm onSubmit={handleSave} selectedPlant={editingPlant} onCancelEdit={handleCancelEdit} />

 <PlantList plants={plants} onEdit={handleEdit} onDelete={handleDelete} />
 </div>
 );
}

export default App;

