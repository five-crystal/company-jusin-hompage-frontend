import { useState } from 'react';
import SectionHead from './SectionHead.jsx';
import { api } from '../api.js';

const EMPTY = { name: '', company: '', email: '', phone: '', message: '' };

export default function Contact({ company }) {
  const [form, setForm] = useState(EMPTY);
  const [errors, setErrors] = useState({});
  const [status, setStatus] = useState({ state: 'idle', message: '' });

  const update = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const submit = async (e) => {
    e.preventDefault();
    setStatus({ state: 'sending', message: '' });
    setErrors({});
    try {
      const res = await api.sendInquiry(form);
      setStatus({ state: 'done', message: res.message });
      setForm(EMPTY);
    } catch (err) {
      setErrors(err.errors || {});
      setStatus({ state: 'error', message: err.message });
    }
  };

  const field = (name, label, props = {}) => (
    <label className={`field ${errors[name] ? 'has-error' : ''}`}>
      <span>{label}</span>
      {props.textarea ? (
        <textarea name={name} value={form[name]} onChange={update} rows={5} required={props.required} />
      ) : (
        <input name={name} value={form[name]} onChange={update} type={props.type || 'text'} required={props.required} />
      )}
      {errors[name] && <em>{errors[name]}</em>}
    </label>
  );

  return (
    <section id="contact" className="section section-dark">
      <div className="container contact-grid">
        <div>
          <SectionHead eyebrow="CONTACT" title="견적·제품 문의">
            필요한 노브의 형태, 수량, 일정 등을 남겨 주시면 확인 후 연락드립니다.
          </SectionHead>
          <ul className="contact-info">
            <li><span>전화</span>{company.phone}</li>
            <li><span>팩스</span>{company.fax}</li>
            <li><span>이메일</span>{company.email}</li>
            <li><span>주소</span>{company.address}</li>
          </ul>
        </div>
        <form className="contact-form" onSubmit={submit} noValidate>
          <div className="form-row">
            {field('name', '이름 *', { required: true })}
            {field('company', '회사명')}
          </div>
          <div className="form-row">
            {field('email', '이메일 *', { type: 'email', required: true })}
            {field('phone', '연락처', { type: 'tel' })}
          </div>
          {field('message', '문의 내용 *', { textarea: true, required: true })}
          <button className="btn btn-primary" type="submit" disabled={status.state === 'sending'}>
            {status.state === 'sending' ? '보내는 중…' : '문의 보내기'}
          </button>
          {status.message && (
            <p className={`form-status ${status.state === 'done' ? 'is-ok' : 'is-error'}`} role="status">
              {status.message}
            </p>
          )}
        </form>
      </div>
    </section>
  );
}
