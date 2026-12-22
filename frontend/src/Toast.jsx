/**
 * Toast.jsx — 화면 아래에 3초 동안 떴다가 사라지는 알림
 * role="status" / "alert" : 스크린리더가 알림 내용을 읽어 줘요.
 */
import { useEffect } from 'react';

export default function Toast({ message, type, onClose }) {
  useEffect(() => {
    const timer = setTimeout(onClose, 3000);
    return () => clearTimeout(timer);       // 컴포넌트가 사라지면 타이머도 정리
  }, [onClose]);

  return (
    <div className={`ai-toast ${type}`} role={type === 'error' ? 'alert' : 'status'}>
      {message}
    </div>
  );
}
