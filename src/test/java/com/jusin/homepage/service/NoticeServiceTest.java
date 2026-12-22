package com.jusin.homepage.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.jusin.homepage.common.NotFoundException;
import com.jusin.homepage.domain.Notice;
import com.jusin.homepage.dto.NoticeForm;
import com.jusin.homepage.dto.PageResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/**
 * 통합 테스트: Service → Mapper → H2 DB 까지 실제로 거쳐요.
 * @Transactional : 테스트가 끝나면 DB 변경을 되돌려서 다른 테스트에 영향을 주지 않아요.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class NoticeServiceTest {

    @Autowired
    NoticeService noticeService;

    @Test
    void 글을_등록하면_목록_맨_위_근처에_보이고_검색된다() {
        NoticeForm form = new NoticeForm();
        form.setTitle("  설 연휴 안내  ");
        form.setContent("내용");
        Long id = noticeService.create(form);

        Notice saved = noticeService.findById(id);
        assertThat(saved.getTitle()).isEqualTo("설 연휴 안내");     // 앞뒤 공백 제거

        PageResult<Notice> result = noticeService.findPage(1, "설 연휴");
        assertThat(result.getTotalCount()).isEqualTo(1);
        assertThat(result.getItems()).extracting(Notice::getId).containsExactly(id);
    }

    @Test
    void 범위를_벗어난_페이지는_가까운_페이지로_맞춘다() {
        PageResult<Notice> result = noticeService.findPage(999, null);
        assertThat(result.getPage()).isEqualTo(result.getTotalPages());
        assertThat(noticeService.findPage(-3, null).getPage()).isEqualTo(1);
    }

    @Test
    void 글을_읽으면_조회수가_오른다() {
        Long id = noticeService.findLatest(1).get(0).getId();
        int before = noticeService.findById(id).getViewCount();
        noticeService.read(id);
        assertThat(noticeService.findById(id).getViewCount()).isEqualTo(before + 1);
    }

    @Test
    void 없는_글은_NotFoundException() {
        assertThatThrownBy(() -> noticeService.findById(99999L)).isInstanceOf(NotFoundException.class);
    }
}
