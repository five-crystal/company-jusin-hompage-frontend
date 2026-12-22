<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 사진 관리   ← AdminImageController.images()

  이 JSP 는 "틀"만 그려요. 실제 화면은 React 가 그려요.
   1) <div id="admin-images-root"> : React 가 화면을 그려 넣을 자리
   2) data-ctx                      : React 가 API 주소 앞에 붙일 경로
   3) admin-images.js               : Vite 로 빌드한 React 앱 (frontend/ 폴더 → static/admin-app/)
  CSRF 토큰은 layout-top.jspf 의 <meta name="_csrf"> 에서 React 가 읽어 가요.
--%>
<c:set var="adminTitle" value="사진 관리"/>
<c:set var="adminExtraCss" value="/admin-app/admin-images.css"/>
<%@ include file="/WEB-INF/views/admin/layout-top.jspf" %>

<div id="admin-images-root" data-ctx="${ctx}">
  <%-- React 가 실행되면 이 내용은 사라져요. 빌드 전이면 안내 문구가 그대로 보여요. --%>
  <p class="panel">사진 관리 화면을 불러오는 중이에요…
    <br><small>계속 이 문구만 보이면 <code>frontend</code> 폴더에서 <code>npm run build</code> 를 실행했는지 확인해 주세요.</small></p>
</div>
<script type="module" src="${ctx}/admin-app/admin-images.js"></script>

<%@ include file="/WEB-INF/views/admin/layout-bottom.jspf" %>
