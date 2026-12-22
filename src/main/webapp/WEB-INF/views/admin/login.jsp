<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/layout/taglibs.jspf" %>
<%--
  [View] 관리자 로그인   ← AdminAuthController.loginForm()
  이 폼은 POST /admin/login 으로 보내지고, 스프링 시큐리티가 아이디(username)·비밀번호(password)를 확인해요.
  실패하면 /admin/login?error, 로그아웃하면 /admin/login?logout 으로 돌아와요 → param.error / param.logout
--%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="robots" content="noindex">
  <title>관리자 로그인 | 주신기업사</title>
  <link rel="stylesheet" href="${ctx}/css/admin.css">
</head>
<body class="admin-login">
  <main class="login-box">
    <img src="${ctx}/images/brand/logo-black.png" alt="주신기업사" class="login-logo">
    <h1>관리자 로그인</h1>

    <c:if test="${param.error != null}"><p class="alert alert-error" role="alert">아이디 또는 비밀번호가 맞지 않아요.</p></c:if>
    <c:if test="${param.logout != null}"><p class="alert alert-success" role="status">로그아웃했어요.</p></c:if>

    <form action="${ctx}/admin/login" method="post">
      <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
      <label for="username">아이디</label>
      <input type="text" id="username" name="username" autocomplete="username" required autofocus>
      <label for="password">비밀번호</label>
      <input type="password" id="password" name="password" autocomplete="current-password" required>
      <button type="submit" class="btn btn-navy btn-block">로그인</button>
    </form>
    <a class="login-home" href="${ctx}/">← 홈페이지로</a>
  </main>
</body>
</html>
