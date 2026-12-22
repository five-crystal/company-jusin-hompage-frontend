import SectionHead from './SectionHead.jsx';

export default function History({ items, onOpen }) {
  const wall = '/images/history-knob-wall.jpg';
  return (
    <section id="history" className="section section-dark">
      <div className="container">
        <SectionHead eyebrow="HISTORY" title="시대와 함께 바뀌어 온 노브">
          연대별로 생산해 온 노브를 사무실 한쪽 벽에 모아 두었습니다.
        </SectionHead>
        <button className="photo-btn history-wall" onClick={() => onOpen([wall])}>
          <img src={wall} alt="1970년대부터 2010년대까지 생산한 노브 견본 전시판" loading="lazy" />
        </button>
        <ol className="timeline">
          {items.map((h) => (
            <li key={h.period}>
              <span className="timeline-period">{h.period}</span>
              <h3>{h.title}</h3>
              <p>{h.description}</p>
            </li>
          ))}
        </ol>
      </div>
    </section>
  );
}
