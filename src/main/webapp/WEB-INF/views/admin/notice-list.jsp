<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 공지 목록   ← AdminNoticeController.list()
  Model: result (PageResult<Notice>), keyword
--%>
<c:set var="adminTitle" value="공지사항"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<div class="toolbar">
  <form action="${ctx}/admin/notices" method="get" class="search">
    <input type="search" name="keyword" value="<c:out value='${keyword}'/>" placeholder="제목 검색" aria-label="제목 검색">
    <button type="submit" class="btn btn-line">검색</button>
  </form>
  <a class="btn btn-navy" href="${ctx}/admin/notices/new">+ 새 공지 쓰기</a>
</div>

<section class="panel">
  <table class="admin-table">
    <thead><tr><th>번호</th><th>제목</th><th>작성일</th><th>조회</th><th>관리</th></tr></thead>
    <tbody>
      <c:forEach var="n" items="${result.items}" varStatus="st">
        <tr>
          <td>${result.startNumber - st.index}</td>
          <td class="left">
            <c:if test="${n.pinned}"><span class="badge badge-cyan">고정</span></c:if>
            <a href="${ctx}/admin/notices/${n.id}/edit"><c:out value="${n.title}"/></a>
          </td>
          <td>${n.createdDate}</td>
          <td>${n.viewCount}</td>
          <td class="actions">
            <a class="btn btn-sm btn-line" href="${ctx}/admin/notices/${n.id}/edit">수정</a>
            <%-- 삭제는 POST + CSRF 토큰. data-confirm 은 admin.js 가 확인 창을 띄우는 데 써요 --%>
            <form action="${ctx}/admin/notices/${n.id}/delete" method="post" data-confirm="이 공지를 삭제할까요?">
              <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
              <button type="submit" class="btn btn-sm btn-danger">삭제</button>
            </form>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty result.items}"><tr><td colspan="5" class="empty">공지사항이 없어요.</td></tr></c:if>
    </tbody>
  </table>

  <nav class="pagination" aria-label="페이지">
    <c:forEach var="p" begin="${result.startPage}" end="${result.endPage}">
      <c:url var="pageUrl" value="/admin/notices"><c:param name="page" value="${p}"/><c:if test="${not empty keyword}"><c:param name="keyword" value="${keyword}"/></c:if></c:url>
      <a href="${pageUrl}" class="${p == result.page ? 'on' : ''}">${p}</a>
    </c:forEach>
  </nav>
</section>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
