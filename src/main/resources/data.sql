-- ============================================================
--  기본 데이터 (서버가 켜질 때마다 실행돼요)
--  (줄바꿈은 H2·MySQL 모두 같게 동작하도록 CHAR(10) 으로 넣었어요)
--  WHERE NOT EXISTS 조건으로 "아직 없을 때만" 넣기 때문에
--  관리자가 바꾼 내용은 덮어쓰지 않아요.
-- ============================================================

-- ------------------------------------------------------------
--  사진 슬롯: 슬롯마다 "그 키가 없을 때만" 추가
--  (나중에 새 슬롯을 여기 추가하면 기존 DB 에도 자동으로 들어가요)
-- ------------------------------------------------------------
INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-hero-pc', 'MAIN', '메인 큰 사진 (PC)', '첫 화면 전체를 채우는 사진. 왼쪽에 문구가 올라가므로 왼쪽이 어두운 사진이 좋아요.', '2560×1440 (16:9)', '/images/main/hero-pc.jpg', '어두운 바닥 위에 놓인 실버 스퀘어 노브 세 개', 10
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-hero-pc');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-hero-mobile', 'MAIN', '메인 큰 사진 (모바일)', '휴대폰에서 보이는 세로 사진. 위쪽 절반에 문구가 올라가요.', '1080×1920 (9:16)', '/images/main/hero-mobile.jpg', '어두운 바닥 위에 놓인 실버 스퀘어 노브', 20
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-hero-mobile');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-history', 'MAIN', '메인 연혁 큰 사진', '메인의 HISTORY 영역 왼쪽 큰 사진', '1600×1200 (4:3)', '/images/company/history-wall.jpg', '1970년대부터 생산한 노브 견본을 연대별로 모은 전시판', 30
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-history');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-history-card1', 'MAIN', '메인 연혁 카드 사진 1', 'HISTORY 영역 오른쪽 첫 번째 카드', '800×600 (4:3)', '/images/company/certificates.jpg', '회사가 받은 인증서와 등록증 액자', 40
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-history-card1');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-history-card2', 'MAIN', '메인 연혁 카드 사진 2', 'HISTORY 영역 오른쪽 두 번째 카드', '800×600 (4:3)', '/images/facility/heat-press.jpg', '열융착기 옆에 줄지어 놓인 실버 노브', 50
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-history-card2');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'main-notice', 'MAIN', '메인 공지사항 옆 사진', 'NOTICE 영역 오른쪽 사진', '800×600 (4:3)', '/images/product/rosegold-2.jpg', '로즈골드 링이 들어간 블랙 노브', 60
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'main-notice');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'sub-company', 'BANNER', '회사소개 상단 배너', '회사소개 페이지 맨 위 가로 배너', '2560×1100 (21:9)', '/images/sub/company.jpg', '연대별 노브 견본 전시판', 100
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'sub-company');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'sub-product', 'BANNER', '제품소개 상단 배너', '제품소개 페이지 맨 위 가로 배너', '2560×1100 (21:9)', '/images/sub/product.jpg', '실버 스퀘어 노브', 110
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'sub-product');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'sub-facility', 'BANNER', '설비·품질 상단 배너', '설비·품질 페이지 맨 위 가로 배너', '2560×1100 (21:9)', '/images/sub/facility.jpg', '금형에 원료를 넣는 모습', 120
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'sub-facility');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'sub-notice', 'BANNER', '공지사항 상단 배너', '공지사항 페이지 맨 위 가로 배너', '2560×1100 (21:9)', '/images/sub/notice.jpg', '매트 블랙 노브', 130
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'sub-notice');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'sub-contact', 'BANNER', '고객문의 상단 배너', '고객문의 페이지 맨 위 가로 배너', '2560×1100 (21:9)', '/images/sub/contact.jpg', '로즈골드 링 노브', 140
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'sub-contact');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'company-greeting', 'COMPANY', '회사소개 인사말 사진', '회사소개 > 인사말 오른쪽 사진', '1200×900 (4:3)', '/images/product/rosegold.jpg', '로즈골드 링이 들어간 매트 블랙 노브', 190
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'company-greeting');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'company-history', 'COMPANY', '회사소개 연혁 사진', '회사소개 > 연혁 옆 사진', '1600×1200 (4:3)', '/images/company/history-wall.jpg', '연대별 노브 견본 전시판', 200
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'company-history');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'company-certificates', 'COMPANY', '인증서 사진', '회사소개·설비품질의 인증 영역 사진', '1200×1600 (3:4)', '/images/company/certificates.jpg', '인증서와 등록증 액자', 210
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'company-certificates');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'product-rosegold', 'PRODUCT', '제품: 로즈골드 링 노브', '제품 목록·상세 사진', '1400×1050 (4:3)', '/images/product/rosegold.jpg', '로즈골드 링이 들어간 매트 블랙 노브 두 개', 300
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'product-rosegold');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'product-black', 'PRODUCT', '제품: 매트 블랙 노브', '제품 목록·상세 사진', '1400×1050 (4:3)', '/images/product/black.jpg', '매트 블랙 손잡이형 노브 두 개', 310
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'product-black');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'product-silver', 'PRODUCT', '제품: 실버 스퀘어 노브', '제품 목록·상세 사진', '1400×1050 (4:3)', '/images/product/silver.jpg', '헤어라인 실버 캡의 사각 노브', 320
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'product-silver');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'product-oem', 'PRODUCT', '제품: 주문 제작(OEM)', '제품 목록·상세 사진', '1400×1050 (4:3)', '/images/product/oem-tray.jpg', '전용 트레이에 담긴 완성 노브', 330
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'product-oem');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'facility-heat-press', 'FACILITY', '설비: 열융착기', '설비·품질 페이지 사진', '1200×1200 (1:1)', '/images/facility/heat-press.jpg', '온도 조절 열융착기와 실버 노브', 400
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'facility-heat-press');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'facility-packing', 'FACILITY', '설비: 포장·출하', '설비·품질 페이지 사진', '1200×1200 (1:1)', '/images/product/oem-tray.jpg', '트레이 포장된 노브', 410
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'facility-packing');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'facility-projector', 'FACILITY', '검사: 투영기', '설비·품질 페이지 사진', '1200×1200 (1:1)', '/images/facility/profile-projector.jpg', 'MITUTOYO 투영기', 420
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'facility-projector');

