import React, { useRef } from 'react';

function StatRow({ val, label }) {
  return (
    <div className="stat-row">
      <span className="stat-val">{val}</span>
      <span className="stat-label">{label}</span>
    </div>
  );
}

export default function FutCard({ jugador, onDelete }) {
  const cardRef = useRef(null);

  const c = jugador.cartaFut || jugador.carta_fut || {};
  const ovr = c.mediaGlobal ?? c.media_global ?? 85;
  const pac = c.ritmo ?? 80;
  const sho = c.tiro ?? 80;
  const pas = c.pase ?? 80;
  const dri = c.regate ?? c.regat ?? 80;
  const def = c.defensa ?? 80;
  const phy = c.fisico ?? c.fis ?? 80;

  const rarity =
    ovr >= 90 ? 'card--icon' :
      ovr >= 87 ? 'card--toty' :
        ovr >= 84 ? 'card--inform' :
          ovr >= 80 ? 'card--gold' : 'card--silver';

  const handleMouseMove = (e) => {
    const card = cardRef.current;
    const rect = card.getBoundingClientRect();
    const dx = e.clientX - (rect.left + rect.width / 2);
    const dy = e.clientY - (rect.top + rect.height / 2);
    card.style.transform = `perspective(1000px) rotateX(${-dy / 10}deg) rotateY(${dx / 10}deg)`;
    const gloss = card.querySelector('.card-gloss');
    if (gloss) {
      const px = ((e.clientX - rect.left) / rect.width * 100).toFixed(1);
      const py = ((e.clientY - rect.top) / rect.height * 100).toFixed(1);
      gloss.style.background = `radial-gradient(circle at ${px}% ${py}%, rgba(255,255,255,0.40) 0%, rgba(255,255,255,0) 65%)`;
    }
  };

  const handleMouseLeave = () => {
    const card = cardRef.current;
    card.style.transform = '';
    const gloss = card.querySelector('.card-gloss');
    if (gloss) gloss.style.background = '';
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
      <div
        ref={cardRef}
        className={`fut-shield-card ${rarity}`}
        onMouseMove={handleMouseMove}
        onMouseLeave={handleMouseLeave}
      >
        <div className="card-gloss" />
        <div className="badge-meta">
          <div className="card-ovr">{ovr}</div>
          <div className="card-pos">{jugador.posicion}</div>
        </div>
        <div className="player-avatar-area">
          <div className="player-silhouette">👤</div>
        </div>
        <div className="card-player-name">{jugador.nombre}</div>
        <div className="card-divider" />
        <div className="card-grid-stats">
          <div className="card-grid-stats">
            <div className="stat-col">
              <StatRow val={pac} label="PAC" />
              <StatRow val={sho} label="SHO" />
              <StatRow val={pas} label="PAS" />
            </div>
            <div className="stat-divider" />
            <div className="stat-col">
              <StatRow val={dri} label="DRI" />
              <StatRow val={def} label="DEF" />
              <StatRow val={phy} label="PHY" />
            </div>
          </div>
        </div>
      </div>

      {/* BOTÓN DE BORRADO INTERACTIVO */}
      <button
        onClick={() => onDelete(jugador.id)}
        style={{ marginTop: '8px', background: 'rgba(255,60,94,0.15)', border: '1px solid var(--neon-red)', color: 'var(--neon-red)', padding: '4px 12px', borderRadius: '4px', cursor: 'pointer', fontFamily: 'var(--font-hud)', fontSize: '11px', letterSpacing: '1px' }}
      >
        ✕ DESCARTAR
      </button>
    </div>
  );
}