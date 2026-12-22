<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 회사소개   ← CompanyController.about()
  Model: historyList(연혁), certifications(인증), company, img
--%>
<c:set var="pageTitle" value="회사소개"/>
<c:set var="pageCss" value="sub"/>
<c:set var="subSlot" value="sub-company"/>
<c:set var="subTitle" value="회사소개"/>
<c:set var="subEn" value="COMPANY"/>
<c:set var="subDesc" value="1970년대부터 플라스틱 부품을 만들어 온 주신기업사를 소개합니다."/>
<!DOCTYPE html>
<html lang="ko">
<head>
  <%@ include file="/WEB-INF/views/layout/head.jspf" %>
</head>
<body id="top">
<%@ include file="/WEB-INF/views/layout/header.jspf" %>

<main id="content">
  <%@ include file="/WEB-INF/views/layout/subVisual.jspf" %>

  <%-- 페이지 안 이동 탭 (모바일에서는 가로로 밀어서 봐요) --%>
  <nav class="sub-tabs" aria-label="회사소개 메뉴">
    <div class="inner">
      <a href="#greeting">인사말</a><a href="#overview">회사개요</a><a href="#history">연혁</a><a href="#certification">인증</a><a href="#location">오시는 길</a>
    </div>
  </nav>

  <%-- 인사말 --%>
  <section class="section reveal" id="greeting">
    <div class="inner split">
      <div class="split-text">
        <div class="sec-head"><h2 class="sec-title">GREETING</h2></div>
        <p class="lead">작은 부품 하나에도<br><strong>정밀함과 신뢰</strong>를 담습니다.</p>
        <p>노브는 사용자가 주방 가전을 쓸 때 가장 먼저, 가장 자주 손이 닿는 부품입니다.
           <c:out value="${company.nameKo}"/>는 1970년대 유리아수지 노브 사출을 시작으로
           시대에 맞는 디자인과 소재의 노브를 만들어 왔고, 가전과 자동차 부품까지 생산 경험을 넓혀 왔습니다.</p>
        <p>유리아·멜라민 같은 열경화성 수지는 직접 사출하고, 열가소성 수지 부품은 협력사에서 성형한 뒤
           저희가 조립과 검사를 맡아 완성품으로 납품합니다.</p>
        <p>연구개발전담부서와 품질경영시스템을 바탕으로, 고객사가 믿고 맡길 수 있는 부품을
           꾸준히 공급하겠습니다.</p>
        <p class="sign"><c:out value="${company.nameKo}"/> 대표 <strong><c:out value="${company.ceo}"/></strong></p>
      </div>
      <div class="split-media">
        <img src="${ctx}${img['company-greeting'].url}" alt="<c:out value='${img["company-greeting"].altText}'/>" loading="lazy">
      </div>
    </div>
  </section>

  <%-- 회사개요: 값은 application.yml 의 company.* 에서 와요 --%>
  <section class="section bg-gray reveal" id="overview">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">OVERVIEW</h2></div>
      <table class="info-table">
        <caption class="sr-only">회사 개요</caption>
        <tbody>
          <tr><th scope="row">회사명</th><td><c:out value="${company.nameKo}"/> (<c:out value="${company.nameHanja}"/> · <c:out value="${company.nameEn}"/>)</td></tr>
          <tr><th scope="row">대표자</th><td><c:out value="${company.ceo}"/></td></tr>
          <tr><th scope="row">설립</th><td>1970년대</td></tr>
          <tr><th scope="row">주요 제품</th><td>가스레인지 노브, 가전용 플라스틱 부품, OEM 양산 (자동차 부품 생산 경험)</td></tr>
          <tr><th scope="row">생산 방식</th><td>유리아·멜라민(열경화성) 수지 직접 사출 / 열가소성 수지 부품 협력사 성형 후 자체 조립·검사</td></tr>
          <tr><th scope="row">인증</th><td>
            <c:forEach var="c" items="${certifications}" varStatus="st">
              <c:out value="${c.name}"/><c:if test="${!st.last}">, </c:if>
            </c:forEach>
          </td></tr>
          <tr><th scope="row">주소</th><td><c:out value="${company.address}"/></td></tr>
          <tr><th scope="row">연락처</th><td>TEL <c:out value="${company.phone}"/><c:if test="${not empty company.fax}"> / FAX <c:out value="${company.fax}"/></c:if></td></tr>
        </tbody>
      </table>
    </div>
  </section>

  <%-- 연혁: DB(history 테이블) 데이터를 반복해서 그려요 --%>
  <section class="section reveal" id="history">
    <div class="inner split split-reverse">
      <div class="split-text">
        <div class="sec-head"><h2 class="sec-title">HISTORY</h2></div>
        <ol class="timeline">
          <c:forEach var="h" items="${historyList}">
            <li>
              <span class="timeline-period"><c:out value="${h.period}"/></span>
              <div>
                <h3><c:out value="${h.title}"/></h3>
                <p><c:out value="${h.description}"/></p>
              </div>
            </li>
          </c:forEach>
        </ol>
      </div>
      <div class="split-media">
        <img src="${ctx}${img['company-history'].url}" alt="<c:out value='${img["company-history"].altText}'/>" loading="lazy">
        <p class="media-caption">연대별 노브 견본 전시판 (1970년대 ~ 2010년대)</p>
      </div>
    </div>
  </section>

  <%-- 인증 --%>
  <section class="section bg-navy reveal" id="certification">
    <div class="inner split">
      <div class="split-text">
        <div class="sec-head sec-head-light"><h2 class="sec-title">CERTIFICATION</h2></div>
        <ul class="cert-rows">
          <c:forEach var="c" items="${certifications}">
            <li>
              <span class="circle-icon white small"><ui:icon name="${c.icon}" size="26"/></span>
              <div>
                <strong><c:out value="${c.name}"/></strong>
                <span><c:out value="${c.issuer}"/><c:if test="${not empty c.issuedYear}"> · ${c.issuedYear}</c:if></span>
              </div>
            </li>
          </c:forEach>
        </ul>
      </div>
      <div class="split-media">
        <img src="${ctx}${img['company-certificates'].url}" alt="<c:out value='${img["company-certificates"].altText}'/>" loading="lazy">
      </div>
    </div>
  </section>

  <%-- 오시는 길 --%>
  <section class="section reveal" id="location">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">LOCATION</h2></div>
      <div class="location-box">
        <div class="map-placeholder">
          <ui:icon name="pin" size="40"/>
          <p>지도 API 키를 발급받으면 이 자리에 지도를 넣을 수 있어요.</p>
          <%-- c:url + c:param : 주소의 한글·공백을 URL 에 맞게 인코딩해 줘요 --%>
          <c:url var="mapUrl" value="https://www.google.com/maps/search/">
            <c:param name="api" value="1"/>
            <c:param name="query" value="${company.address}"/>
          </c:url>
          <a class="btn btn-line" target="_blank" rel="noopener" href="${fn:escapeXml(mapUrl)}">지도에서 보기</a>
        </div>
        <ul class="contact-rows">
          <li><ui:icon name="pin"/><div><strong>주소</strong><span><c:out value="${company.address}"/></span></div></li>
          <li><ui:icon name="phone"/><div><strong>전화</strong><a href="tel:${fn:replace(company.phone, '-', '')}"><c:out value="${company.phone}"/></a></div></li>
          <c:if test="${not empty company.fax}"><li><ui:icon name="fax"/><div><strong>팩스</strong><span><c:out value="${company.fax}"/></span></div></li></c:if>
          <li><ui:icon name="mail"/><div><strong>이메일</strong><a href="mailto:${fn:escapeXml(company.email)}"><c:out value="${company.email}"/></a></div></li>
        </ul>
      </div>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
