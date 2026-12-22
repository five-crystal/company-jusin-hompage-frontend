/**
 * <h2>Repository(DAO) 계층 — MyBatis Mapper</h2>
 *
 * <p>DB 와 직접 이야기하는 계층이에요. MVC 에서 Model 데이터를 꺼내 오고 저장하는 역할입니다.</p>
 *
 * <ul>
 *   <li>여기 있는 것은 <b>인터페이스</b>뿐이에요. 구현 코드는 없어요.</li>
 *   <li>실제 SQL 은 {@code src/main/resources/mapper/*.xml} 에 있고,
 *       XML 의 {@code namespace} 와 메서드 이름(= SQL 의 {@code id})이 같으면
 *       MyBatis 가 실행 시점에 구현체를 자동으로 만들어 줘요.</li>
 *   <li>{@code @Mapper} 가 붙은 인터페이스는 스프링 빈으로 등록되어 Service 에서 주입받아 써요.</li>
 * </ul>
 *
 * <p>흐름: Controller → Service → <b>Mapper</b> → DB</p>
 */
package com.jusin.homepage.mapper;
