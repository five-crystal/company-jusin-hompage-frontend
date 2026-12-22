/**
 * <h2>Service 계층 — 업무 로직</h2>
 *
 * <p>Controller 와 Mapper 사이에서 "실제 일"을 하는 곳이에요.</p>
 * <ul>
 *   <li>Controller 는 요청을 받고 화면을 고르는 일만 하고,</li>
 *   <li>Service 는 규칙을 지키며 일을 처리하고 (예: 조회수 올리고 글 가져오기, 파일 검사 후 저장),</li>
 *   <li>Mapper 는 SQL 만 실행해요.</li>
 * </ul>
 * <p>이렇게 나누면 같은 Service 를 JSP Controller 와 REST API Controller 가 함께 쓸 수 있어요.
 * (예: ImageSlotService 는 사용자 화면과 관리자 React API 가 같이 써요)</p>
 *
 * <p>{@code @Transactional} : 메서드 안의 DB 작업을 하나로 묶어서, 중간에 실패하면 모두 되돌려요.</p>
 */
package com.jusin.homepage.service;
