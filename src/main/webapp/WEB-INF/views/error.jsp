<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 그 밖의 오류 화면.
  스프링 부트는 처리되지 않은 오류가 나면 "error" 라는 이름의 View 를 찾아요 → 이 파일.
  Model: status(상태 코드), error(오류 이름), path(요청 주소)
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>오류가 발생했어요</title>
  <link rel="stylesheet" href="${ctx}/css/common.css">
</head>
<body class="error-page">
  <main class="error-box">
    <img src="${ctx}/images/brand/logo-black.png" alt="주신기업사" class="error-logo">
    <p class="error-code"><c:out value="${status}"/></p>
    <h1>
      <c:choose>
        <c:when test="${status == 404}">페이지를 찾을 수 없어요.</c:when>
        <c:when test="${status == 403}">접근 권한이 없어요.</c:when>
        <c:otherwise>잠시 문제가 생겼어요. 잠시 후 다시 시도해 주세요.</c:otherwise>
      </c:choose>
    </h1>
    <a class="btn btn-navy" href="${ctx}/">홈으로</a>
  </main>
</body>
</html>
