<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 설비·품질   ← FacilityController.list(type)
  Model: facilities (선택한 종류의 설비), type (null / PRODUCTION / INSPECTION), certifications
--%>
<c:set var="pageTitle" value="설비·품질"/>
<c:set var="pageCss" value="sub"/>
<c:set var="subSlot" value="sub-facility"/>
<c:set var="subTitle" value="설비·품질"/>
<c:set var="subEn" value="FACILITY & QUALITY"/>
<c:set var="subDesc" value="사출부터 조립·검사까지 한곳에서 책임집니다."/>
<!DOCTYPE html>
<html lang="ko">
<head>
  <%@ include file="/WEB-INF/views/layout/head.jspf" %>
</head>
<body id="top">
<%@ include file="/WEB-INF/views/layout/header.jspf" %>

<main id="content">
  <%@ include file="/WEB-INF/views/layout/subVisual.jspf" %>

  <%-- 생산 공정: 실제 사출 설비 사진이 없어서 글과 아이콘으로만 설명해요 (AI 사진을 실제 설비처럼 쓰지 않기) --%>
  <section class="section bg-gray reveal">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">PROCESS</h2></div>
      <ol class="process-steps">
        <li>
          <span class="step-no">01</span>
          <span class="circle-icon small"><ui:icon name="production" size="26"/></span>
          <h3>사출 성형</h3>
          <p>유리아·멜라민(열경화성) 수지 부품은 자체 사출하고, 열가소성 수지 부품은 협력사에서 성형합니다.</p>
        </li>
        <li>
          <span class="step-no">02</span>
          <span class="circle-icon small"><ui:icon name="rnd" size="26"/></span>
          <h3>조립 · 가공</h3>
          <p>열융착기로 캡과 링을 결합하는 등, 모든 부품의 조립은 주신기업사에서 직접 합니다.</p>
        </li>
        <li>
          <span class="step-no">03</span>
          <span class="circle-icon small"><ui:icon name="inspection" size="26"/></span>
          <h3>품질 검사</h3>
          <p>투영기로 치수와 형상을, 실체 현미경으로 표면과 인쇄 상태를 확인합니다.</p>
        </li>
        <li>
          <span class="step-no">04</span>
          <span class="circle-icon small"><ui:icon name="shipping" size="26"/></span>
          <h3>포장 · 출하</h3>
          <p>전용 트레이에 하나씩 담아 외관 손상 없이 양산 납품합니다.</p>
        </li>
      </ol>
    </div>
  </section>

  <section class="section reveal">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">FACILITY</h2></div>

      <%-- 탭을 누르면 ?type= 값이 바뀌어 서버가 다시 걸러서 보여 줘요 (페이지 새로고침 방식) --%>
      <nav class="filter-tabs" aria-label="설비 종류">
        <a href="${ctx}/facilities"                 class="${empty type ? 'on' : ''}">전체</a>
        <a href="${ctx}/facilities?type=PRODUCTION" class="${type == 'PRODUCTION' ? 'on' : ''}">생산 설비</a>
        <a href="${ctx}/facilities?type=INSPECTION" class="${type == 'INSPECTION' ? 'on' : ''}">품질 검사</a>
      </nav>

      <ul class="facility-grid">
        <c:forEach var="f" items="${facilities}">
          <li class="facility-card">
            <div class="facility-thumb">
              <img src="${ctx}${img[f.imageSlotKey].url}" alt="<c:out value='${img[f.imageSlotKey].altText}'/>" loading="lazy">
            </div>
            <div class="facility-body">
              <span class="badge ${f.type == 'INSPECTION' ? 'badge-cyan' : 'badge-navy'}">${f.typeName}</span>
              <h3><c:out value="${f.name}"/></h3>
              <p class="model"><c:out value="${f.model}"/></p>
              <p><c:out value="${f.description}"/></p>
            </div>
          </li>
        </c:forEach>
      </ul>
    </div>
  </section>

  <section class="section bg-navy reveal">
    <div class="inner split">
      <div class="split-text">
        <div class="sec-head sec-head-light"><h2 class="sec-title">QUALITY</h2></div>
        <p class="lead light">품질경영시스템과 기술 인증으로<br>믿을 수 있는 부품을 만듭니다.</p>
        <ul class="cert-rows">
          <c:forEach var="c" items="${certifications}">
            <li>
              <span class="circle-icon white small"><ui:icon name="${c.icon}" size="26"/></span>
              <div><strong><c:out value="${c.name}"/></strong><span><c:out value="${c.issuer}"/><c:if test="${not empty c.issuedYear}"> · ${c.issuedYear}</c:if></span></div>
            </li>
          </c:forEach>
        </ul>
      </div>
      <div class="split-media">
        <img src="${ctx}${img['company-certificates'].url}" alt="<c:out value='${img["company-certificates"].altText}'/>" loading="lazy">
      </div>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
