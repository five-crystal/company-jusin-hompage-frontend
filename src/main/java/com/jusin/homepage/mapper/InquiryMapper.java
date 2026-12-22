package com.jusin.homepage.mapper;

import com.jusin.homepage.domain.Inquiry;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

/**
 * 고객 문의(inquiry) 테이블 접근.
 * SQL: resources/mapper/InquiryMapper.xml
 */
@Mapper
public interface InquiryMapper {

    int insert(Inquiry inquiry);

    List<Inquiry> findAll();

    Inquiry findById(Long id);

    int markAsRead(Long id);

    int delete(Long id);

    /** 아직 읽지 않은 문의 개수 (관리자 첫 화면용) */
    int countUnread();
}
