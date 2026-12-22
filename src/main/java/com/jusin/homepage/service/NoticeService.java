package com.jusin.homepage.service;

import com.jusin.homepage.common.NotFoundException;
import com.jusin.homepage.domain.Notice;
import com.jusin.homepage.dto.NoticeForm;
import com.jusin.homepage.dto.PageResult;
import com.jusin.homepage.mapper.NoticeMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 공지사항 업무 로직 (사용자 조회 + 관리자 등록·수정·삭제).
 */
@Service
@Transactional(readOnly = true)
public class NoticeService {

    /** 한 페이지에 보여 줄 글 수 */
    public static final int PAGE_SIZE = 10;

    private final NoticeMapper noticeMapper;

    public NoticeService(NoticeMapper noticeMapper) {
        this.noticeMapper = noticeMapper;
    }

    /**
     * 목록 한 페이지.
     *
     * @param page    보고 싶은 페이지 (1부터). 범위를 벗어나면 가까운 페이지로 맞춰요.
     * @param keyword 제목 검색어 (없으면 null)
     */
    public PageResult<Notice> findPage(int page, String keyword) {
        String trimmed = (keyword == null || keyword.isBlank()) ? null : keyword.trim();
        int total = noticeMapper.count(trimmed);
        int lastPage = Math.max(1, (int) Math.ceil((double) total / PAGE_SIZE));
        int safePage = Math.min(Math.max(page, 1), lastPage);

        List<Notice> items = noticeMapper.findPage(trimmed, (safePage - 1) * PAGE_SIZE, PAGE_SIZE);
        return new PageResult<>(items, safePage, PAGE_SIZE, total);
    }

    public List<Notice> findLatest(int count) {
        return noticeMapper.findLatest(count);
    }

    /** 관리자용: 조회수를 올리지 않고 가져오기 */
    public Notice findById(Long id) {
        Notice notice = noticeMapper.findById(id);
        if (notice == null) {
            throw new NotFoundException("요청하신 공지사항을 찾을 수 없어요.");
        }
        return notice;
    }

    /** 사용자용: 조회수를 1 올리고 가져오기 (두 작업을 한 트랜잭션으로 묶어요) */
    @Transactional
    public Notice read(Long id) {
        Notice notice = findById(id);
        noticeMapper.increaseViewCount(id);
        notice.setViewCount(notice.getViewCount() + 1);
        return notice;
    }

    /** @return 새 글 번호 */
    @Transactional
    public Long create(NoticeForm form) {
        Notice notice = new Notice();
        notice.setTitle(form.getTitle().trim());
        notice.setContent(form.getContent());
        notice.setPinned(form.isPinned());
        noticeMapper.insert(notice);   // insert 후 notice.id 가 채워져요 (useGeneratedKeys)
        return notice.getId();
    }

    @Transactional
    public void update(Long id, NoticeForm form) {
        Notice notice = findById(id);
        notice.setTitle(form.getTitle().trim());
        notice.setContent(form.getContent());
        notice.setPinned(form.isPinned());
        noticeMapper.update(notice);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        noticeMapper.delete(id);
    }
}
