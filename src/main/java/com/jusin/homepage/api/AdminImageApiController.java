package com.jusin.homepage.api;

import com.jusin.homepage.domain.ImageSlot;
import com.jusin.homepage.dto.AltTextRequest;
import com.jusin.homepage.service.ImageSlotService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * [Controller - REST API] 관리자 사진 관리 React 화면이 부르는 API.
 *
 * <p>@RestController = @Controller + @ResponseBody.
 * JSP 이름 대신 <b>객체를 돌려주면 JSON 으로 바뀌어</b> 응답돼요.</p>
 *
 * <pre>
 *  GET  /admin/api/images              슬롯 목록           → [ {slotKey, label, url, ...}, ... ]
 *  POST /admin/api/images/{key}        사진 교체 (multipart, 필드 이름 "file")
 *  POST /admin/api/images/{key}/reset  기본 사진으로 되돌리기
 *  PUT  /admin/api/images/{key}/alt    대체 텍스트 수정   ← { "altText": "..." }
 * </pre>
 * 로그인한 관리자만 부를 수 있어요 (SecurityConfig 의 /admin/** 규칙).
 */
@RestController
@RequestMapping("/admin/api/images")
public class AdminImageApiController {

    private final ImageSlotService imageSlotService;   // JSP 화면과 똑같은 Service 를 재사용해요

    public AdminImageApiController(ImageSlotService imageSlotService) {
        this.imageSlotService = imageSlotService;
    }

    @GetMapping
    public List<ImageSlot> list() {
        return imageSlotService.findAll();
    }

    @PostMapping("/{slotKey}")
    public ImageSlot upload(@PathVariable String slotKey, @RequestParam("file") MultipartFile file) {
        return imageSlotService.replaceImage(slotKey, file);
    }

    @PostMapping("/{slotKey}/reset")
    public ImageSlot reset(@PathVariable String slotKey) {
        return imageSlotService.resetToDefault(slotKey);
    }

    @PutMapping("/{slotKey}/alt")
    public ImageSlot updateAlt(@PathVariable String slotKey, @Valid @RequestBody AltTextRequest request) {
        return imageSlotService.updateAltText(slotKey, request.altText());
    }
}