INSERT INTO image_slot (slot_key, page_code, label, description, recommended_size, default_path, alt_text, sort_order)
SELECT 'facility-microscope', 'FACILITY', '검사: 실체 현미경', '설비·품질 페이지 사진', '1200×1200 (1:1)', '/images/facility/microscope.jpg', 'DONGWON 실체 현미경', 430
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM image_slot WHERE slot_key = 'facility-microscope');

-- ------------------------------------------------------------
--  아래 표들은 "테이블이 비어 있을 때만" 한 번에 넣어요.
-- ------------------------------------------------------------
INSERT INTO product (name, category, tag, summary, description, features, image_slot_key, sort_order)
SELECT * FROM (
    SELECT '로즈골드 링 노브' AS name, '가스레인지 노브' AS category, 'RG' AS tag,
           '매트 블랙 바디에 로즈골드 링을 더한 프리미엄 노브' AS summary,
           '매트 블랙 바디와 로즈골드 메탈 링의 조합으로 고급 주방 가전에 어울리는 노브입니다. 방향 표시선으로 화력 위치를 쉽게 확인할 수 있습니다.' AS description,
           '매트 블랙 표면,로즈골드 메탈 링,방향 표시선' AS features, 'product-rosegold' AS image_slot_key, 10 AS sort_order
    UNION ALL
    SELECT '매트 블랙 노브', '가스레인지 노브', 'BK',
           '손에 잘 잡히는 손잡이형 매트 블랙 노브',
           '손잡이 형태로 돌리기 편하고, 매트한 질감으로 지문과 미끄러짐을 줄였습니다.',
           '손잡이형 구조,매트 질감,실버 포인트 표시선', 'product-black', 20
    UNION ALL
    SELECT '실버 스퀘어 노브', '가전 노브', 'SV',
           '헤어라인 실버 캡을 열융착으로 결합한 사각 노브',
           '헤어라인 가공한 실버 캡을 블랙 바디에 열융착으로 결합해 깔끔한 금속 느낌을 냅니다.',
           '헤어라인 실버 캡,열융착 결합,사각 디자인', 'product-silver', 30
    UNION ALL
    SELECT 'OEM 양산', 'OEM', 'OEM',
           '고객사 도면·사양에 맞춘 플라스틱 부품 양산',
           CONCAT('고객사의 도면과 사양에 맞춰 노브와 가전 부품을 양산합니다. 유리아·멜라민 수지 부품은 직접 사출하고, 열가소성 수지 부품은 협력사에서 성형한 부품을 받아 조립·검사합니다.', CHAR(10),
                  '신규 금형 제작이 필요한 품목은 금형 비용을 고려해 양산 물량을 기준으로 상담드립니다.'),
           '고객사 사양 맞춤,양산 물량 기준,조립·검사 후 트레이 출하', 'product-oem', 40
) seed
WHERE NOT EXISTS (SELECT 1 FROM product);

