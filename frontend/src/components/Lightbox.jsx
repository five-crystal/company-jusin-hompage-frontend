import { useCallback, useEffect, useState } from 'react';

export default function Lightbox({ images, index: start = 0, onClose }) {
  const [index, setIndex] = useState(start);
  const many = images.length > 1;
  const move = useCallback(
    (d) => setIndex((i) => (i + d + images.length) % images.length),
    [images.length],
  );

  useEffect(() => {
    const onKey = (e) => {
      if (e.key === 'Escape') onClose();
      if (e.key === 'ArrowRight') move(1);
      if (e.key === 'ArrowLeft') move(-1);
    };
    document.addEventListener('keydown', onKey);
    document.body.style.overflow = 'hidden';
    return () => {
      document.removeEventListener('keydown', onKey);
      document.body.style.overflow = '';
    };
  }, [move, onClose]);

  return (
    <div className="lightbox" role="dialog" aria-modal="true" aria-label="사진 크게 보기" onClick={onClose}>
      <img src={images[index]} alt="" onClick={(e) => e.stopPropagation()} />
      <button className="lb-close" onClick={onClose} aria-label="닫기">×</button>
      {many && (
        <>
          <button className="lb-nav lb-prev" onClick={(e) => { e.stopPropagation(); move(-1); }} aria-label="이전 사진">‹</button>
          <button className="lb-nav lb-next" onClick={(e) => { e.stopPropagation(); move(1); }} aria-label="다음 사진">›</button>
          <p className="lb-count">{index + 1} / {images.length}</p>
        </>
      )}
    </div>
  );
}
