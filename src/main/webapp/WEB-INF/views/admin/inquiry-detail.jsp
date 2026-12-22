<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 문의 상세   ← AdminInquiryController.detail(id)
  Model: inquiry
--%>
<c:set var="adminTitle" value="문의 상세"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<section class="panel">
  <dl class="detail-list">
    <dt>이름</dt><dd><c:out value="${inquiry.name}"/></dd>
    <dt>회사</dt><dd><c:out value="${empty inquiry.company ? '-' : inquiry.company}"/></dd>
    <dt>이메일</dt><dd><a href="mailto:${fn:escapeXml(inquiry.email)}"><c:out value="${inquiry.email}"/></a></dd>
    <dt>연락처</dt><dd><c:out value="${empty inquiry.phone ? '-' : inquiry.phone}"/></dd>
    <dt>접수일</dt><dd>${inquiry.createdText}</dd>
  </dl>
  <div class="message-box"><c:out value="${inquiry.message}"/></div>

  <div class="btn-row">
    <a class="btn btn-line" href="${ctx}/admin/inquiries">목록</a>
    <form action="${ctx}/admin/inquiries/${inquiry.id}/delete" method="post" data-confirm="이 문의를 삭제할까요?">
      <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
      <button type="submit" class="btn btn-danger">삭제</button>
    </form>
  </div>
</section>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
