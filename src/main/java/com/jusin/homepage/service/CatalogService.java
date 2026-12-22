package com.jusin.homepage.service;

import com.jusin.homepage.domain.Certification;
import com.jusin.homepage.domain.Facility;
import com.jusin.homepage.domain.HistoryItem;
import com.jusin.homepage.domain.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * 홈페이지에 보여줄 제품·설비·인증·연혁 데이터.
 * 지금은 코드에 들어 있고, 나중에 DB로 옮기기 쉽도록 서비스로 분리했어요.
 */
@Service
public class CatalogService {

    private static final String IMG = "/images/";

    private final List<Product> products = List.of(
            new Product("knob-rosegold", "프리미엄 로즈골드 링 노브", "가스레인지 노브",
                    "매트 블랙 바디에 로즈골드 링을 더한 고급형 가스레인지 노브입니다.",
                    List.of("매트 블랙 표면 처리", "로즈골드 메탈 링", "방향 표시 라인"),
                    List.of(IMG + "product-knob-rosegold-01.jpg", IMG + "product-knob-rosegold-02.jpg",
                            IMG + "product-knob-rosegold-03.jpg")),
            new Product("knob-black", "매트 블랙 노브", "가스레인지 노브",
                    "손에 잘 잡히는 손잡이 형태의 매트 블랙 노브입니다.",
                    List.of("미끄럼을 줄인 매트 질감", "실버 포인트 표시선", "견고한 일체형 구조"),
                    List.of(IMG + "product-knob-black-01.jpg")),
            new Product("knob-silver-square", "실버 스퀘어 노브", "가전 노브",
                    "헤어라인 실버 캡을 열융착으로 결합한 사각형 노브입니다.",
                    List.of("헤어라인 실버 캡", "열융착 결합", "대량 생산 대응"),
                    List.of(IMG + "facility-heat-press-03.jpg", IMG + "facility-heat-press-02.jpg")),
            new Product("knob-packaging", "트레이 포장 출하", "포장·출하",
                    "완성된 노브는 전용 트레이에 하나씩 담아 흠집 없이 출하합니다.",
                    List.of("제품별 전용 트레이", "외관 손상 방지", "수량 관리 용이"),
                    List.of(IMG + "product-knob-tray.jpg")));

    private final List<Facility> facilities = List.of(
            new Facility("heat-press", "생산", "열융착기", "HY-2000 온도 제어",
                    "온도를 정밀하게 제어하며 노브 캡을 바디에 열융착합니다.", IMG + "facility-heat-press-01.jpg"),
            new Facility("pneumatic-press", "생산", "공압 프레스", "JNA-63",
                    "카운터와 타이머로 공정을 관리하는 공압 프레스입니다.", IMG + "facility-pneumatic-press.jpg"),
            new Facility("maruyoshi-press", "생산", "압입 프레스", "MARUYOSHI",
                    "부품을 정확한 깊이로 압입하는 프레스입니다.", IMG + "facility-maruyoshi-press.jpg"),
            new Facility("drill-press", "생산", "드릴 프레스", "BIGMASTER 5단",
                    "5단 속도 조절이 되는 탁상 드릴 프레스입니다.", IMG + "facility-drill-press-label.jpg"),
            new Facility("profile-projector", "검사", "투영기", "MITUTOYO PJ-300",
                    "제품 윤곽을 확대 투영해 치수와 형상을 검사합니다.", IMG + "inspection-profile-projector.jpg"),
            new Facility("push-pull-gauge", "검사", "푸시풀 게이지", "IMADA FB (최대 30kg)",
                    "노브의 체결력과 이탈력을 측정합니다.", IMG + "inspection-push-pull-gauge.jpg"),
            new Facility("microscope-dongwon", "검사", "실체 현미경", "DONGWON OSM-1",
                    "표면 흠집과 인쇄 상태를 확대해 검사합니다.", IMG + "inspection-microscope-dongwon.jpg"),
            new Facility("microscope-meiji", "검사", "실체 현미경", "MEIJI TECHNO SKT",
                    "미세한 외관 불량을 찾아내는 검사용 현미경입니다.", IMG + "inspection-microscope-meiji.jpg"));

    private final List<Certification> certifications = List.of(
            new Certification("ISO 9001:2000 품질경영시스템", "VNZ", ""),
            new Certification("린나이코리아 협력업체 등록", "린나이코리아(주)", "2006"),
            new Certification("연구개발전담부서 인정", "한국산업기술진흥협회", "2007"),
            new Certification("특허 등록", "특허청", ""),
            new Certification("상표 등록 (junob)", "특허청", ""),
            new Certification("검사인증(부품·업체) 지정", "", ""));

    private final List<HistoryItem> history = List.of(
            new HistoryItem("1970년대", "가스레인지 노브 생산 시작", "유리아수지(Urea) 노브 생산을 시작했습니다."),
            new HistoryItem("1980년대", "제품군 확대", "그릴 노브 등 다양한 컬러와 형태로 제품군을 넓혔습니다."),
            new HistoryItem("1990년대", "메탈 링 디자인 도입", "골드·실버 링을 더한 고급형 노브를 생산했습니다."),
            new HistoryItem("2000년대", "품질·기술 인증", "ISO 9001 인증, 린나이코리아 협력업체 등록, 연구개발전담부서 인정을 받았습니다."),
            new HistoryItem("2010년대 ~", "프리미엄 노브", "매트 블랙·로즈골드 등 최신 주방 가전 디자인에 맞춘 노브를 생산하고 있습니다."));

    public List<Product> products() {
        return products;
    }

    public Optional<Product> product(String id) {
        return products.stream().filter(p -> p.id().equals(id)).findFirst();
    }

    public List<Facility> facilities() {
        return facilities;
    }

    public List<Certification> certifications() {
        return certifications;
    }

    public List<HistoryItem> history() {
        return history;
    }
}
