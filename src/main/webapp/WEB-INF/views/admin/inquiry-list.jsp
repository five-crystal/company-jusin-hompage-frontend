<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 문의 목록   ← AdminInquiryController.list()
  Model: inquiries
--%>
<c:set var="adminTitle" value="고객문의"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<section class="panel">
  <table class="admin-table">
    <thead><tr><th>상태</th><th>이름</th><th>회사</th><th>이메일</th><th>접수일</th></tr></thead>
    <tbody>
      <c:forEach var="q" items="${inquiries}">
        <tr class="${q.read ? '' : 'unread'}">
          <td><span class="badge ${q.read ? 'badge-gray' : 'badge-cyan'}">${q.read ? '읽음' : '새 문의'}</span></td>
          <td><a href="${ctx}/admin/inquiries/${q.id}"><c:out value="${q.name}"/></a></td>
          <td><c:out value="${empty q.company ? '-' : q.company}"/></td>
          <td><c:out value="${q.email}"/></td>
          <td>${q.createdText}</td>
        </tr>
      </c:forEach>
      <c:if test="${empty inquiries}"><tr><td colspan="5" class="empty">아직 들어온 문의가 없어요.</td></tr></c:if>
    </tbody>
  </table>
</section>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
