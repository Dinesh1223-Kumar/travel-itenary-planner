import React, { useState } from "react";
import axios from "axios";

export default function FullTripForm() {
  const [tripInfo, setTripInfo] = useState({
    title: "",
    user: "",
    contact: "",
    start: "",
    end: "",
    budgetCurrency: "",
  });

  const [days, setDays] = useState([]);
  const [submittedTrips, setSubmittedTrips] = useState([]); // store multiple trips

  // Handle trip info change
  const handleTripChange = (e) => {
    setTripInfo({ ...tripInfo, [e.target.name]: e.target.value });
  };

  // Add a day
  const addDay = () => {
    setDays([...days, { dayDate: "", activities: [] }]);
  };

  // Remove a day
  const removeDay = (index) => {
    const updated = [...days];
    updated.splice(index, 1);
    setDays(updated);
  };

  // Add activity to a day
  const addActivity = (dayIndex) => {
    const updated = [...days];
    updated[dayIndex].activities.push({
      timeSlot: "",
      place: "",
      cost: "",
      notes: "",
    });
    setDays(updated);
  };

  // Update activity
  const handleActivityChange = (dayIndex, actIndex, e) => {
    const updated = [...days];
    updated[dayIndex].activities[actIndex][e.target.name] = e.target.value;
    setDays(updated);
  };

  // Remove activity
  const removeActivity = (dayIndex, actIndex) => {
    const updated = [...days];
    updated[dayIndex].activities.splice(actIndex, 1);
    setDays(updated);
  };

  // Submit trip (send to backend)
  const handleSubmit = async (e) => {
    e.preventDefault();
    const tripData = {
      ...tripInfo,
      days: days.map(day => ({
        ...day,
        activities: day.activities
      }))
    };

    try {
      const res = await axios.post("http://localhost:8080/api/trips", tripData);
      alert("Trip saved successfully! ID: " + res.data.id);
      // Store locally as well
      setSubmittedTrips([...submittedTrips, tripData]);
      setTripInfo({ title: "", user: "", contact: "", start: "", end: "", budgetCurrency: "" });
      setDays([]);
    } catch (err) {
      console.error("Error saving trip:", err);
      alert("Error saving trip to backend!");
    }
  };

  // Cancel a trip locally
  const cancelTrip = (index) => {
    const updated = [...submittedTrips];
    updated.splice(index, 1);
    setSubmittedTrips(updated);
  };

  return (
    <div className="trip-form">
      <h2>Plan Your Trip</h2>
      <form onSubmit={handleSubmit}>
        <h3>Trip Info</h3>
        <input type="text" name="title" placeholder="Trip Title" value={tripInfo.title} onChange={handleTripChange} required />
        <input type="text" name="user" placeholder="User Name" value={tripInfo.user} onChange={handleTripChange} required />
        <input type="tel" name="contact" placeholder="Contact Number" value={tripInfo.contact} onChange={handleTripChange} required />
        <input type="date" name="start" value={tripInfo.start} onChange={handleTripChange} required />
        <input type="date" name="end" value={tripInfo.end} onChange={handleTripChange} required />
        <input type="text" name="budgetCurrency" placeholder="Budget Currency" value={tripInfo.budgetCurrency} onChange={handleTripChange} required />

        <h3>Days & Activities</h3>
        {days.map((day, dayIndex) => (
          <div key={dayIndex} className="day-block">
            <h4>
              Day {dayIndex + 1}
              <button type="button" onClick={() => removeDay(dayIndex)}>Remove Day</button>
            </h4>
            <input type="date" value={day.dayDate} onChange={(e) =>
              setDays(days.map((d, i) => i === dayIndex ? { ...d, dayDate: e.target.value } : d))
            } required />

            <h5>Activities</h5>
            {day.activities.map((act, actIndex) => (
              <div key={actIndex} className="activity-block">
                <input type="text" name="timeSlot" placeholder="Time Slot" value={act.timeSlot} onChange={(e) => handleActivityChange(dayIndex, actIndex, e)} required />
                <input type="text" name="place" placeholder="Place" value={act.place} onChange={(e) => handleActivityChange(dayIndex, actIndex, e)} required />
                <input type="number" name="cost" placeholder="Cost" value={act.cost} onChange={(e) => handleActivityChange(dayIndex, actIndex, e)} required />
                <input type="text" name="notes" placeholder="Notes" value={act.notes} onChange={(e) => handleActivityChange(dayIndex, actIndex, e)} />
                <button type="button" onClick={() => removeActivity(dayIndex, actIndex)}>Remove Activity</button>
              </div>
            ))}
            <button type="button" onClick={() => addActivity(dayIndex)}>Add Activity</button>
          </div>
        ))}

        <button type="button" onClick={addDay}>Add Day</button>
        <br />
        <button type="submit">Submit Trip</button>
      </form>

      <h3>Planned Trips</h3>
      {submittedTrips.length === 0 && <p>No trips planned yet.</p>}
      {submittedTrips.map((trip, index) => (
        <div key={index} className="submitted-data">
          <h4>{trip.title} - {trip.user}</h4>
          <p>Contact: {trip.contact}</p>
          <p>Start: {trip.start} | End: {trip.end}</p>
          <p>Budget: {trip.budgetCurrency}</p>
          <button type="button" onClick={() => cancelTrip(index)}>Cancel Trip</button>
          <pre>{JSON.stringify(trip.days, null, 2)}</pre>
        </div>
      ))}
    </div>
  );
}
