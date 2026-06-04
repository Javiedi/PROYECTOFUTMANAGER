import React from 'react';

export default function Header({ apiStatus }) {
  const badgeClass =
    apiStatus === 'connected' ? 'hdr-badge hdr-badge--connected' :
    apiStatus === 'error'     ? 'hdr-badge hdr-badge--error'     :
                                'hdr-badge hdr-badge--loading';

  const badgeLabel =
    apiStatus === 'connected' ? '⬤ LIVE — BACK CONNECTED' :
    apiStatus === 'error'     ? '⬤ BACKEND OFFLINE'        :
                                '⬤ CONNECTING…';

  return (
    <header className="main-header">
      <div className="logo-area">
        <span className={badgeClass}>{badgeLabel}</span>
        <h1 className="logo-title">FUT<span className="logo-accent">MANAGER</span></h1>
        <p className="logo-sub">Ultimate Club Dashboard · Season 2025</p>
      </div>
      <div className="header-deco">
        <div className="deco-hexagon">
          <div className="deco-hex-inner">
            <span className="deco-icon">⚽</span>
          </div>
        </div>
        <div className="header-stats">
          <div className="hstat">
            <span className="hstat-val">FUT</span>
            <span className="hstat-label">MODE</span>
          </div>
          <div className="hstat-divider" />
          <div className="hstat">
            <span className="hstat-val">25</span>
            <span className="hstat-label">SEASON</span>
          </div>
        </div>
      </div>
    </header>
  );
}
