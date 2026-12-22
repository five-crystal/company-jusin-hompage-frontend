package com.jusin.homepage.dto;

import java.util.List;

/**
 * 게시판 목록 한 페이지와 페이지 번호 정보.
 *
 * <pre>
 *  예) 전체 23개, 한 페이지 10개, 현재 2페이지
 *      → items = 11~20번째 글, totalPages = 3
 *      → 아래 번호 줄: [1] [2] [3]  (한 줄에 최대 5개 번호)
 * </pre>
 *
 * @param <T> 목록에 담기는 데이터 종류 (예: Notice)
 */
public class PageResult<T> {

    /** 아래 번호 줄에 한 번에 보여 줄 번호 개수 */
    private static final int PAGE_BLOCK = 5;

    private final List<T> items;
    private final int page;          // 현재 페이지 (1부터 시작)
    private final int size;          // 한 페이지 개수
    private final int totalCount;    // 전체 개수

    public PageResult(List<T> items, int page, int size, int totalCount) {
        this.items = items;
        this.page = page;
        this.size = size;
        this.totalCount = totalCount;
    }

    public List<T> getItems() {
        return items;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public int getTotalCount() {
        return totalCount;
    }

    /** 전체 페이지 수 (글이 없어도 1페이지) */
    public int getTotalPages() {
        return Math.max(1, (int) Math.ceil((double) totalCount / size));
    }

    /** 번호 줄의 첫 번호. 예) 7페이지면 6 */
    public int getStartPage() {
        return ((page - 1) / PAGE_BLOCK) * PAGE_BLOCK + 1;
    }

    /** 번호 줄의 마지막 번호. 예) 7페이지, 전체 8페이지면 8 */
    public int getEndPage() {
        return Math.min(getStartPage() + PAGE_BLOCK - 1, getTotalPages());
    }

    public boolean isHasPrev() {
        return getStartPage() > 1;
    }

    public boolean isHasNext() {
        return getEndPage() < getTotalPages();
    }

    /** 목록에 보여 줄 "글 번호" (최신 글이 가장 큰 번호). JSP 에서 index 와 함께 써요. */
    public int getStartNumber() {
        return totalCount - (page - 1) * size;
    }
}
