import React from 'react';
import { BrowserRouter as Router, Route, Routes, Link } from 'react-router-dom';
import Home from './Home';
import Login from './Login';
import Register from './Register';
import Sos from './Sos';

function App() {
  return (
    <Router>
      <div>
        <nav style={{ padding: '10px', background: '#f0f0f0' }}>
          <Link to="/" style={{ margin: '10px' }}>Home</Link>
          <Link to="/login" style={{ margin: '10px' }}>Login</Link>
          <Link to="/register" style={{ margin: '10px' }}>Register</Link>
          <Link to="/sos" style={{ margin: '10px' }}>SOS</Link>
        </nav>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/sos" element={<Sos />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