INSERT INTO facility (type, name, model, description, image_slot_key, sort_order)
SELECT * FROM (
    SELECT 'PRODUCTION' AS type, '열융착기' AS name, 'HY-2000 온도 제어' AS model,
           '온도를 정밀하게 제어하며 노브 캡을 바디에 열융착합니다.' AS description, 'facility-heat-press' AS image_slot_key, 10 AS sort_order
    UNION ALL
    SELECT 'PRODUCTION', '포장·출하', '전용 트레이',
           '완성된 노브를 전용 트레이에 하나씩 담아 외관 손상 없이 출하합니다.', 'facility-packing', 20
    UNION ALL
    SELECT 'INSPECTION', '투영기', 'MITUTOYO PJ-300',
           '제품 윤곽을 확대 투영해 치수와 형상을 검사합니다.', 'facility-projector', 30
    UNION ALL
    SELECT 'INSPECTION', '실체 현미경', 'DONGWON OSM-1',
           '표면 흠집과 인쇄 상태를 확대해 검사합니다.', 'facility-microscope', 40
) seed
WHERE NOT EXISTS (SELECT 1 FROM facility);

INSERT INTO certification (name, issuer, issued_year, icon, sort_order)
SELECT * FROM (
    SELECT 'ISO 9001' AS name, '품질경영시스템 인증' AS issuer, '' AS issued_year, 'iso' AS icon, 10 AS sort_order
    UNION ALL SELECT '특허 등록', '특허청', '', 'patent', 20
    UNION ALL SELECT '상표 등록', '특허청', '', 'trademark', 30
    UNION ALL SELECT '협력업체 등록', '린나이코리아', '2006', 'partner', 40
    UNION ALL SELECT '연구개발전담부서', '한국산업기술진흥협회', '2007', 'lab', 50
) seed
WHERE NOT EXISTS (SELECT 1 FROM certification);

INSERT INTO history (period, title, description, sort_order)
SELECT * FROM (
    SELECT '1970년대' AS period, '가스레인지 노브 생산 시작' AS title, '유리아수지(Urea) 노브 생산을 시작했습니다.' AS description, 10 AS sort_order
    UNION ALL SELECT '1980년대', '제품군 확대', '그릴 노브 등 다양한 색상과 형태로 제품군을 넓혔습니다.', 20
    UNION ALL SELECT '1990년대', '메탈 링 디자인 도입', '골드·실버 링을 더한 고급형 노브를 생산했습니다.', 30
    UNION ALL SELECT '2000년대', '품질·기술 인증', 'ISO 9001 인증, 린나이코리아 협력업체 등록(2006), 연구개발전담부서 인정(2007)을 받았습니다.', 40
    UNION ALL SELECT '2010년대 ~', '프리미엄 노브', '매트 블랙·로즈골드·헤어라인 실버 등 최신 주방 가전 디자인에 맞춘 노브를 생산합니다.', 50
) seed
WHERE NOT EXISTS (SELECT 1 FROM history);

INSERT INTO notice (title, content, pinned, view_count, created_at)
SELECT * FROM (
    SELECT '주신기업사 홈페이지를 새롭게 열었습니다' AS title,
           CONCAT('주신기업사 홈페이지를 새롭게 열었습니다.', CHAR(10), '제품 소개와 생산·검사 설비, 인증 현황을 한곳에서 확인하실 수 있습니다.') AS content,
           TRUE AS pinned, 0 AS view_count, TIMESTAMP '2026-12-01 09:00:00' AS created_at
    UNION ALL
    SELECT '제품 및 견적 문의 안내',
           CONCAT('제품 형태, 예상 수량, 납기 등 견적 문의는 홈페이지의 [고객문의] 메뉴를 이용해 주세요.', CHAR(10), '신규 금형 제작이 필요한 품목은 양산 물량을 기준으로 상담드리며, 소량 주문은 진행이 어려운 점 양해 부탁드립니다.', CHAR(10), '확인 후 담당자가 연락드립니다.'),
           FALSE, 0, TIMESTAMP '2026-12-05 09:00:00'
    UNION ALL
    SELECT '(예시) 연말연시 휴무 안내',
           '관리자 페이지에서 수정하거나 삭제할 수 있는 예시 공지입니다.',
           FALSE, 0, TIMESTAMP '2026-12-13 09:00:00'
    UNION ALL
    SELECT '(예시) 품질경영 교육 실시',
           '관리자 페이지에서 수정하거나 삭제할 수 있는 예시 공지입니다.',
           FALSE, 0, TIMESTAMP '2026-12-20 09:00:00'
) seed
WHERE NOT EXISTS (SELECT 1 FROM notice);
