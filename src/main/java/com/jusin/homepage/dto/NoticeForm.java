package com.jusin.homepage.dto;

import com.jusin.homepage.domain.Notice;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 관리자 공지사항 작성·수정 폼 (화면 → 서버).
 */
public class NoticeForm {

    @NotBlank(message = "제목을 입력해 주세요.")
    @Size(max = 200, message = "제목은 200자 이내로 입력해 주세요.")
    private String title;

    @NotBlank(message = "내용을 입력해 주세요.")
    @Size(max = 10000, message = "내용은 10000자 이내로 입력해 주세요.")
    private String content;

    /** 목록 맨 위에 고정할지 */
    private boolean pinned;

    /** 수정 화면을 열 때: DB 에서 꺼낸 공지로 폼을 채워요. */
    public static NoticeForm from(Notice notice) {
        NoticeForm form = new NoticeForm();
        form.setTitle(notice.getTitle());
        form.setContent(notice.getContent());
        form.setPinned(notice.isPinned());
        return form;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }
}
