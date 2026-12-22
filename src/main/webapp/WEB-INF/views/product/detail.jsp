<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 제품 상세   ← ProductController.detail(id)
  Model: product (선택한 제품), products (다른 제품 목록용)
--%>
<c:set var="pageTitle" value="${product.name}"/>
<c:set var="pageCss" value="sub"/>
<c:set var="subSlot" value="sub-product"/>
<c:set var="subTitle" value="제품소개"/>
<c:set var="subEn" value="PRODUCTS"/>
<c:set var="subDesc" value="대표 제품인 노브부터 고객사 사양에 맞춘 부품까지 생산합니다."/>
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
    <div class="inner product-detail">
      <div class="product-detail-media">
        <img src="${ctx}${img[product.imageSlotKey].url}" alt="<c:out value='${img[product.imageSlotKey].altText}'/>">
      </div>
      <div class="product-detail-info">
        <span class="chip"><c:out value="${product.tag}"/></span>
        <p class="product-cat"><c:out value="${product.category}"/></p>
        <h2><c:out value="${product.name}"/></h2>
        <p class="product-summary"><c:out value="${product.summary}"/></p>
        <p class="product-desc"><c:out value="${product.description}"/></p>
        <h3>주요 특징</h3>
        <ul class="check-list">
          <c:forEach var="f" items="${product.featureList}"><li><c:out value="${f}"/></li></c:forEach>
        </ul>
        <div class="btn-row">
          <a class="btn btn-navy" href="${ctx}/contact">이 제품 문의하기</a>
          <a class="btn btn-line" href="${ctx}/products">목록으로</a>
        </div>
      </div>
    </div>
  </section>

  <section class="section bg-gray">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">OTHER PRODUCTS</h2></div>
      <ul class="family-list">
        <c:forEach var="p" items="${products}">
          <c:if test="${p.id != product.id}">
            <li>
              <a href="${ctx}/products/${p.id}">
                <img src="${ctx}${img[p.imageSlotKey].url}" alt="<c:out value='${img[p.imageSlotKey].altText}'/>" loading="lazy">
                <span class="chip"><c:out value="${p.tag}"/></span>
                <span class="family-text"><strong><c:out value="${p.name}"/></strong><span><c:out value="${p.summary}"/></span></span>
              </a>
            </li>
          </c:if>
        </c:forEach>
      </ul>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
