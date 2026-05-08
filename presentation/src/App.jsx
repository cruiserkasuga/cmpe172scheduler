import { useState } from 'react'
import { Navigate, Route, BrowserRouter as Router, Routes } from 'react-router-dom';
import Login from './components/Login';
import Register from './components/Register';
import Dashboard from './components/Dashboard';
import ProviderDashboard from './components/ProviderDashboard';
import ConcurrencySimulator from './components/ConcurrencySimulator';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/provider-dashboard" element={<ProviderDashboard />} />
        <Route path="*" element={<Navigate to="/login" replace />} />
        <Route path="/simulate-concurrency" element={<ConcurrencySimulator />} />
      </Routes>
    </Router>
  );
}

export default App;
