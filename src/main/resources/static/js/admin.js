/* ==========================================================================
   admin.js — 관리자 JSP 화면 공통
   - 모바일에서 왼쪽 메뉴 열고 닫기
   - data-confirm 속성이 있는 폼은 보내기 전에 확인 창 띄우기 (삭제 실수 방지)
   ========================================================================== */
(function () {
  'use strict';

  var side = document.getElementById('adminSide');
  var btn = document.getElementById('adminMenuBtn');
  if (side && btn) {
    btn.addEventListener('click', function () {
      var open = side.classList.toggle('is-open');
      btn.setAttribute('aria-expanded', String(open));
    });
    // 메뉴 바깥을 누르면 닫기
    document.addEventListener('click', function (e) {
      if (side.classList.contains('is-open') && !side.contains(e.target) && e.target !== btn) {
        side.classList.remove('is-open');
        btn.setAttribute('aria-expanded', 'false');
      }
    });
  }

  document.querySelectorAll('form[data-confirm]').forEach(function (form) {
    form.addEventListener('submit', function (e) {
      if (!window.confirm(form.getAttribute('data-confirm'))) e.preventDefault();
    });
  });
})();
