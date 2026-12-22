/* ==========================================================================
   common.js — 모든 사용자 화면에서 쓰는 작은 기능들 (라이브러리 없이 순수 JavaScript)
   1. 스크롤하면 헤더 배경을 흰색으로
   2. 모바일 햄버거 메뉴 열기/닫기
   3. 화면에 들어온 섹션을 살짝 떠오르게 (.reveal)
   4. 푸터 연도 자동 표시
   ========================================================================== */
(function () {
  'use strict';

  var header = document.getElementById('header');
  var btnMenu = document.getElementById('btnMenu');

  /* 1. 헤더: 30px 이상 내려가면 .is-scrolled 를 붙여요 ---------------------- */
  function onScroll() {
    if (!header) return;
    header.classList.toggle('is-scrolled', window.scrollY > 30);
  }
  window.addEventListener('scroll', onScroll, { passive: true });
  onScroll();

  /* 2. 모바일 메뉴 ------------------------------------------------------------ */
  function setMenu(open) {
    header.classList.toggle('is-open', open);
    document.body.classList.toggle('menu-open', open);   // 메뉴가 열려 있을 때 뒤 화면 스크롤 막기
    btnMenu.setAttribute('aria-expanded', String(open));
    btnMenu.querySelector('.sr-only').textContent = open ? '메뉴 닫기' : '메뉴 열기';
  }
  if (btnMenu) {
    btnMenu.addEventListener('click', function () {
      setMenu(!header.classList.contains('is-open'));
    });
    // ESC 키로 닫기
    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape' && header.classList.contains('is-open')) setMenu(false);
    });
    // 화면이 넓어지면(PC 크기) 메뉴 상태 초기화
    window.matchMedia('(min-width: 769px)').addEventListener('change', function (e) {
      if (e.matches) setMenu(false);
    });
  }

  /* 3. 스크롤 등장 효과: IntersectionObserver 가 "화면에 보이기 시작함"을 알려 줘요 */
  var targets = document.querySelectorAll('.reveal');
  if ('IntersectionObserver' in window) {
    var io = new IntersectionObserver(function (entries) {
      entries.forEach(function (entry) {
        if (entry.isIntersecting) {
          entry.target.classList.add('is-visible');
          io.unobserve(entry.target);   // 한 번 보였으면 더 볼 필요 없어요
        }
      });
    }, { threshold: 0.12 });
    targets.forEach(function (el) { io.observe(el); });
  } else {
    targets.forEach(function (el) { el.classList.add('is-visible'); });
  }

  /* 4. 푸터 연도 ------------------------------------------------------------- */
  var year = document.getElementById('year');
  if (year) year.textContent = new Date().getFullYear();
})();
