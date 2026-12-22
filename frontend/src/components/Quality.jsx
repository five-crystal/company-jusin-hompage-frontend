import SectionHead from './SectionHead.jsx';

export default function Quality({ items, onOpen }) {
  const certImg = '/images/certificates-wall.jpg';
  return (
    <section id="quality" className="section">
      <div className="container quality-grid">
        <button className="photo-btn quality-photo" onClick={() => onOpen([certImg])}>
          <img src={certImg} alt="회사 인증서와 등록증 액자" loading="lazy" />
        </button>
        <div>
          <SectionHead eyebrow="QUALITY" title="품질·인증">
            품질경영시스템과 기술 인증을 바탕으로 믿을 수 있는 부품을 공급합니다.
          </SectionHead>
          <ul className="cert-list">
            {items.map((c) => (
              <li key={c.name}>
                <span className="cert-check" aria-hidden="true">✓</span>
                <div>
                  <strong>{c.name}</strong>
                  {(c.issuer || c.year) && (
                    <span className="cert-meta">{[c.issuer, c.year].filter(Boolean).join(' · ')}</span>
                  )}
                </div>
              </li>
            ))}
          </ul>
        </div>
      </div>
    </section>
  );
}
