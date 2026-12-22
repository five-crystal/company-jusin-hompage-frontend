<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 고객문의   ← ContactController.form() / submit()
  Model: inquiryForm (입력 폼 객체), successMessage (접수 성공 후 한 번만)

  <form:form modelAttribute="inquiryForm">
   - path="name" 은 inquiryForm.getName() 값으로 입력칸을 채우고, 보낼 때 name 으로 돌려보내요.
   - 검증에 실패해 다시 돌아오면 사용자가 쓴 값이 그대로 남아 있어요.
   - <form:errors path="name"/> 은 그 칸의 오류 메시지를 보여 줘요.
   - CSRF 토큰(hidden input)도 자동으로 넣어 줘요.
--%>
<c:set var="pageTitle" value="고객문의"/>
<c:set var="pageCss" value="sub"/>
<c:set var="subSlot" value="sub-contact"/>
<c:set var="subTitle" value="고객문의"/>
<c:set var="subEn" value="CONTACT"/>
<c:set var="subDesc" value="제품·견적 문의를 남겨 주시면 빠르게 답변드립니다."/>
<!DOCTYPE html>
<html lang="ko">
<head>
  <%@ include file="/WEB-INF/views/layout/head.jspf" %>
</head>
<body id="top">
<%@ include file="/WEB-INF/views/layout/header.jspf" %>

<main id="content">
  <%@ include file="/WEB-INF/views/layout/subVisual.jspf" %>

  <section class="section">
    <div class="inner contact-layout">
      <aside class="contact-aside">
        <div class="sec-head"><h2 class="sec-title">CONTACT</h2></div>
        <p class="lead">필요한 부품의 형태, 예상 수량,<br>일정을 알려 주세요.</p>
        <%-- 회사 방침: 금형비 때문에 소량 주문은 받지 않아요 → 문의 전에 미리 알려 드려요 --%>
        <p class="contact-note"><strong>양산 주문 위주로 상담드려요.</strong>
          신규 금형 제작이 필요한 품목은 금형 비용을 고려해 양산 물량을 기준으로 상담하며,
          소량 주문은 진행이 어려운 점 양해 부탁드립니다.</p>
        <ul class="contact-rows">
          <li><ui:icon name="phone"/><div><strong>전화</strong><a href="tel:${fn:replace(company.phone, '-', '')}"><c:out value="${company.phone}"/></a></div></li>
          <c:if test="${not empty company.fax}"><li><ui:icon name="fax"/><div><strong>팩스</strong><span><c:out value="${company.fax}"/></span></div></li></c:if>
          <li><ui:icon name="mail"/><div><strong>이메일</strong><a href="mailto:${fn:escapeXml(company.email)}"><c:out value="${company.email}"/></a></div></li>
          <li><ui:icon name="pin"/><div><strong>주소</strong><span><c:out value="${company.address}"/></span></div></li>
        </ul>
      </aside>

      <div class="contact-main">
        <c:if test="${not empty successMessage}">
          <p class="alert alert-success" role="status"><c:out value="${successMessage}"/></p>
        </c:if>

        <form:form modelAttribute="inquiryForm" action="${ctx}/contact" method="post" cssClass="form" id="contactForm" novalidate="novalidate">
          <div class="form-row">
            <div class="field">
              <label for="name">이름 <em>*</em></label>
              <form:input path="name" id="name" maxlength="50" autocomplete="name" cssErrorClass="is-error"/>
              <form:errors path="name" cssClass="field-error" element="p"/>
            </div>
            <div class="field">
              <label for="company">회사명</label>
              <form:input path="company" id="company" maxlength="100" autocomplete="organization"/>
              <form:errors path="company" cssClass="field-error" element="p"/>
            </div>
          </div>
          <div class="form-row">
            <div class="field">
              <label for="email">이메일 <em>*</em></label>
              <form:input path="email" id="email" type="email" maxlength="100" autocomplete="email" cssErrorClass="is-error"/>
              <form:errors path="email" cssClass="field-error" element="p"/>
            </div>
            <div class="field">
              <label for="phone">연락처</label>
              <form:input path="phone" id="phone" type="tel" maxlength="20" autocomplete="tel" placeholder="010-0000-0000" cssErrorClass="is-error"/>
              <form:errors path="phone" cssClass="field-error" element="p"/>
            </div>
          </div>
          <div class="field">
            <label for="message">문의 내용 <em>*</em></label>
            <form:textarea path="message" id="message" rows="7" maxlength="2000" cssErrorClass="is-error"
                           placeholder="제품 종류, 예상 수량(월·연간), 희망 납기, 도면·샘플 유무 등을 적어 주세요."/>
            <p class="char-count"><span id="messageCount">0</span> / 2000</p>
            <form:errors path="message" cssClass="field-error" element="p"/>
          </div>

          <div class="privacy" id="privacy">
            <h3>개인정보 수집·이용 안내</h3>
            <ul>
              <li>수집 항목: 이름, 회사명, 이메일, 연락처, 문의 내용</li>
              <li>이용 목적: 문의 확인 및 답변</li>
              <li>보유 기간: 문의 처리 후 1년 (관계 법령에 따라 보관이 필요한 경우 그 기간)</li>
            </ul>
            <label class="check">
              <form:checkbox path="agree" id="agree"/> 개인정보 수집·이용에 동의합니다. <em>*</em>
            </label>
            <form:errors path="agree" cssClass="field-error" element="p"/>
          </div>

          <div class="btn-row center">
            <button type="submit" class="btn btn-navy btn-lg">문의 보내기</button>
          </div>
        </form:form>
      </div>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
<script src="${ctx}/js/contact.js"></script>
</body>
</html>
