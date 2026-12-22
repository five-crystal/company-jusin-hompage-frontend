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
<c:set var="subDesc" value="생산부터 검사까지 한곳에서 책임집니다."/>
<!DOCTYPE html>
<html lang="ko">
<head>
  <%@ include file="/WEB-INF/views/layout/head.jspf" %>
</head>
<body id="top">
<%@ include file="/WEB-INF/views/layout/header.jspf" %>

<main id="content">
  <%@ include file="/WEB-INF/views/layout/subVisual.jspf" %>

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
