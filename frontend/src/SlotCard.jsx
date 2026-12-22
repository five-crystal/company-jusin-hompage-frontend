/**
 * SlotCard.jsx — 사진 자리 하나를 보여 주고 바꾸는 카드
 *
 *  props (부모 App 이 내려 주는 값)
 *   slot     : 사진 자리 정보 { slotKey, label, description, recommendedSize, url, customized, altText … }
 *   onChange : 서버에서 바뀐 슬롯을 받으면 부모에게 알려 주는 함수
 *   notify   : 알림 띄우는 함수
 *   onError  : 오류 처리 함수
 *
 *  상태(state)
 *   file / preview : 고른 파일과 미리보기 주소 (아직 서버에 안 보냄)
 *   busy           : 서버에 보내는 중이면 버튼을 막아요
 */
import { useEffect, useRef, useState } from 'react';
import { ctx, uploadImage, resetImage, updateAltText } from './api.js';

const MAX_SIZE = 10 * 1024 * 1024;                       // 10MB (서버 설정과 같게)
const ALLOWED = ['image/jpeg', 'image/png', 'image/webp'];

export default function SlotCard({ slot, onChange, notify, onError }) {
  const [file, setFile] = useState(null);
  const [preview, setPreview] = useState('');
  const [dragging, setDragging] = useState(false);
  const [busy, setBusy] = useState(false);
  const [alt, setAlt] = useState(slot.altText ?? '');
  const inputRef = useRef(null);

  // 서버 값이 바뀌면(저장 후) 입력칸도 맞춰요
  useEffect(() => { setAlt(slot.altText ?? ''); }, [slot.altText]);

  // 미리보기용 주소(blob:)는 다 쓰면 해제해야 메모리가 새지 않아요
  useEffect(() => () => { if (preview) URL.revokeObjectURL(preview); }, [preview]);

  /** 파일 고르기 (input 또는 끌어다 놓기 공통) — 브라우저에서 먼저 간단히 검사해요 */
  function pick(selected) {
    if (!selected) return;
    if (!ALLOWED.includes(selected.type)) {
      notify('JPG, PNG, WEBP 사진만 올릴 수 있어요.', 'error');
      return;
    }
    if (selected.size > MAX_SIZE) {
      notify('사진은 10MB 이하만 올릴 수 있어요.', 'error');
      return;
    }
    setFile(selected);
    setPreview(URL.createObjectURL(selected));
  }

  function cancel() {
    setFile(null);
    setPreview('');
    if (inputRef.current) inputRef.current.value = '';
  }

  /** 서버 작업 공통 처리: busy 켜기 → 실행 → 부모에 반영 → 알림 */
  async function run(action, successMessage) {
    setBusy(true);
    try {
      const updated = await action();
      onChange(updated);
      notify(successMessage);
      return true;
    } catch (e) {
      onError(e);
      return false;
    } finally {
      setBusy(false);
    }
  }

  async function save() {
    if (await run(() => uploadImage(slot.slotKey, file), `'${slot.label}' 사진을 바꿨어요.`)) cancel();
  }

  function reset() {
    if (!window.confirm(`'${slot.label}'을(를) 기본 사진으로 되돌릴까요?`)) return;
    run(() => resetImage(slot.slotKey), '기본 사진으로 되돌렸어요.');
  }

  function saveAlt(e) {
    e.preventDefault();
    if (!alt.trim()) { notify('사진 설명을 입력해 주세요.', 'error'); return; }
    run(() => updateAltText(slot.slotKey, alt), '사진 설명을 저장했어요.');
  }

  // 끌어다 놓기(drag & drop) 이벤트
  const dropHandlers = {
    onDragOver: (e) => { e.preventDefault(); setDragging(true); },
    onDragLeave: () => setDragging(false),
    onDrop: (e) => { e.preventDefault(); setDragging(false); pick(e.dataTransfer.files[0]); },
  };

  return (
    <article className={`ai-card${dragging ? ' is-drag' : ''}${file ? ' is-pending' : ''}`} {...dropHandlers}>
      <div className="ai-thumb">
        <img src={preview || ctx + slot.url} alt={slot.altText ?? ''} />
        {file && <span className="ai-flag new">새 사진 미리보기</span>}
        {!file && slot.customized && <span className="ai-flag">바꾼 사진</span>}
        {!file && !slot.customized && <span className="ai-flag default">기본 사진</span>}
        <div className="ai-drop">여기에 놓으세요</div>
      </div>

      <div className="ai-body">
        <h3>{slot.label}</h3>
        <p className="ai-desc">{slot.description}</p>
        <p className="ai-size">권장 크기 {slot.recommendedSize}</p>

        <div className="ai-actions">
          <input
            ref={inputRef}
            id={`file-${slot.slotKey}`}
            type="file"
            accept="image/jpeg,image/png,image/webp"
            className="sr-only"
            onChange={(e) => pick(e.target.files[0])}
          />
          {file ? (
            <>
              <button type="button" className="btn btn-navy btn-sm" onClick={save} disabled={busy}>
                {busy ? '저장 중…' : '저장'}
              </button>
              <button type="button" className="btn btn-line btn-sm" onClick={cancel} disabled={busy}>취소</button>
            </>
          ) : (
            <>
              <label htmlFor={`file-${slot.slotKey}`} className="btn btn-line btn-sm">파일 선택</label>
              {slot.customized && (
                <button type="button" className="btn btn-danger btn-sm" onClick={reset} disabled={busy}>기본 사진으로</button>
              )}
            </>
          )}
        </div>

        <form className="ai-alt" onSubmit={saveAlt}>
          <label htmlFor={`alt-${slot.slotKey}`}>사진 설명 (alt · 화면을 못 보는 분과 검색엔진이 읽어요)</label>
          <div>
            <input id={`alt-${slot.slotKey}`} value={alt} maxLength={255} onChange={(e) => setAlt(e.target.value)} />
            <button type="submit" className="btn btn-line btn-sm" disabled={busy || alt === (slot.altText ?? '')}>저장</button>
          </div>
        </form>
      </div>
    </article>
  );
}
