package com.jusin.homepage.mapper;

import com.jusin.homepage.domain.Notice;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 공지사항(notice) 테이블 접근 — 목록·검색·페이징·등록·수정·삭제(CRUD).
 * SQL: resources/mapper/NoticeMapper.xml
 */
@Mapper
public interface NoticeMapper {

    /**
     * 목록 한 페이지.
     * @param keyword 제목 검색어 (null 이면 전체)
     * @param offset  건너뛸 개수 ((페이지-1) × 페이지크기)
     * @param limit   가져올 개수 (페이지크기)
     */
    List<Notice> findPage(@Param("keyword") String keyword, @Param("offset") int offset, @Param("limit") int limit);

    /** 검색 조건에 맞는 전체 개수 (페이지 번호 계산용) */
    int count(@Param("keyword") String keyword);

    /** 최신 공지 n개 (메인 화면용) */
    List<Notice> findLatest(int limit);

    Notice findById(Long id);

    /** 조회수 +1 */
    int increaseViewCount(Long id);

    /** 등록. 실행 후 notice.id 에 새 번호가 채워져요 (useGeneratedKeys). */
    int insert(Notice notice);

    int update(Notice notice);

    int delete(Long id);
}
