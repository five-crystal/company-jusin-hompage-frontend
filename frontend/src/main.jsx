/**
 * main.jsx — React 앱 시작점.
 * admin/images.jsp 안의 <div id="admin-images-root"> 를 찾아 그 안에 <App/> 을 그려요.
 */
import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import App from './App.jsx';
import './admin-images.css';

const container = document.getElementById('admin-images-root');
if (container) {
  createRoot(container).render(
    <StrictMode>
      <App />
    </StrictMode>,
  );
}
