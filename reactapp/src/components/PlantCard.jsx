import React from "react";

function PlantCard({ plant, onEdit, onDelete }) {
 const plantName = plant.name || plant.plantName;
 const wateringFrequency = plant.wateringFrequency;
 const lastWatered = plant.lastWateredDate || plant.lastWatered;

 return (
 <div className="plant-card">
 <p className="plant-line">
 <strong>{plantName}</strong>
 </p>
 <p className="plant-line">Water every: {wateringFrequency}</p>
 <p className="plant-line">Last watered: {lastWatered || ""}</p>
 <div className="card-actions">
 <button className="btn btn-edit" onClick={() => onEdit(plant)}>
 Edit
 </button>
 <button className="btn btn-delete" onClick={() => onDelete(plant.id)}>
 Delete
 </button>
 </div>
 </div>
 );
}

export default PlantCard;

