import React from "react";
import PlantCard from "./PlantCard";

function PlantList({ plants, onEdit, onDelete }) {
 if (!plants || plants.length === 0) {
 return <p className="empty-text">No plants added yet.</p>;
 }

 return (
 <div className="plant-list">
 {plants.map((plant) => (
 <PlantCard key={plant.id} plant={plant} onEdit={onEdit} onDelete={onDelete} />
 ))}
 </div>
 );
}

export default PlantList;

