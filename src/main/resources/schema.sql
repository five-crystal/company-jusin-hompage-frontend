-- ============================================================
--  테이블 정의 (서버가 켜질 때마다 실행돼요)
--  CREATE TABLE IF NOT EXISTS : 테이블이 이미 있으면 건너뛰므로 데이터가 지워지지 않아요.
--  H2(MODE=MySQL) 와 MySQL 에서 똑같이 동작하는 문법만 썼어요.
-- ============================================================

-- 홈페이지의 "사진 자리(슬롯)" 목록
--  예) main-hero-pc = 메인 큰 사진(PC). 관리자 화면에서 슬롯마다 사진을 교체해요.
CREATE TABLE IF NOT EXISTS image_slot (
    slot_key          VARCHAR(50)  NOT NULL PRIMARY KEY,  -- 코드에서 사진을 찾을 때 쓰는 이름
    page_code         VARCHAR(20)  NOT NULL,              -- 어느 페이지 사진인지 (MAIN, COMPANY …)
    label             VARCHAR(100) NOT NULL,              -- 관리자 화면에 보이는 이름
    description       VARCHAR(255),                       -- 어디에 쓰이는지 설명
    recommended_size  VARCHAR(50),                        -- 권장 크기 (예: 2560×1440)
    default_path      VARCHAR(255) NOT NULL,              -- 기본 사진 경로 (프로젝트에 포함된 사진)
    upload_path      VARCHAR(255),                       -- 관리자가 올린 사진 경로 (없으면 기본 사진 사용)
    alt_text          VARCHAR(255),                       -- 대체 텍스트 (화면 낭독기·검색엔진용)
    sort_order        INT          NOT NULL DEFAULT 0,
    updated_at        DATETIME
);

-- 제품
CREATE TABLE IF NOT EXISTS product (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(100) NOT NULL,
    category          VARCHAR(50)  NOT NULL,
    tag               VARCHAR(10)  NOT NULL,              -- 카드 왼쪽 위 작은 표시 (예: BK)
    summary           VARCHAR(255) NOT NULL,              -- 목록에 보이는 한 줄 설명
    description       TEXT,                               -- 상세 설명
    features          VARCHAR(500),                       -- 특징 (쉼표로 구분)
    image_slot_key    VARCHAR(50),                        -- 사진은 image_slot 에서 가져와요
    sort_order        INT          NOT NULL DEFAULT 0
);

-- 생산·검사 설비
CREATE TABLE IF NOT EXISTS facility (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type              VARCHAR(20)  NOT NULL,              -- PRODUCTION(생산) / INSPECTION(검사)
    name              VARCHAR(100) NOT NULL,
    model             VARCHAR(100),
    description       VARCHAR(500),
    image_slot_key    VARCHAR(50),
    sort_order        INT          NOT NULL DEFAULT 0
);

-- 인증·등록
CREATE TABLE IF NOT EXISTS certification (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(100) NOT NULL,
    issuer            VARCHAR(100),
    issued_year       VARCHAR(10),
    icon              VARCHAR(30)  NOT NULL,              -- 화면에 그릴 아이콘 이름 (JSP 에서 사용)
    sort_order        INT          NOT NULL DEFAULT 0
);

-- 연혁
CREATE TABLE IF NOT EXISTS history (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    period            VARCHAR(30)  NOT NULL,
    title             VARCHAR(100) NOT NULL,
    description       VARCHAR(500),
    sort_order        INT          NOT NULL DEFAULT 0
);

-- 공지사항 (관리자가 쓰고 고치는 게시판)
CREATE TABLE IF NOT EXISTS notice (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(200) NOT NULL,
    content           TEXT         NOT NULL,
    pinned            BOOLEAN      NOT NULL DEFAULT FALSE, -- 상단 고정
    view_count        INT          NOT NULL DEFAULT 0,
    created_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME
);

-- 고객 문의
CREATE TABLE IF NOT EXISTS inquiry (
    id                BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(50)  NOT NULL,
    company           VARCHAR(100),
    email             VARCHAR(100) NOT NULL,
    phone             VARCHAR(30),
    message           TEXT         NOT NULL,
    is_read           BOOLEAN      NOT NULL DEFAULT FALSE, -- 관리자가 읽었는지
    created_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
);
