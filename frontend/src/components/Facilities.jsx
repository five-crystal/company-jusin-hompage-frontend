import { useState } from 'react';
import SectionHead from './SectionHead.jsx';

const FILTERS = ['전체', '생산', '검사'];

export default function Facilities({ items, onOpen }) {
  const [filter, setFilter] = useState('전체');
  const shown = filter === '전체' ? items : items.filter((f) => f.type === filter);
  const images = shown.map((f) => f.image);

  return (
    <section id="facilities" className="section section-muted">
      <div className="container">
        <SectionHead eyebrow="FACILITIES" title="생산·검사 설비">
          생산부터 검사까지 한곳에서 처리해 납기와 품질을 함께 지킵니다.
        </SectionHead>
        <div className="filters" role="tablist" aria-label="설비 종류">
          {FILTERS.map((f) => (
            <button
              key={f}
              role="tab"
              aria-selected={filter === f}
              className={filter === f ? 'is-active' : ''}
              onClick={() => setFilter(f)}
            >
              {f}
            </button>
          ))}
        </div>
        <div className="facility-grid">
          {shown.map((f, i) => (
            <article key={f.id} className="facility-card">
              <button className="photo-btn" onClick={() => onOpen(images, i)}>
                <img src={f.image} alt={`${f.name} ${f.model}`} loading="lazy" />
              </button>
              <div className="facility-body">
                <span className={`badge badge-${f.type === '검사' ? 'inspect' : 'make'}`}>{f.type}</span>
                <h3>{f.name}</h3>
                <p className="facility-model">{f.model}</p>
                <p>{f.description}</p>
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
