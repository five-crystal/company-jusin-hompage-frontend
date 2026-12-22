package com.jusin.homepage.service;

import com.jusin.homepage.common.NotFoundException;
import com.jusin.homepage.domain.Inquiry;
import com.jusin.homepage.dto.InquiryForm;
import com.jusin.homepage.mapper.InquiryMapper;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 고객문의 업무 로직.
 * 실제 운영에서는 접수할 때 담당자에게 이메일을 보내는 기능을 submit() 에 추가하면 돼요.
 */
@Service
@Transactional(readOnly = true)
public class InquiryService {

    private static final Logger log = LoggerFactory.getLogger(InquiryService.class);

    private final InquiryMapper inquiryMapper;

    public InquiryService(InquiryMapper inquiryMapper) {
        this.inquiryMapper = inquiryMapper;
    }

    /** 폼(InquiryForm) → 도메인(Inquiry) 으로 옮겨 담아 저장해요. */
    @Transactional
    public Long submit(InquiryForm form) {
        Inquiry inquiry = new Inquiry();
        inquiry.setName(form.getName().trim());
        inquiry.setCompany(blankToNull(form.getCompany()));
        inquiry.setEmail(form.getEmail().trim());
        inquiry.setPhone(blankToNull(form.getPhone()));
        inquiry.setMessage(form.getMessage().trim());
        inquiryMapper.insert(inquiry);
        log.info("새 문의 접수 #{}", inquiry.getId());
        return inquiry.getId();
    }

    public List<Inquiry> findAll() {
        return inquiryMapper.findAll();
    }

    /** 관리자가 열어 보면 "읽음"으로 바꿔요. */
    @Transactional
    public Inquiry read(Long id) {
        Inquiry inquiry = inquiryMapper.findById(id);
        if (inquiry == null) {
            throw new NotFoundException("요청하신 문의를 찾을 수 없어요.");
        }
        if (!inquiry.isRead()) {
            inquiryMapper.markAsRead(id);
            inquiry.setRead(true);
        }
        return inquiry;
    }

    @Transactional
    public void delete(Long id) {
        inquiryMapper.delete(id);
    }

    public int countUnread() {
        return inquiryMapper.countUnread();
    }

    private static String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
