/**
 * api.js — 서버(AdminImageApiController)와 이야기하는 함수만 모아 둔 파일.
 * 화면 코드(컴포넌트)는 fetch 를 직접 쓰지 않고 이 함수들만 불러요. → 주소가 바뀌어도 여기만 고치면 돼요.
 *
 *  ※ CSRF 토큰
 *    스프링 시큐리티는 GET 이 아닌 요청(POST/PUT)에 CSRF 토큰이 없으면 403 으로 막아요.
 *    JSP 가 <meta name="_csrf"> 에 넣어 둔 토큰을 읽어서 요청 헤더에 실어 보내요.
 */

/** JSP 의 data-ctx (앱 경로) — 보통 빈 문자열 */
const root = document.getElementById('admin-images-root');
export const ctx = root?.dataset.ctx ?? '';

function csrfHeaders() {
  const token = document.querySelector('meta[name="_csrf"]')?.content;
  const header = document.querySelector('meta[name="_csrf_header"]')?.content;
  return token && header ? { [header]: token } : {};
}

/** 로그인이 풀렸을 때 던지는 오류 (화면에서 로그인 페이지로 보내요) */
export class UnauthorizedError extends Error {}

/** 공통 요청 함수: 실패하면 서버가 준 { message } 로 오류를 만들어요 */
async function request(path, options = {}) {
  const res = await fetch(ctx + path, {
    credentials: 'same-origin',               // 로그인 쿠키(세션)를 함께 보내요
    ...options,
    headers: { Accept: 'application/json', ...csrfHeaders(), ...options.headers },
  });
  if (res.status === 401) throw new UnauthorizedError('로그인이 필요해요.');
  if (!res.ok) {
    let message = `요청에 실패했어요. (${res.status})`;
    try { message = (await res.json()).message || message; } catch { /* JSON 이 아니면 기본 문구 */ }
    throw new Error(message);
  }
  return res.json();
}

/** 사진 자리 전체 목록 */
export const fetchSlots = () => request('/admin/api/images');

/** 사진 교체: FormData 로 보내면 브라우저가 multipart/form-data 형식을 알아서 만들어요 */
export function uploadImage(slotKey, file) {
  const body = new FormData();
  body.append('file', file);
  return request(`/admin/api/images/${encodeURIComponent(slotKey)}`, { method: 'POST', body });
}

/** 기본 사진으로 되돌리기 */
export const resetImage = (slotKey) =>
  request(`/admin/api/images/${encodeURIComponent(slotKey)}/reset`, { method: 'POST' });

/** 대체 텍스트(alt) 수정 */
export const updateAltText = (slotKey, altText) =>
  request(`/admin/api/images/${encodeURIComponent(slotKey)}/alt`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ altText }),
  });
