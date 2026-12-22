import { useEffect, useState } from 'react';
import { api } from './api.js';
import About from './components/About.jsx';
import History from './components/History.jsx';
import Products from './components/Products.jsx';
import Facilities from './components/Facilities.jsx';
import Quality from './components/Quality.jsx';
import Contact from './components/Contact.jsx';
import Lightbox from './components/Lightbox.jsx';

export default function App() {
  const [data, setData] = useState(null);
  const [error, setError] = useState(null);
  const [lightbox, setLightbox] = useState(null); // { images, index }

  useEffect(() => {
    Promise.all([api.company(), api.products(), api.facilities(), api.certifications(), api.history()])
      .then(([company, products, facilities, certifications, history]) =>
        setData({ company, products, facilities, certifications, history }),
      )
      .catch(() => setError('내용을 불러오지 못했어요. 잠시 후 새로고침해 주세요.'));
  }, []);

  // 섹션이 다 그려지면 common.js 가 메뉴 강조를 시작할 수 있도록 알려요.
  useEffect(() => {
    if (data) document.dispatchEvent(new Event('jusin:rendered'));
  }, [data]);

  if (error) return <p className="container load-state">{error}</p>;
  if (!data) return <p className="container load-state">불러오는 중…</p>;

  const open = (images, index = 0) => setLightbox({ images, index });

  return (
    <>
      <About company={data.company} onOpen={open} />
      <History items={data.history} onOpen={open} />
      <Products items={data.products} onOpen={open} />
      <Facilities items={data.facilities} onOpen={open} />
      <Quality items={data.certifications} onOpen={open} />
      <Contact company={data.company} />
      {lightbox && <Lightbox {...lightbox} onClose={() => setLightbox(null)} />}
    </>
  );
}
