package com.jusin.homepage.common;

/**
 * 찾는 데이터가 없을 때 Service 가 던지는 예외.
 * 예) /notice/9999 처럼 없는 글 번호로 들어왔을 때
 * → GlobalExceptionHandler 가 받아서 404 화면(또는 404 JSON)으로 바꿔 줘요.
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
