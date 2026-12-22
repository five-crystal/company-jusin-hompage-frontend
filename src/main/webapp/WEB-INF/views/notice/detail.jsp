<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 공지사항 보기   ← NoticeController.detail(id)
  Model: notice
  ※ 관리자가 쓴 글이라도 <c:out> 으로 출력해서 HTML/스크립트가 실행되지 않게 해요 (XSS 방지).
     줄바꿈은 CSS(white-space: pre-line)로 살려요.
--%>
<c:set var="pageTitle" value="${notice.title}"/>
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
      <article class="board-view">
        <header class="board-view-head">
          <c:if test="${notice.pinned}"><span class="badge badge-cyan">공지</span></c:if>
          <h2><c:out value="${notice.title}"/></h2>
          <p class="meta"><span>작성일 ${notice.createdDate}</span><span>조회 ${notice.viewCount}</span></p>
        </header>
        <div class="board-view-body"><c:out value="${notice.content}"/></div>
      </article>
      <div class="btn-row center">
        <a class="btn btn-navy" href="${ctx}/notice">목록</a>
      </div>
    </div>
  </section>
</main>

<%@ include file="/WEB-INF/views/layout/footer.jspf" %>
</body>
</html>
