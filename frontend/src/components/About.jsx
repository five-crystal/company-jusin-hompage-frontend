import SectionHead from './SectionHead.jsx';

const strengths = [
  { title: '1970년대부터 이어온 전문성', text: '가스레인지 노브 한 분야에 오랫동안 집중해 왔습니다.' },
  { title: '직접 생산', text: '열융착·압입 프레스 등 자체 설비로 조립까지 책임집니다.' },
  { title: '꼼꼼한 품질 검사', text: '투영기·현미경·푸시풀 게이지로 치수와 외관, 체결력을 확인합니다.' },
];

export default function About({ company, onOpen }) {
  const images = ['/images/facility-heat-press-03.jpg', '/images/product-knob-tray.jpg'];
  return (
    <section id="about" className="section">
      <div className="container about-grid">
        <div>
          <SectionHead eyebrow="ABOUT US" title={`${company.nameKo}를 소개합니다`}>
            {company.description}
          </SectionHead>
          <ul className="strengths">
            {strengths.map((s, i) => (
              <li key={s.title}>
                <span className="strength-num">0{i + 1}</span>
                <div>
                  <h3>{s.title}</h3>
                  <p>{s.text}</p>
                </div>
              </li>
            ))}
          </ul>
        </div>
        <div className="about-photos">
          {images.map((src, i) => (
            <button key={src} className="photo-btn" onClick={() => onOpen(images, i)}>
              <img src={src} alt={i === 0 ? '열융착기 옆에 정렬된 실버 노브' : '트레이에 담긴 완성 노브'} loading="lazy" />
            </button>
          ))}
        </div>
      </div>
    </section>
  );
}
