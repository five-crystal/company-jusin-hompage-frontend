<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 404 안내   ← GlobalExceptionHandler.notFound()
  예외 처리 화면에는 GlobalModelAdvice 값(company, img)이 없어서 헤더 없이 단순하게 만들었어요.
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>페이지를 찾을 수 없어요</title>
  <link rel="stylesheet" href="${ctx}/css/common.css">
</head>
<body class="error-page">
  <main class="error-box">
    <img src="${ctx}/images/brand/logo-black.png" alt="주신기업사" class="error-logo">
    <p class="error-code">404</p>
    <h1><c:out value="${empty message ? '페이지를 찾을 수 없어요.' : message}"/></h1>
    <p>주소가 바뀌었거나 삭제된 내용일 수 있어요.</p>
    <a class="btn btn-navy" href="${ctx}/">홈으로</a>
  </main>
</body>
</html>
