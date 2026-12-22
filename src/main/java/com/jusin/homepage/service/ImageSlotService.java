package com.jusin.homepage.service;

import com.jusin.homepage.common.NotFoundException;
import com.jusin.homepage.domain.ImageSlot;
import com.jusin.homepage.mapper.ImageSlotMapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 사진 슬롯 업무 로직.
 * <ul>
 *   <li>사용자 화면: 슬롯 목록을 Map 으로 만들어 JSP 에 전달 (common.GlobalModelAdvice)</li>
 *   <li>관리자 React: 사진 교체 / 기본 사진으로 되돌리기 / 대체 텍스트 수정 (api.AdminImageApiController)</li>
 * </ul>
 */
@Service
@Transactional(readOnly = true)
public class ImageSlotService {

    private final ImageSlotMapper imageSlotMapper;
    private final FileStorageService fileStorageService;

    // 생성자 주입: 스프링이 필요한 객체(Mapper, 다른 Service)를 만들어서 넣어 줘요.
    public ImageSlotService(ImageSlotMapper imageSlotMapper, FileStorageService fileStorageService) {
        this.imageSlotMapper = imageSlotMapper;
        this.fileStorageService = fileStorageService;
    }

    public List<ImageSlot> findAll() {
        return imageSlotMapper.findAll();
    }

    /** 슬롯 이름 → 슬롯. JSP 에서 ${img['main-hero-pc'].url} 처럼 이름으로 꺼내 쓰기 위한 형태예요. */
    public Map<String, ImageSlot> findAllAsMap() {
        Map<String, ImageSlot> map = new LinkedHashMap<>();
        for (ImageSlot slot : imageSlotMapper.findAll()) {
            map.put(slot.getSlotKey(), slot);
        }
        return map;
    }

    public ImageSlot findByKey(String slotKey) {
        ImageSlot slot = imageSlotMapper.findByKey(slotKey);
        if (slot == null) {
            throw new NotFoundException("사진 자리를 찾을 수 없어요: " + slotKey);
        }
        return slot;
    }

    /**
     * 새 사진으로 교체해요.
     * 순서: 슬롯 확인 → 새 파일 저장 → DB 경로 변경 → 예전에 올린 파일 삭제
     */
    @Transactional
    public ImageSlot replaceImage(String slotKey, MultipartFile file) {
        ImageSlot slot = findByKey(slotKey);
        String oldPath = slot.getUploadPath();

        String newPath = fileStorageService.storeImage(file);
        imageSlotMapper.updateUploadPath(slotKey, newPath);
        fileStorageService.deleteIfUploaded(oldPath);

        return findByKey(slotKey);
    }

    /** 기본 사진으로 되돌려요. (올렸던 파일은 지워요) */
    @Transactional
    public ImageSlot resetToDefault(String slotKey) {
        ImageSlot slot = findByKey(slotKey);
        imageSlotMapper.updateUploadPath(slotKey, null);
        fileStorageService.deleteIfUploaded(slot.getUploadPath());
        return findByKey(slotKey);
    }

    @Transactional
    public ImageSlot updateAltText(String slotKey, String altText) {
        findByKey(slotKey);   // 없는 슬롯이면 여기서 NotFoundException
        imageSlotMapper.updateAltText(slotKey, altText.trim());
        return findByKey(slotKey);
    }
}
