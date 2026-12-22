<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 제품 목록   ← ProductController.list()
  Model: products (List<Product>)
--%>
<c:set var="pageTitle" value="제품소개"/>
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

  <section class="section reveal">
    <div class="inner">
      <div class="sec-head"><h2 class="sec-title">PRODUCT LINE-UP</h2></div>
      <p class="sec-desc dark">제품을 누르면 자세한 정보를 볼 수 있어요. 형태·색상·마감은 고객사 사양에 맞춰 양산할 수 있습니다.</p>

      <ul class="product-grid">
        <c:forEach var="p" items="${products}">
          <li class="product-card">
            <a href="${ctx}/products/${p.id}">
              <span class="product-thumb">
                <img src="${ctx}${img[p.imageSlotKey].url}" alt="<c:out value='${img[p.imageSlotKey].altText}'/>" loading="lazy">
                <span class="chip"><c:out value="${p.tag}"/></span>
              </span>
              <span class="product-body">
                <span class="product-cat"><c:out value="${p.category}"/></span>
                <strong class="product-name"><c:out value="${p.name}"/></strong>
                <span class="product-summary"><c:out value="${p.summary}"/></span>
                <span class="tags">
                  <c:forEach var="f" items="${p.featureList}"><span><c:out value="${f}"/></span></c:forEach>
                </span>
                <span class="link-arrow">자세히 보기 <ui:icon name="arrow" size="16"/></span>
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
