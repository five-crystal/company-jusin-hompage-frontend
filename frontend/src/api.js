// Spring Boot REST API 호출 모음
async function request(path, options) {
  const res = await fetch(path, {
    headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
    ...options,
  });
  const body = await res.json().catch(() => ({}));
  if (!res.ok) {
    const error = new Error(body.message || '요청을 처리하지 못했어요.');
    error.errors = body.errors || {};
    throw error;
  }
  return body;
}

export const api = {
  company: () => request('/api/company'),
  products: () => request('/api/products'),
  facilities: () => request('/api/facilities'),
  certifications: () => request('/api/certifications'),
  history: () => request('/api/history'),
  sendInquiry: (data) => request('/api/inquiries', { method: 'POST', body: JSON.stringify(data) }),
};
