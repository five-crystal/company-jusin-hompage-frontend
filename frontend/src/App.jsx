/**
 * App.jsx — 사진 관리 화면 전체 (상태를 가진 "부모" 컴포넌트)
 *
 *  상태(state)
 *   slots   : 서버에서 받은 사진 자리 목록
 *   filter  : 지금 보고 있는 탭 (ALL / MAIN / BANNER …)
 *   toast   : 화면 아래에 잠깐 뜨는 알림
 *
 *  흐름
 *   1) 처음 그려질 때(useEffect) fetchSlots() 로 목록을 받아 와요.
 *   2) 카드(SlotCard)에서 사진을 바꾸면, 서버가 돌려준 "바뀐 슬롯 하나"로 목록을 갱신해요.
 *      → 화면 전체를 다시 불러오지 않아도 돼요.
 */
import { useCallback, useEffect, useMemo, useState } from 'react';
import { fetchSlots, ctx, UnauthorizedError } from './api.js';
import SlotCard from './SlotCard.jsx';
import Toast from './Toast.jsx';

/** 탭 이름 (DB 의 page_code → 화면에 보일 이름) */
const PAGES = [
  { code: 'ALL', name: '전체' },
  { code: 'MAIN', name: '메인' },
  { code: 'BANNER', name: '페이지 배너' },
  { code: 'COMPANY', name: '회사소개' },
  { code: 'PRODUCT', name: '제품' },
  { code: 'FACILITY', name: '설비·품질' },
];

export default function App() {
  const [slots, setSlots] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [filter, setFilter] = useState('ALL');
  const [toast, setToast] = useState(null);

  /** 알림 띄우기 (type: success | error) */
  const notify = useCallback((message, type = 'success') => {
    setToast({ message, type, id: Date.now() });
  }, []);

  /** 로그인이 풀렸으면 로그인 화면으로, 아니면 오류 알림 */
  const handleError = useCallback((e) => {
    if (e instanceof UnauthorizedError) {
      window.location.href = `${ctx}/admin/login`;
      return;
    }
    notify(e.message, 'error');
  }, [notify]);

  useEffect(() => {
    fetchSlots()
      .then(setSlots)
      .catch((e) => {
        if (e instanceof UnauthorizedError) handleError(e);
        else setError(e.message);
      })
      .finally(() => setLoading(false));
  }, [handleError]);

  /** 카드 하나가 바뀌면 목록에서 그 슬롯만 바꿔 끼워요 (불변성: 새 배열을 만들어요) */
  const replaceSlot = useCallback((updated) => {
    setSlots((prev) => prev.map((s) => (s.slotKey === updated.slotKey ? updated : s)));
  }, []);

  /** 탭별 개수 — slots 가 바뀔 때만 다시 계산 (useMemo) */
  const counts = useMemo(() => {
    const result = { ALL: slots.length };
    slots.forEach((s) => { result[s.pageCode] = (result[s.pageCode] ?? 0) + 1; });
    return result;
  }, [slots]);

  const visible = filter === 'ALL' ? slots : slots.filter((s) => s.pageCode === filter);
  const customized = slots.filter((s) => s.customized).length;

  if (loading) return <p className="ai-empty">사진 목록을 불러오는 중이에요…</p>;
  if (error) return <p className="ai-empty ai-error">{error}</p>;

  return (
    <div className="ai">
      <div className="ai-intro">
        <p>
          홈페이지에 쓰인 사진 <b>{slots.length}</b>곳 중 <b>{customized}</b>곳을 바꿨어요.
          새 사진을 카드 위에 끌어다 놓거나 <b>파일 선택</b>을 누른 뒤 <b>저장</b>하면 바로 반영돼요.
        </p>
        <p className="ai-hint">JPG · PNG · WEBP / 10MB 이하 · 카드에 적힌 권장 크기에 맞추면 가장 보기 좋아요.</p>
      </div>

      <div className="ai-tabs" role="tablist" aria-label="사진 위치">
        {PAGES.filter((p) => counts[p.code]).map((p) => (
          <button
            key={p.code}
            type="button"
            role="tab"
            aria-selected={filter === p.code}
            className={filter === p.code ? 'on' : ''}
            onClick={() => setFilter(p.code)}
          >
            {p.name} <span>{counts[p.code]}</span>
          </button>
        ))}
      </div>

      <ul className="ai-grid">
        {visible.map((slot) => (
          <li key={slot.slotKey}>
            <SlotCard slot={slot} onChange={replaceSlot} notify={notify} onError={handleError} />
          </li>
        ))}
      </ul>

      {toast && <Toast key={toast.id} {...toast} onClose={() => setToast(null)} />}
    </div>
  );
}
