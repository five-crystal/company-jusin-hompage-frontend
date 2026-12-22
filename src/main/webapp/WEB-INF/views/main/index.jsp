<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  ============================================================
   [View] 메인 페이지   ← MainController.index()
  ------------------------------------------------------------
   Controller 가 Model 에 담아 준 값
     products       : 제품 목록       (List<Product>)
     certifications : 인증 목록       (List<Certification>)
     historyList    : 연혁 목록       (List<HistoryItem>)
     notices        : 최신 공지 4개   (List<Notice>)
   GlobalModelAdvice 가 넣어 준 값
     company        : 회사 정보
     img            : 사진 슬롯 Map  → ${img['슬롯이름'].url}
  ============================================================
--%>
<c:set var="pageCss" value="main"/>
<!DOCTYPE html>
<html lang="ko">
<head>
  <%@ include file="/WEB-INF/views/layout/head.jspf" %>
</head>
<body class="page-main" id="top">
<%@ include file="/WEB-INF/views/layout/header.jspf" %>

<main id="content">

  <%-- ========== 1. 메인 비주얼 ========== --%>
  <section class="hero">
    <%-- picture: 화면 폭에 따라 다른 사진을 보여 줘요 (모바일 = 세로 사진) --%>
    <picture class="hero-bg">
      <source media="(max-width: 768px)" srcset="${ctx}${img['main-hero-mobile'].url}">
      <img src="${ctx}${img['main-hero-pc'].url}" alt="<c:out value='${img["main-hero-pc"].altText}'/>">
    </picture>

    <div class="inner hero-inner">
      <div class="hero-text">
        <p class="hero-en">Precision in every detail</p>
        <h2 class="hero-title">손끝에 닿는 정밀함,<br>노브 하나에 담는 신뢰</h2>
        <p class="hero-desc">
          <c:out value="${company.nameKo}"/>는 1970년대부터 가스레인지 노브와 가전용 노브를<br class="pc-only">
          생산하며 쌓아 온 경험으로 정밀한 부품을 만듭니다.
        </p>
        <div class="hero-bar" aria-hidden="true"><span></span></div>
      </div>

      <%-- 오른쪽 "Business Area" 상자 (모바일에서는 사진 아래로 내려가요) --%>
      <aside class="business-box" aria-label="사업 영역">
        <h3>Business Area</h3>
        <ol>
          <li>
            <a href="${ctx}/products">
              <strong>01. 가스레인지 노브</strong>
              <span>매트 블랙·로즈골드·실버 등 주방 가전 디자인에 맞춘 노브</span>
            </a>
          </li>
          <li>
            <a href="${ctx}/products">
              <strong>02. 가전 노브 · OEM</strong>
              <span>고객사 사양에 맞춘 형태·색상·마감 주문 생산</span>
            </a>
          </li>
          <li>
            <a href="${ctx}/facilities">
              <strong>03. 조립 · 품질검사</strong>
              <span>열융착 조립과 투영기·현미경 검사로 완성하는 품질</span>
            </a>
          </li>
        </ol>
      </aside>
    </div>
  </section>

  <%-- ========== 2. 강점 (참고 디자인의 SERVICE 영역) ========== --%>
  <section class="section strength reveal">
    <div class="inner">
      <div class="sec-head">
        <h2 class="sec-title">OUR STRENGTH</h2>
      </div>
      <ul class="strength-list">
        <li>
          <span class="circle-icon"><ui:icon name="rnd" size="40"/></span>
          <h3>연구개발</h3>
          <p>연구개발전담부서를 갖추고<br>새로운 노브를 개발합니다.</p>
          <a class="btn-more" href="${ctx}/company">more <ui:icon name="plus" size="14"/></a>
        </li>
        <li>
          <span class="circle-icon"><ui:icon name="production" size="40"/></span>
          <h3>자체 생산</h3>
          <p>열융착·조립 설비로<br>직접 생산합니다.</p>
          <a class="btn-more" href="${ctx}/facilities?type=PRODUCTION">more <ui:icon name="plus" size="14"/></a>
        </li>
        <li>
          <span class="circle-icon"><ui:icon name="inspection" size="40"/></span>
          <h3>품질 검사</h3>
          <p>투영기·현미경으로 치수와<br>외관을 꼼꼼히 확인합니다.</p>
          <a class="btn-more" href="${ctx}/facilities?type=INSPECTION">more <ui:icon name="plus" size="14"/></a>
        </li>
        <li>
          <span class="circle-icon"><ui:icon name="shipping" size="40"/></span>
          <h3>포장 · 출하</h3>
          <p>전용 트레이에 담아<br>흠집 없이 출하합니다.</p>
          <a class="btn-more" href="${ctx}/products">more <ui:icon name="plus" size="14"/></a>
        </li>
      </ul>
    </div>
  </section>

  <%-- ========== 3. 연혁 (참고 디자인의 SOLUTION HISTORY 영역) ========== --%>
  <section class="section history reveal">
    <div class="inner">
      <div class="sec-head sec-head-light">
        <h2 class="sec-title">HISTORY</h2>
      </div>
      <div class="history-grid">
        <a class="history-main" href="${ctx}/company#history">
          <img src="${ctx}${img['main-history'].url}" alt="<c:out value='${img["main-history"].altText}'/>" loading="lazy">
          <div class="history-main-text">
            <h3>1970년대부터 이어 온 노브 한 길</h3>
            <p>시대별로 생산한 노브 견본을 지금도 한 벽에 모아 두고 있습니다.
               유리아수지 노브에서 시작해 메탈 링, 매트 블랙과 로즈골드까지 주방의 변화와 함께해 왔습니다.</p>
          </div>
        </a>

        <%-- 연혁 목록 중 2000년대(4번째)와 2010년대(5번째)를 카드로 보여 줘요 --%>
        <c:set var="cardImages" value="${['main-history-card1', 'main-history-card2']}"/>
        <c:forEach var="h" items="${historyList}" begin="3" end="4" varStatus="st">
          <c:set var="slotKey" value="${cardImages[st.index - 3]}"/>
          <article class="history-card">
            <img src="${ctx}${img[slotKey].url}" alt="<c:out value='${img[slotKey].altText}'/>" loading="lazy">
            <div class="history-card-body">
              <h3><c:out value="${h.title}"/></h3>
              <p class="date"><c:out value="${h.period}"/></p>
              <p><c:out value="${h.description}"/></p>
              <a class="link-more" href="${ctx}/company#history">more +</a>
            </div>
          </article>
        </c:forEach>
      </div>
    </div>
  </section>

  <%-- ========== 4. 공지사항 (참고 디자인의 NEWS 영역) ========== --%>
  <section class="section news reveal">
    <div class="inner">
      <div class="sec-head">
        <h2 class="sec-title">NOTICE</h2>
        <a class="sec-more" href="${ctx}/notice">전체보기 <ui:icon name="plus" size="14"/></a>
      </div>
      <div class="news-grid">
        <ul class="news-list">
          <c:forEach var="n" items="${notices}">
            <li>
              <a href="${ctx}/notice/${n.id}">
                <span class="date-box">
                  <strong>${n.createdDay}</strong>
                  <small>${n.createdMonthYear}</small>
                </span>
                <span class="news-text">
                  <strong><c:out value="${n.title}"/></strong>
                  <span><c:out value="${fn:length(n.content) > 60 ? fn:substring(n.content, 0, 60).concat('…') : n.content}"/></span>
                </span>
              </a>
            </li>
          </c:forEach>
          <c:if test="${empty notices}">
            <li class="empty">등록된 공지사항이 없습니다.</li>
          </c:if>
        </ul>
        <a class="news-banner" href="${ctx}/contact">
          <img src="${ctx}${img['main-notice'].url}" alt="<c:out value='${img["main-notice"].altText}'/>" loading="lazy">
          <span class="news-banner-text">
            <strong>견적 · 제품 문의</strong>
            <span>필요한 노브의 형태와 수량을 알려 주시면<br>담당자가 빠르게 연락드립니다.</span>
          </span>
        </a>
      </div>
    </div>
  </section>

  <%-- ========== 5. 인증 (참고 디자인의 CONTENTS SYSTEM 영역) ========== --%>
  <section class="section cert reveal">
    <div class="inner">
      <div class="sec-head sec-head-light">
        <h2 class="sec-title">CERTIFICATION</h2>
      </div>
      <p class="sec-desc">품질경영시스템과 기술 인증을 바탕으로 믿을 수 있는 부품을 공급합니다.</p>
      <ul class="cert-list">
        <c:forEach var="c" items="${certifications}">
          <li>
            <span class="circle-icon white"><ui:icon name="${c.icon}" size="38"/></span>
            <strong><c:out value="${c.name}"/></strong>
            <span><c:out value="${c.issuer}"/><c:if test="${not empty c.issuedYear}"> · ${c.issuedYear}</c:if></span>
          </li>
        </c:forEach>
      </ul>
    </div>
  </section>

  <%-- ========== 6. 제품 (참고 디자인의 FAMILY 영역) ========== --%>
  <section class="section family reveal">
    <div class="inner">
      <div class="sec-head">
        <h2 class="sec-title">PRODUCTS</h2>
        <a class="sec-more" href="${ctx}/products">전체보기 <ui:icon name="plus" size="14"/></a>
      </div>
      <ul class="family-list">
        <c:forEach var="p" items="${products}">
          <li>
            <a href="${ctx}/products/${p.id}">
              <img src="${ctx}${img[p.imageSlotKey].url}" alt="<c:out value='${img[p.imageSlotKey].altText}'/>" loading="lazy">
              <span class="chip"><c:out value="${p.tag}"/></span>
              <span class="family-text">
                <strong><c:out value="${p.name}"/></strong>
                <span><c:out value="${p.summary}"/></span>
              </span>
            </a>
          </li>
        </c:forEach>
      </ul>
    </div>
  </section>

</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
