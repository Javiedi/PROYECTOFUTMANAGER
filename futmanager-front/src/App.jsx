import React, { useState, useEffect, useCallback } from 'react';
import './App.css';
import Header from './Header';
import TestWidget from './TestWidget';
import StadiumSection from './StadiumSection';

const API_BASE = 'http://localhost:8080';

function App() {
  const [equipos, setEquipos] = useState([]);
  const [apiStatus, setApiStatus] = useState('loading');
  const [testResult, setTestResult] = useState(null);
  const [testError, setTestError] = useState(null);
  const [loadingTests, setLoadingTests] = useState(false);
  const [toasts, setToasts] = useState([]);

  // Estados para formularios
  const [eqNombre, setEqNombre] = useState('');
  const [eqLiga, setEqLiga] = useState('');

  const [jugEquipoId, setJugEquipoId] = useState('');
  const [jugNombre, setJugNombre] = useState('');
  const [jugPosicion, setJugPosicion] = useState('DC');

  // Atributos base
  const [cRitmo, setCRitmo] = useState(80);
  const [cTiro, setCTiro] = useState(80);
  const [cPase, setCPase] = useState(80);
  const [cRegate, setCRegate] = useState(80);
  const [cDefensa, setCDefensa] = useState(80);
  const [cFisico, setCFisico] = useState(80);

  // Nuevo estado para la media calculada
  const [mediaCalculada, setMediaCalculada] = useState(80);

  // Efecto: Calcula la media automáticamente cuando cambian los atributos
  useEffect(() => {
    const suma = parseInt(cRitmo) + parseInt(cTiro) + parseInt(cPase) +
      parseInt(cRegate) + parseInt(cDefensa) + parseInt(cFisico);
    setMediaCalculada(Math.round(suma / 6));
  }, [cRitmo, cTiro, cPase, cRegate, cDefensa, cFisico]);

  const addToast = useCallback((msg, type = 'error') => {
    const id = Date.now();
    setToasts((prev) => [...prev, { id, msg, type }]);
    setTimeout(() => setToasts((prev) => prev.filter((t) => t.id !== id)), 4500);
  }, []);

  const cargarEquipos = useCallback(() => {
    fetch(`${API_BASE}/api/equipos`)
      .then((res) => res.json())
      .then((data) => { setEquipos(data); setApiStatus('connected'); })
      .catch((err) => { setApiStatus('error'); addToast(`Error: ${err.message}`); });
  }, [addToast]);

  useEffect(() => { cargarEquipos(); }, [cargarEquipos]);

  const handleCrearJugador = (e) => {
    e.preventDefault();
    if (!jugEquipoId || !jugNombre) return addToast("Completa los datos del jugador");

    fetch(`${API_BASE}/api/jugadores/equipo/${jugEquipoId}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ nombre: jugNombre, posicion: jugPosicion })
    })
      .then(res => res.json())
      .then(jugadorCreado => {
        return fetch(`${API_BASE}/api/cartas/jugador/${jugadorCreado.id}`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            ritmo: parseInt(cRitmo), tiro: parseInt(cTiro), pase: parseInt(cPase),
            regate: parseInt(cRegate), defensa: parseInt(cDefensa), fisico: parseInt(cFisico),
            mediaGlobal: mediaCalculada // Enviamos la media calculada al backend
          })
        });
      })
      .then(() => {
        setJugNombre('');
        cargarEquipos();
        addToast("¡Cromo FUT generado!", "success");
      })
      .catch(err => addToast(err.message));
  };

  const handleEliminarJugador = (id) => {
    fetch(`${API_BASE}/api/jugadores/${id}`, { method: 'DELETE' })
      .then(() => { cargarEquipos(); addToast("Carta descartada", "success"); })
      .catch(err => addToast(err.message));
  };

  return (
    <div className="app-viewport">
      <div className="container">
        <Header apiStatus={apiStatus} />

        {/* FORMULARIO MEJORADO CON MEDIA VISIBLE */}
        <div className="crud-panel" style={{ display: 'grid', gridTemplateColumns: '1fr 2fr', gap: '20px' }}>
          {/* ... (Formulario de Club igual) ... */}

          <form onSubmit={handleCrearJugador} className="stadium-card" style={{ padding: '20px' }}>
            <h4 style={{ color: 'var(--neon-green)' }}>👤 RECLUTAR (OVR: {mediaCalculada})</h4>
            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '10px' }}>
              {/* ... (Inputs de nombre y select de equipo) ... */}

              <div style={{ gridColumn: '1 / -1', display: 'flex', gap: '5px' }}>
                {['PAC', 'SHO', 'PAS', 'DRI', 'DEF', 'PHY'].map((stat, i) => (
                  <div key={stat}>
                    <label style={{ fontSize: '10px' }}>{stat}</label>
                    <input type="number"
                      value={[cRitmo, cTiro, cPase, cRegate, cDefensa, cFisico][i]}
                      onChange={e => [setCRitmo, setCTiro, setCPase, setCRegate, setCDefensa, setCFisico][i](e.target.value)}
                      className="stat-input" />
                  </div>
                ))}
              </div>
            </div>
            <button type="submit" className="btn-run-tests" style={{ width: '100%', marginTop: '10px' }}>GENERAR CROMO</button>
          </form>
        </div>

        <main className="dashboard-content">
          {equipos.map((equipo) => (
            <StadiumSection key={equipo.id} equipo={equipo} onDeleteJugador={handleEliminarJugador} />
          ))}
        </main>
      </div>
    </div>
  );
}

export default App;