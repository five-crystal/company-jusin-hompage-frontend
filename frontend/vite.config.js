/**
 * Vite 설정 — 관리자 "사진 관리" React 앱만 빌드해요.
 *
 *  npm run build
 *    src/main.jsx 를 시작점으로 묶어서
 *    ../src/main/resources/static/admin-app/admin-images.js  (+ admin-images.css)
 *    로 내보내요. 이 파일을 admin/images.jsp 가 <script> 로 불러요.
 *
 *  파일 이름에 해시(abc123)를 붙이지 않는 이유:
 *    JSP 가 고정된 이름으로 불러야 해서예요. 대신 서버를 다시 배포하면 새 파일이 나가요.
 *
 *  npm run dev
 *    http://localhost:5173 에서 개발 서버가 뜨고, /admin 으로 시작하는 요청은
 *    스프링 서버(8080)로 넘겨줘요(proxy). 먼저 http://localhost:8080/admin/login 에서 로그인하세요.
 */
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import { fileURLToPath } from 'node:url';

export default defineConfig({
  plugins: [react()],
  base: './',
  build: {
    outDir: fileURLToPath(new URL('../src/main/resources/static/admin-app', import.meta.url)),
    emptyOutDir: true,
    rollupOptions: {
      input: fileURLToPath(new URL('./src/main.jsx', import.meta.url)),
      output: {
        entryFileNames: 'admin-images.js',
        chunkFileNames: 'chunks/[name].js',
        assetFileNames: (info) => (info.names?.[0] ?? info.name ?? '').endsWith('.css') ? 'admin-images.css' : 'assets/[name][extname]',
      },
    },
  },
  server: {
    proxy: {
      '/admin': 'http://localhost:8080',
      '/images': 'http://localhost:8080',
      '/uploads': 'http://localhost:8080',
      '/css': 'http://localhost:8080',
    },
  },
});
