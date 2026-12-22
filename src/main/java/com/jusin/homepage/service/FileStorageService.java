package com.jusin.homepage.service;

import com.jusin.homepage.config.AppProperties;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 * 업로드한 사진 파일을 저장하고 지우는 일만 맡아요.
 *
 * <p>보안을 위해 지키는 규칙</p>
 * <ol>
 *   <li>파일 이름은 사용자가 보낸 이름을 쓰지 않고 무작위(UUID)로 새로 지어요.
 *       (../../ 같은 이름으로 다른 폴더에 파일을 쓰는 공격을 막아요)</li>
 *   <li>확장자가 아니라 <b>파일 앞부분의 바이트(매직 넘버)</b>로 진짜 JPG/PNG/WEBP 인지 확인해요.
 *       확장자나 Content-Type 은 쉽게 속일 수 있기 때문이에요.</li>
 *   <li>지울 때는 업로드 폴더 안의 파일만 지워요.</li>
 * </ol>
 */
@Service
public class FileStorageService {

    private static final Logger log = LoggerFactory.getLogger(FileStorageService.class);

    /** 브라우저에서 업로드 사진을 부를 때 쓰는 주소 앞부분 (WebMvcConfig 와 맞춰야 해요) */
    public static final String URL_PREFIX = "/uploads/";

    private final Path uploadDir;

    public FileStorageService(AppProperties props) throws IOException {
        this.uploadDir = Path.of(props.getUploadDir()).toAbsolutePath().normalize();
        Files.createDirectories(uploadDir);   // 폴더가 없으면 만들어요
    }

    /**
     * 사진을 저장하고 브라우저용 주소를 돌려줘요.
     *
     * @return 예) /uploads/3f2a….jpg
     * @throws IllegalArgumentException 사진 파일이 아니거나 비어 있을 때
     */
    public String storeImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("파일이 비어 있어요.");
        }
        String extension;
        try (InputStream in = file.getInputStream()) {
            extension = detectImageExtension(in.readNBytes(12));
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽지 못했어요.", e);
        }
        if (extension == null) {
            throw new IllegalArgumentException("JPG, PNG, WEBP 사진만 올릴 수 있어요.");
        }

        String fileName = UUID.randomUUID() + "." + extension;
        Path target = uploadDir.resolve(fileName);
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("파일을 저장하지 못했어요.", e);
        }
        log.info("사진 저장: {} ({} bytes)", target, file.getSize());
        return URL_PREFIX + fileName;
    }

    /**
     * 업로드 폴더에 있는 사진을 지워요. 기본 사진(/images/...)이나 이상한 경로는 무시해요.
     */
    public void deleteIfUploaded(String webPath) {
        if (webPath == null || !webPath.startsWith(URL_PREFIX)) {
            return;
        }
        Path target = uploadDir.resolve(webPath.substring(URL_PREFIX.length())).normalize();
        if (!target.startsWith(uploadDir)) {     // 업로드 폴더 밖이면 지우지 않아요
            return;
        }
        try {
            Files.deleteIfExists(target);
        } catch (IOException e) {
            log.warn("이전 사진을 지우지 못했어요: {}", target, e);
        }
    }

    /**
     * 파일의 첫 몇 바이트(매직 넘버)로 이미지 종류를 알아내요.
     * <pre>
     * JPG : FF D8 FF
     * PNG : 89 50 4E 47  (뒤의 세 글자가 "PNG")
     * WEBP: "RIFF" + 4바이트 + "WEBP"
     * </pre>
     *
     * @return jpg / png / webp, 사진이 아니면 null
     */
    static String detectImageExtension(byte[] head) {
        if (head.length >= 3 && (head[0] & 0xFF) == 0xFF && (head[1] & 0xFF) == 0xD8 && (head[2] & 0xFF) == 0xFF) {
            return "jpg";
        }
        if (head.length >= 4 && (head[0] & 0xFF) == 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') {
            return "png";
        }
        if (head.length >= 12
                && new String(Arrays.copyOfRange(head, 0, 4), StandardCharsets.US_ASCII).equals("RIFF")
                && new String(Arrays.copyOfRange(head, 8, 12), StandardCharsets.US_ASCII).equals("WEBP")) {
            return "webp";
        }
        return null;
    }
}
