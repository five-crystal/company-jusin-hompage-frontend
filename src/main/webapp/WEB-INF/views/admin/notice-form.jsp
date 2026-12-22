<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 공지 작성·수정 (한 화면을 같이 써요)   ← AdminNoticeController.createForm() / editForm()
  Model: noticeForm, noticeId (수정일 때만 있음)
  noticeId 가 있으면 POST /admin/notices/{id} (수정), 없으면 POST /admin/notices (등록)
--%>
<c:set var="isEdit" value="${not empty noticeId}"/>
<c:set var="adminTitle" value="${isEdit ? '공지 수정' : '새 공지 쓰기'}"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<c:set var="formAction" value="${isEdit ? ctx += '/admin/notices/' += noticeId : ctx += '/admin/notices'}"/>

<section class="panel">
  <form:form modelAttribute="noticeForm" action="${formAction}" method="post" cssClass="admin-form">
    <label for="title">제목</label>
    <form:input path="title" id="title" maxlength="200" cssErrorClass="is-error"/>
    <form:errors path="title" cssClass="field-error" element="p"/>

    <label for="content">내용</label>
    <form:textarea path="content" id="content" rows="14" cssErrorClass="is-error"/>
    <form:errors path="content" cssClass="field-error" element="p"/>

    <label class="check"><form:checkbox path="pinned"/> 목록 맨 위에 고정</label>

    <div class="btn-row">
      <button type="submit" class="btn btn-navy">${isEdit ? '수정하기' : '등록하기'}</button>
      <a class="btn btn-line" href="${ctx}/admin/notices">취소</a>
      <c:if test="${isEdit}">
        <a class="btn btn-line" href="${ctx}/notice/${noticeId}" target="_blank" rel="noopener">홈페이지에서 보기 ↗</a>
      </c:if>
    </div>
  </form:form>
</section>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
