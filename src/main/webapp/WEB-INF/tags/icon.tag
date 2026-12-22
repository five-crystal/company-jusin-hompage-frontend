<%--
  ============================================================
   커스텀 태그 파일 예시:  <ui:icon name="iso"/>
   JSP 에서 자주 쓰는 SVG 아이콘을 태그 하나로 쓸 수 있게 만들었어요.
   (WEB-INF/tags 폴더의 .tag 파일은 taglibs.jspf 의 prefix="ui" 로 불러 써요)
   아이콘 색은 글자색(currentColor)을 따라가요.
  ============================================================
--%>
<%@ tag pageEncoding="UTF-8" body-content="empty" %>
<%@ attribute name="name" required="true" %>
<%@ attribute name="size" required="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="s" value="${empty size ? 24 : size}"/>
<svg class="icon icon-${name}" width="${s}" height="${s}" viewBox="0 0 24 24" fill="none" stroke="currentColor"
     stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true" focusable="false">
<c:choose>
  <%-- 강점: 연구개발 --%>
  <c:when test="${name == 'rnd'}"><path d="M9 3h6"/><path d="M10 3v6l-5 9a2 2 0 0 0 1.8 3h10.4a2 2 0 0 0 1.8-3l-5-9V3"/><path d="M7.5 14h9"/></c:when>
  <%-- 강점: 자체 생산 --%>
  <c:when test="${name == 'production'}"><circle cx="12" cy="12" r="3"/><path d="M12 2v3M12 19v3M4.9 4.9l2.1 2.1M17 17l2.1 2.1M2 12h3M19 12h3M4.9 19.1 7 17M17 7l2.1-2.1"/></c:when>
  <%-- 강점: 품질 검사 --%>
  <c:when test="${name == 'inspection'}"><circle cx="10.5" cy="10.5" r="6.5"/><path d="m21 21-5.5-5.5"/><path d="m7.8 10.6 2 2 3.6-3.8"/></c:when>
  <%-- 강점: 포장·출하 --%>
  <c:when test="${name == 'shipping'}"><path d="M3 7.5 12 3l9 4.5v9L12 21l-9-4.5z"/><path d="m3 7.5 9 4.5 9-4.5M12 12v9"/></c:when>
  <%-- 인증 --%>
  <c:when test="${name == 'iso'}"><circle cx="12" cy="9" r="6"/><path d="m9.5 9 1.8 1.8L15 7.2"/><path d="M8.5 14 7 21l5-2.5 5 2.5-1.5-7"/></c:when>
  <c:when test="${name == 'patent'}"><path d="M6 2h9l4 4v16H6z"/><path d="M15 2v4h4M9 11h7M9 15h7M9 19h4"/></c:when>
  <c:when test="${name == 'trademark'}"><circle cx="12" cy="12" r="9"/><path d="M7 9h5M9.5 9v7M13.5 16V9l2 3.5L17.5 9v7"/></c:when>
  <c:when test="${name == 'partner'}"><path d="m11 17 2 2a1.4 1.4 0 0 0 2-2"/><path d="m14 14 2.5 2.5a1.4 1.4 0 0 0 2-2L15 11"/><path d="m2 12 5-5 4 1 2-1 4 4 5-1"/><path d="M7 7 2 12l6 6 2-2"/></c:when>
  <c:when test="${name == 'lab'}"><path d="M4 21h16"/><path d="M6 21V9l6-5 6 5v12"/><path d="M10 21v-6h4v6"/><path d="M10 11h4"/></c:when>
  <%-- 연락처 --%>
  <c:when test="${name == 'phone'}"><path d="M22 16.9v3a2 2 0 0 1-2.2 2 19.8 19.8 0 0 1-8.6-3.1 19.5 19.5 0 0 1-6-6A19.8 19.8 0 0 1 2.1 4.2 2 2 0 0 1 4.1 2h3a2 2 0 0 1 2 1.7c.1.9.4 1.8.7 2.7a2 2 0 0 1-.5 2.1L8 9.8a16 16 0 0 0 6 6l1.3-1.3a2 2 0 0 1 2.1-.4c.9.3 1.8.6 2.7.7a2 2 0 0 1 1.7 2z"/></c:when>
  <c:when test="${name == 'fax'}"><path d="M6 9V3h12v6"/><rect x="3" y="9" width="18" height="9" rx="2"/><path d="M6 14h12v7H6z"/></c:when>
  <c:when test="${name == 'mail'}"><rect x="3" y="5" width="18" height="14" rx="2"/><path d="m3 7 9 6 9-6"/></c:when>
  <c:when test="${name == 'pin'}"><path d="M12 21s-7-6.2-7-12a7 7 0 0 1 14 0c0 5.8-7 12-7 12z"/><circle cx="12" cy="9" r="2.5"/></c:when>
  <%-- 기타 --%>
  <c:when test="${name == 'plus'}"><path d="M12 5v14M5 12h14"/></c:when>
  <c:when test="${name == 'arrow'}"><path d="M5 12h14M13 6l6 6-6 6"/></c:when>
  <c:when test="${name == 'search'}"><circle cx="11" cy="11" r="7"/><path d="m20 20-3.5-3.5"/></c:when>
  <c:otherwise><circle cx="12" cy="12" r="9"/></c:otherwise>
</c:choose>
</svg>
