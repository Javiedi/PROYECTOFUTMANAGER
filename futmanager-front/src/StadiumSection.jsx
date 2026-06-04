import React from 'react';
import FutCard from './FutCard';

export default function StadiumSection({ equipo, onDeleteJugador }) {
  return (
    <section className="stadium-card">
      <div className="stadium-header">
        <div className="stadium-title-group">
          <span className="stadium-crest">🏟️</span>
          <h3 className="stadium-name">{equipo.nombre}</h3>
        </div>
        <span className="badge-league">{equipo.liga}</span>
      </div>
      <div className="cards-wrapper">
        {equipo.jugadores && equipo.jugadores.length > 0 ? (
          equipo.jugadores.map((jugador) => (
            <FutCard key={jugador.id} jugador={jugador} onDelete={onDeleteJugador} />
          ))
        ) : (
          <p className="empty-squad">Sin jugadores registrados.</p>
        )}
      </div>
    </section>
  );
}