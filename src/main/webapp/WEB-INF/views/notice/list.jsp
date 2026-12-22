<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 공지사항 목록   ← NoticeController.list(page, keyword)
  Model: result (PageResult<Notice> : items, page, totalPages, startPage, endPage …), keyword
--%>
<c:set var="pageTitle" value="공지사항"/>
<c:set var="pageCss" value="sub"/>
<c:set var="subSlot" value="sub-notice"/>
<c:set var="subTitle" value="공지사항"/>
<c:set var="subEn" value="NOTICE"/>
<c:set var="subDesc" value="주신기업사의 새로운 소식을 알려 드립니다."/>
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
    <div class="inner">
      <div class="board-top">
        <p class="board-count">전체 <strong>${result.totalCount}</strong>건</p>
        <%-- GET 방식 검색 폼: 검색어가 주소에 ?keyword= 로 붙어서, 결과 화면을 즐겨찾기·공유할 수 있어요 --%>
        <form class="board-search" action="${ctx}/notice" method="get" role="search">
          <label for="keyword" class="sr-only">제목 검색</label>
          <input type="search" id="keyword" name="keyword" value="<c:out value='${keyword}'/>" placeholder="제목으로 검색">
          <button type="submit" aria-label="검색"><ui:icon name="search" size="18"/></button>
        </form>
      </div>

      <table class="board-table">
        <caption class="sr-only">공지사항 목록</caption>
        <colgroup><col class="col-no"><col><col class="col-date"><col class="col-view"></colgroup>
        <thead>
          <tr><th scope="col">번호</th><th scope="col">제목</th><th scope="col">작성일</th><th scope="col">조회</th></tr>
        </thead>
        <tbody>
          <%-- varStatus.index : 0부터 세는 반복 순번 → 글 번호 = 시작번호 - 순번 --%>
          <c:forEach var="n" items="${result.items}" varStatus="st">
            <tr class="${n.pinned ? 'is-pinned' : ''}">
              <td class="no">
                <c:choose>
                  <c:when test="${n.pinned}"><span class="badge badge-cyan">공지</span></c:when>
                  <c:otherwise>${result.startNumber - st.index}</c:otherwise>
                </c:choose>
              </td>
              <td class="subject"><a href="${ctx}/notice/${n.id}"><c:out value="${n.title}"/></a></td>
              <td class="date">${n.createdDate}</td>
              <td class="view">${n.viewCount}</td>
            </tr>
          </c:forEach>
          <c:if test="${empty result.items}">
            <tr><td colspan="4" class="empty">
              <c:choose>
                <c:when test="${not empty keyword}">'<c:out value="${keyword}"/>' 검색 결과가 없습니다.</c:when>
                <c:otherwise>등록된 공지사항이 없습니다.</c:otherwise>
              </c:choose>
            </td></tr>
          </c:if>
        </tbody>
      </table>

      <%-- 페이지 번호: 검색어가 있으면 링크에 함께 붙여요 (c:url + c:param 이 인코딩해 줘요) --%>
      <nav class="pagination" aria-label="페이지">
        <c:if test="${result.hasPrev}">
          <c:url var="prevUrl" value="/notice"><c:param name="page" value="${result.startPage - 1}"/><c:if test="${not empty keyword}"><c:param name="keyword" value="${keyword}"/></c:if></c:url>
          <a href="${prevUrl}" aria-label="이전 페이지 묶음">‹</a>
        </c:if>
        <c:forEach var="p" begin="${result.startPage}" end="${result.endPage}">
          <c:url var="pageUrl" value="/notice"><c:param name="page" value="${p}"/><c:if test="${not empty keyword}"><c:param name="keyword" value="${keyword}"/></c:if></c:url>
          <a href="${pageUrl}" class="${p == result.page ? 'on' : ''}" ${p == result.page ? 'aria-current="page"' : ''}>${p}</a>
        </c:forEach>
        <c:if test="${result.hasNext}">
          <c:url var="nextUrl" value="/notice"><c:param name="page" value="${result.endPage + 1}"/><c:if test="${not empty keyword}"><c:param name="keyword" value="${keyword}"/></c:if></c:url>
          <a href="${nextUrl}" aria-label="다음 페이지 묶음">›</a>
        </c:if>
      </nav>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
