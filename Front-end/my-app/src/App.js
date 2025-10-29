import React from "react";
import { Routes, Route, Link } from "react-router-dom";
import FullTripForm from "./Components/FullTripForm";
import "./App.css";

function App() {
  return (
    <div>
      <nav className="navbar">
        <Link to="/">Home</Link>
        <Link to="/create">Create Trip</Link>
      </nav>

      <Routes>
        <Route path="/create" element={<FullTripForm />} />
        <Route path="/" element={<h2 style={{textAlign:"center", marginTop:"50px"}}>Welcome to Trip Planner</h2>} />
      </Routes>
    </div>
  );
}

export default App;
