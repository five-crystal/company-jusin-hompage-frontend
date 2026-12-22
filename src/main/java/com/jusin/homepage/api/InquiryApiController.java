package com.jusin.homepage.api;

import com.jusin.homepage.domain.Inquiry;
import com.jusin.homepage.domain.InquiryRequest;
import com.jusin.homepage.service.InquiryService;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryApiController {

    private final InquiryService inquiryService;

    public InquiryApiController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> submit(@Valid @RequestBody InquiryRequest request) {
        Inquiry saved = inquiryService.submit(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", saved.id(), "message", "문의가 접수되었어요. 빠르게 연락드릴게요."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> invalid(MethodArgumentNotValidException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(err -> errors.putIfAbsent(err.getField(), err.getDefaultMessage()));
        return ResponseEntity.badRequest().body(Map.of("message", "입력한 내용을 확인해 주세요.", "errors", errors));
    }
}
