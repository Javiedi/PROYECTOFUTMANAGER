import React from 'react';

export default function TestWidget({ onRun, loading, result, error }) {
  const isPassed = result?.status === 'PASSED';
  return (
    <div className="test-widget">
      <div className="tw-label">
        <span className="tw-icon">🧪</span>
        <span>QA Command Center</span>
      </div>

      <button
        className={`btn-run-tests${loading ? ' btn--loading' : ''}`}
        onClick={onRun}
        disabled={loading}
        id="btn-launch-tests"
        aria-label="Launch JUnit test suite"
      >
        {loading ? (
          <span className="btn-spinner-group">
            <span className="pulse-ring" />
            <span>EJECUTANDO SUITE…</span>
          </span>
        ) : (
          <span>🚀 LANZAR TESTS UNITARIOS</span>
        )}
      </button>

      {loading && (
        <div className="tw-progress-bar">
          <div className="tw-progress-fill" />
        </div>
      )}

      {result && (
        <div className={`tw-result ${isPassed ? 'tw-result--pass' : 'tw-result--fail'}`}>
          <div className="tw-result-status">
            <span className="tw-result-icon">{isPassed ? '✅' : '❌'}</span>
            <span className="tw-result-label">{result.status}</span>
          </div>
          <div className="tw-result-stats">
            <span className="tw-stat tw-stat--ok">✔ {result.succeeded} OK</span>
            <span className="tw-stat tw-stat--err">✖ {result.failed} ERR</span>
          </div>
        </div>
      )}

      {error && !loading && (
        <div className="tw-result tw-result--fail">
          <span className="tw-result-icon">⚠️</span>
          <span className="tw-result-label">{error}</span>
        </div>
      )}
    </div>
  );
}
