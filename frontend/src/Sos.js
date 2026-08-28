import React, { useState } from 'react';

function Sos() {
  const [userId, setUserId] = useState('');
  const [latitude, setLatitude] = useState('');
  const [longitude, setLongitude] = useState('');
  const [description, setDescription] = useState('');

  const handleSOS = async (e) => {
    e.preventDefault();
    const params = new URLSearchParams({ userId, latitude, longitude, description });
    const response = await fetch('http://localhost:8080/api/incidents/sos?' + params.toString(), {
      method: 'POST'
    });
    if (response.ok) {
      const data = await response.json();
      alert('SOS created with ID: ' + data.id);
    } else {
      alert('Failed to create SOS');
    }
  };

  return (
    <div>
      <h2>SOS</h2>
      <form onSubmit={handleSOS}>
        <label>User ID:</label>
        <input type="text" value={userId} onChange={(e) => setUserId(e.target.value)} required />
        <br />
        <label>Latitude:</label>
        <input type="text" value={latitude} onChange={(e) => setLatitude(e.target.value)} required />
        <br />
        <label>Longitude:</label>
        <input type="text" value={longitude} onChange={(e) => setLongitude(e.target.value)} required />
        <br />
        <label>Description:</label>
        <input type="text" value={description} onChange={(e) => setDescription(e.target.value)} />
        <br />
        <button type="submit">Send SOS</button>
      </form>
    </div>
  );
}

export default Sos;
