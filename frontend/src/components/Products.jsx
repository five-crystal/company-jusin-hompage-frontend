import SectionHead from './SectionHead.jsx';

export default function Products({ items, onOpen }) {
  return (
    <section id="products" className="section">
      <div className="container">
        <SectionHead eyebrow="PRODUCTS" title="주요 제품">
          주방 가전 디자인에 맞춰 형태·색상·마감을 다양하게 만듭니다. 사진을 누르면 크게 볼 수 있어요.
        </SectionHead>
        <div className="product-grid">
          {items.map((p) => (
            <article key={p.id} className="product-card">
              <button className="photo-btn product-photo" onClick={() => onOpen(p.images)}>
                <img src={p.images[0]} alt={p.name} loading="lazy" />
                {p.images.length > 1 && <span className="photo-count">+{p.images.length - 1}</span>}
              </button>
              <div className="product-body">
                <p className="product-cat">{p.category}</p>
                <h3>{p.name}</h3>
                <p>{p.description}</p>
                <ul className="tags">
                  {p.features.map((f) => (
                    <li key={f}>{f}</li>
                  ))}
                </ul>
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
