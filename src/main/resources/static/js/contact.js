/* ==========================================================================
   contact.js — 고객문의 폼 (contact/form.jsp)
   - 글자 수 세기
   - 보내기 전에 브라우저에서 한 번 더 검사해서 빠르게 알려 줘요.
     ※ 진짜 검사는 서버(InquiryForm 의 @NotBlank, @Email …)가 해요.
       JavaScript 는 끄거나 고칠 수 있으니 편의 기능일 뿐이에요.
   ========================================================================== */
(function () {
  'use strict';

  var form = document.getElementById('contactForm');
  if (!form) return;

  var message = document.getElementById('message');
  var counter = document.getElementById('messageCount');

  function updateCount() { counter.textContent = message.value.length; }
  message.addEventListener('input', updateCount);
  updateCount();

  // 검사 규칙: [입력칸 id, 검사 함수, 오류 문구]
  var rules = [
    ['name',    function (v) { return v.trim().length > 0; },                        '이름을 입력해 주세요.'],
    ['email',   function (v) { return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v.trim()); },  '올바른 이메일 주소를 입력해 주세요.'],
    ['phone',   function (v) { return v === '' || /^[0-9\-+ ]{8,20}$/.test(v); },     '연락처는 숫자와 - 로 입력해 주세요.'],
    ['message', function (v) { return v.trim().length > 0; },                        '문의 내용을 입력해 주세요.']
  ];

  // 입력칸 아래에 오류 문구를 보여 주거나 지워요
  function showError(input, text) {
    var box = input.parentNode.querySelector('.field-error.js');
    if (!box) {
      box = document.createElement('p');
      box.className = 'field-error js';
      input.parentNode.appendChild(box);
    }
    box.textContent = text || '';
    box.hidden = !text;
    input.classList.toggle('is-error', !!text);
  }

  form.addEventListener('submit', function (e) {
    var firstInvalid = null;

    rules.forEach(function (rule) {
      var input = document.getElementById(rule[0]);
      var ok = rule[1](input.value);
      showError(input, ok ? '' : rule[2]);
      if (!ok && !firstInvalid) firstInvalid = input;
    });

    var agree = document.getElementById('agree');
    var agreeWrap = agree.closest('.privacy');
    var agreeMsg = agreeWrap.querySelector('.field-error.js');
    if (!agree.checked) {
      if (!agreeMsg) { agreeMsg = document.createElement('p'); agreeMsg.className = 'field-error js'; agreeWrap.appendChild(agreeMsg); }
      agreeMsg.textContent = '개인정보 수집·이용에 동의해 주세요.';
      agreeMsg.hidden = false;
      if (!firstInvalid) firstInvalid = agree;
    } else if (agreeMsg) {
      agreeMsg.hidden = true;
    }

    if (firstInvalid) {
      e.preventDefault();         // 서버로 보내지 않아요
      firstInvalid.focus();
    }
  });
})();
