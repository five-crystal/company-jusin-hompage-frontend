<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 대시보드   ← AdminDashboardController.dashboard()
  Model: inquiries(최근 5건), noticeCount, slotCount, customizedCount, unreadCount
--%>
<c:set var="adminTitle" value="대시보드"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<ul class="stat-cards">
  <li><a href="${ctx}/admin/inquiries"><span>안 읽은 문의</span><strong>${unreadCount}</strong></a></li>
  <li><a href="${ctx}/admin/notices"><span>공지사항</span><strong>${noticeCount}</strong></a></li>
  <li><a href="${ctx}/admin/images"><span>사진 자리</span><strong>${slotCount}</strong></a></li>
  <li><a href="${ctx}/admin/images"><span>바꾼 사진</span><strong>${customizedCount}</strong></a></li>
</ul>

<section class="panel">
  <div class="panel-head">
    <h2>최근 고객문의</h2>
    <a href="${ctx}/admin/inquiries">전체보기</a>
  </div>
  <table class="admin-table">
    <thead><tr><th>상태</th><th>이름</th><th>회사</th><th>접수일</th></tr></thead>
    <tbody>
      <c:forEach var="q" items="${inquiries}">
        <tr class="${q.read ? '' : 'unread'}">
          <td><span class="badge ${q.read ? 'badge-gray' : 'badge-cyan'}">${q.read ? '읽음' : '새 문의'}</span></td>
          <td><a href="${ctx}/admin/inquiries/${q.id}"><c:out value="${q.name}"/></a></td>
          <td><c:out value="${empty q.company ? '-' : q.company}"/></td>
          <td>${q.createdText}</td>
        </tr>
      </c:forEach>
      <c:if test="${empty inquiries}"><tr><td colspan="4" class="empty">아직 들어온 문의가 없어요.</td></tr></c:if>
    </tbody>
  </table>
</section>

<section class="panel guide">
  <h2>사진은 이렇게 바꿔요</h2>
  <ol>
    <li>왼쪽 메뉴의 <b>사진 관리</b>를 눌러요.</li>
    <li>바꿀 사진 카드를 찾아, 새 사진을 끌어다 놓거나 <b>파일 선택</b>을 눌러요.</li>
    <li>미리보기를 확인하고 <b>저장</b>을 누르면 홈페이지에 바로 반영돼요.</li>
    <li>마음에 들지 않으면 <b>기본 사진으로</b> 버튼으로 되돌릴 수 있어요.</li>
  </ol>
</section>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
