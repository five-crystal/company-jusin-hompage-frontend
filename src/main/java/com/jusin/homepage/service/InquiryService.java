package com.jusin.homepage.service;

import com.jusin.homepage.domain.Inquiry;
import com.jusin.homepage.domain.InquiryRequest;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * 문의 접수. 지금은 메모리에만 저장해서 서버를 다시 켜면 사라져요.
 * 실제 운영 전에는 DB 저장이나 이메일 발송으로 바꿔야 합니다.
 */
@Service
public class InquiryService {

    private static final Logger log = LoggerFactory.getLogger(InquiryService.class);

    private final List<Inquiry> inquiries = new CopyOnWriteArrayList<>();
    private final AtomicLong sequence = new AtomicLong();

    public Inquiry submit(InquiryRequest request) {
        Inquiry inquiry = new Inquiry(sequence.incrementAndGet(), request.name().trim(),
                blankToNull(request.company()), request.email().trim(), blankToNull(request.phone()),
                request.message().trim(), LocalDateTime.now());
        inquiries.add(inquiry);
        log.info("새 문의 접수 #{} ({})", inquiry.id(), inquiry.name());
        return inquiry;
    }

    public List<Inquiry> findAll() {
        return List.copyOf(inquiries);
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
