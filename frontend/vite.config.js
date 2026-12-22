import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import { fileURLToPath } from 'node:url';

// React 빌드 결과를 Spring Boot의 static/app 폴더로 보내요.
// JSP(index.jsp)가 /app/app.js, /app/app.css 를 불러옵니다.
export default defineConfig({
  plugins: [react()],
  build: {
    outDir: fileURLToPath(new URL('../src/main/resources/static/app', import.meta.url)),
    emptyOutDir: true,
    rollupOptions: {
      input: fileURLToPath(new URL('./src/main.jsx', import.meta.url)),
      output: {
        entryFileNames: 'app.js',
        chunkFileNames: 'chunks/[name]-[hash].js',
        assetFileNames: (info) =>
          info.names?.some((n) => n.endsWith('.css')) ? 'app.css' : 'assets/[name]-[hash][extname]',
      },
    },
  },
  // `npm run dev` 로 화면만 따로 띄울 때 API와 사진은 Spring Boot(8080)에서 가져와요.
  server: {
    port: 5173,
    proxy: {
      '/api': 'http://localhost:8080',
      '/images': 'http://localhost:8080',
      '/js': 'http://localhost:8080',
    },
  },
});
