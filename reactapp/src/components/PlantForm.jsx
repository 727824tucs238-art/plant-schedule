import React, { useState, useEffect } from "react";

const emptyForm = { name: "", wateringFrequency: "", lastWateredDate: "" };

function PlantForm({ onSubmit, selectedPlant, onCancelEdit }) {
 const [form, setForm] = useState(emptyForm);
 const [error, setError] = useState("");

 useEffect(() => {
 if (selectedPlant) {
 setForm({
 name: selectedPlant.name || selectedPlant.plantName || "",
 wateringFrequency: selectedPlant.wateringFrequency || "",
 lastWateredDate: selectedPlant.lastWateredDate || selectedPlant.lastWatered || "",
 });
 } else {
 setForm(emptyForm);
 }
 }, [selectedPlant]);

 const handleChange = (e) => {
 setForm({ ...form, [e.target.name]: e.target.value });
 };

 const handleSubmit = (e) => {
 e.preventDefault();
 setError("");

 if (!form.name.trim() || !form.wateringFrequency) {
 setError("Plant name and watering frequency are required.");
 return;
 }

 onSubmit({
 name: form.name.trim(),
 wateringFrequency: form.wateringFrequency,
 lastWateredDate: form.lastWateredDate || null,
 });

 setForm(emptyForm);
 };

 return (
 <div className="form-card">
 <form className="plant-form" onSubmit={handleSubmit}>
 <input
 type="text"
 name="name"
 placeholder="Plant Name"
 value={form.name}
 onChange={handleChange}
 className="form-input"
 />
 <input
 type="text"
 name="wateringFrequency"
 placeholder="Watering Frequency"
 value={form.wateringFrequency}
 onChange={handleChange}
 className="form-input"
 />
 <input
 type="date"
 name="lastWateredDate"
 value={form.lastWateredDate}
 onChange={handleChange}
 className="form-input"
 />
 <button type="submit" className="btn btn-add">
 {selectedPlant ? "Update Plant" : "Add Plant"}
 </button>
 {selectedPlant && (
 <button type="button" className="btn btn-cancel" onClick={onCancelEdit}>
 Cancel
 </button>
 )}
 </form>
 {error && <p className="form-error">[Error - You need to specify the message]</p>}
 </div>
 );
}

export default PlantForm;

