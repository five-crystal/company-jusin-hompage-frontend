<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${fn:escapeXml(company.nameKo)} | ${fn:escapeXml(company.slogan)}</title>
    <meta name="description" content="${fn:escapeXml(company.description)}">
    <meta property="og:title" content="${fn:escapeXml(company.nameKo)} (${fn:escapeXml(company.nameEn)})">
    <meta property="og:description" content="${fn:escapeXml(company.description)}">
    <meta property="og:image" content="${pageContext.request.contextPath}/images/product-knob-rosegold-01.jpg">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/app/app.css">
</head>
<body>

<%-- 헤더: JSP가 서버에서 그림 --%>
<header class="site-header" id="siteHeader">
    <div class="container header-inner">
        <a class="logo" href="#top" aria-label="${fn:escapeXml(company.nameKo)} 처음으로">
            <span class="logo-mark" aria-hidden="true"></span>
            <span class="logo-text">
                <strong>${fn:escapeXml(company.nameKo)}</strong>
                <small>${fn:escapeXml(company.nameEn)}</small>
            </span>
        </a>
        <button class="menu-toggle" id="menuToggle" aria-expanded="false" aria-controls="siteNav">
            <span class="sr-only">메뉴 열기</span><span></span><span></span><span></span>
        </button>
        <nav class="site-nav" id="siteNav" aria-label="주요 메뉴">
            <a href="#about">회사소개</a>
            <a href="#history">연혁</a>
            <a href="#products">제품</a>
            <a href="#facilities">설비</a>
            <a href="#quality">품질·인증</a>
            <a href="#contact" class="nav-cta">문의하기</a>
        </nav>
    </div>
</header>

<main id="top">
    <%-- 히어로: 검색엔진에도 보이도록 JSP에서 렌더링 --%>
    <section class="hero">
        <div class="hero-media" aria-hidden="true">
            <img src="${pageContext.request.contextPath}/images/product-knob-rosegold-02.jpg" alt="">
        </div>
        <div class="container hero-inner">
            <p class="eyebrow">GAS RANGE KNOB SPECIALIST</p>
            <h1>손끝에 닿는 품질,<br>${fn:escapeXml(company.nameKo)}</h1>
            <p class="hero-lead">${fn:escapeXml(company.slogan)}</p>
            <div class="hero-actions">
                <a class="btn btn-primary" href="#products">제품 보기</a>
                <a class="btn btn-ghost" href="#contact">견적·제품 문의</a>
            </div>
            <dl class="hero-stats">
                <div><dt>설립 이래</dt><dd>1970년대~</dd></div>
                <div><dt>품질경영</dt><dd>ISO 9001</dd></div>
                <div><dt>협력사</dt><dd>린나이코리아</dd></div>
            </dl>
        </div>
    </section>

    <%-- 아래 섹션들은 React가 /api 데이터를 받아 그림 --%>
    <div id="root">
        <noscript><p class="container noscript">이 페이지를 보려면 JavaScript를 켜 주세요.</p></noscript>
    </div>
</main>

<%-- 푸터: 회사 정보를 JSP가 서버에서 그림 --%>
<footer class="site-footer">
    <div class="container footer-inner">
        <div>
            <p class="footer-name">${fn:escapeXml(company.nameKo)} <span>${fn:escapeXml(company.nameEn)}</span></p>
            <p class="footer-desc">${fn:escapeXml(company.description)}</p>
        </div>
        <ul class="footer-info">
            <li><span>대표</span>${fn:escapeXml(company.ceo)}</li>
            <li><span>주소</span>${fn:escapeXml(company.address)}</li>
            <li><span>전화</span>${fn:escapeXml(company.phone)}</li>
            <li><span>팩스</span>${fn:escapeXml(company.fax)}</li>
            <li><span>이메일</span>${fn:escapeXml(company.email)}</li>
            <li><span>사업자등록번호</span>${fn:escapeXml(company.businessNumber)}</li>
        </ul>
    </div>
    <div class="container footer-bottom">
        <p>&copy; <span id="year"></span> ${fn:escapeXml(company.nameEn)}. All rights reserved.</p>
        <a href="#top" class="to-top">맨 위로 ↑</a>
    </div>
</footer>

<script src="${pageContext.request.contextPath}/js/common.js"></script>
<script type="module" src="${pageContext.request.contextPath}/app/app.js"></script>
</body>
</html>
