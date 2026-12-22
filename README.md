# 주신기업사(主信企業) 홈페이지

인천에서 1970년대부터 유리아·멜라민 수지 사출로 가스레인지 노브와 가전 부품을 만들어 온 **주신기업사**의 회사 홈페이지입니다.
공부와 포트폴리오를 목적으로 **Spring MVC 구조를 분명하게** 나누고, 코드마다 설명 주석을 달았습니다.

| 구분 | 기술 |
|---|---|
| 백엔드 | Java 21, Spring Boot 3.4 (WAR), Spring MVC, Spring Security, Bean Validation |
| DB | MyBatis 3 · 개발 **H2** (파일 DB, MySQL 모드) · 운영 **MySQL** |
| 화면 | **JSP + JSTL** (사용자 화면·관리자 화면), 순수 JavaScript |
| 관리자 사진 관리 | **React 19 + Vite** (이 화면만 React) |
| 테스트 | JUnit 5, MockMvc, Spring Security Test, 실제 서버 JSP 렌더링 테스트 |

---

## 1. MVC 구조 한눈에 보기

### ① JSP 화면 (사용자 화면, 관리자 공지·문의)
```
브라우저 ── GET /products ──▶ [Controller]  ProductController.list()
                                   │  ① Service 에 데이터 요청
                                   ▼
                              [Service]     CatalogService.findProducts()     ← 업무 규칙
                                   │
                                   ▼
                              [Mapper]      CatalogMapper (+ mapper/CatalogMapper.xml)  ← SQL
                                   │
                                   ▼
                                 DB (H2 / MySQL)
                                   │  ② 결과(Model)를 담고
                                   ▼
                              [View]        /WEB-INF/views/product/list.jsp   ← ${products} 로 그리기
브라우저 ◀────── 완성된 HTML ──────┘
```

### ② React 화면 (관리자 사진 관리)
```
브라우저 ── GET /admin/images ──▶ AdminImageController → admin/images.jsp (빈 틀 + React 실행)
React    ── GET /admin/api/images ──▶ AdminImageApiController (@RestController) → ImageSlotService → Mapper → DB
React    ◀── JSON ─────────────────┘   … React 가 받은 JSON 으로 화면을 그려요
```
JSP 화면과 React API 가 **같은 Service(ImageSlotService)** 를 함께 쓰는 것이 핵심이에요.
화면 방식이 달라도 업무 로직은 한곳에만 있어요.

---

## 2. 폴더 안내

```
src/main/java/com/jusin/homepage
├── JusinHomepageApplication.java   시작 클래스
├── controller
│   ├── web/      사용자 화면 Controller  (Main, Company, Product, Facility, Notice, Contact)
│   └── admin/    관리자 화면 Controller  (로그인, 대시보드, 사진, 공지, 문의)
├── api/          관리자 React 가 부르는 REST API (JSON)
├── service/      업무 로직 (트랜잭션, 파일 저장, 검사)
├── mapper/       MyBatis Mapper 인터페이스 (SQL 은 resources/mapper/*.xml)
├── domain/       DB 한 줄을 담는 모델 (ImageSlot, Product, Notice …)
├── dto/          화면 입력 폼(InquiryForm, NoticeForm)과 페이징(PageResult)
├── config/       보안(SecurityConfig), 업로드 경로(WebMvcConfig), 설정값 클래스
└── common/       공통 Model 값(GlobalModelAdvice), 예외 처리

src/main/resources
├── application.yml / -dev.yml / -prod.yml   설정 (회사 정보도 여기)
├── schema.sql, data.sql                       테이블 + 처음 데이터 (H2·MySQL 공용)
├── mapper/*.xml                               SQL
└── static/  css · js · images · admin-app(React 빌드 결과, 자동 생성)

src/main/webapp/WEB-INF
├── views/layout/   공통 머리·헤더·푸터·서브 배너 (.jspf)
├── views/…         페이지별 JSP
└── tags/icon.tag   <ui:icon name="iso"/> 처럼 쓰는 SVG 아이콘 태그

frontend/           관리자 사진 관리 React 앱 (Vite)
```

---

## 3. 실행하기

### 설치 없이 브라우저에서 실행 (GitHub Codespaces)
Java·Node.js 를 설치할 수 없는 PC(회사 PC 등)에서도 실행할 수 있어요.
1. GitHub 저장소에서 브랜치를 고른 뒤 **Code → Codespaces → Create codespace**
2. 브라우저에 VS Code 가 열리고 Java 21·Node.js 가 자동으로 준비돼요 (`.devcontainer/devcontainer.json`).
   처음 한 번은 몇 분 걸려요.
3. 터미널에서 `./gradlew bootRun` → 8080 포트가 열리면 홈페이지가 새 탭으로 떠요.
   (안 뜨면 아래 **포트** 탭에서 8080 의 지구본 아이콘을 눌러요)

> 개인 계정은 매달 무료 사용 시간이 있어요. 다 쓴 Codespace 는 GitHub 의 Codespaces 목록에서 **Stop** 해 두면 시간이 아껴져요.

### 준비물
- JDK 21, Node.js 20 이상 (React 빌드용)

### 개발 모드 (H2, 설치할 것 없음)
```bash
./gradlew bootRun
```
- 홈페이지: http://localhost:8080
- 관리자: http://localhost:8080/admin  (개발용 계정 **admin / admin1234**)
- H2 콘솔: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:./data/jusin`, 사용자 `sa`)
- DB 파일은 `data/`, 올린 사진은 `uploads/` 폴더에 저장돼요. 처음 상태로 돌리려면 두 폴더를 지우면 돼요.
- `data.sql` 의 제품·공지 같은 처음 데이터는 **표가 비어 있을 때만** 들어가요. `data.sql` 을 고친 뒤에는 `data/` 폴더를 지우고 다시 실행해야 바뀐 내용이 보여요.
- React 빌드를 건너뛰고 싶으면 `./gradlew bootRun -PskipFrontend`

Windows 에서는 `gradlew.bat bootRun` 으로 실행해요.

### React 화면만 고칠 때
```bash
cd frontend
npm install
npm run dev      # http://localhost:5173 (먼저 8080 에서 관리자 로그인)
```

### 테스트
```bash
./gradlew test
```

### 운영 모드 (MySQL)
```sql
CREATE DATABASE jusin DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```
```bash
./gradlew build
export SPRING_PROFILES_ACTIVE=prod
export DB_URL="jdbc:mysql://localhost:3306/jusin?serverTimezone=Asia/Seoul"
export DB_USERNAME=jusin
export DB_PASSWORD=비밀번호
export ADMIN_USERNAME=관리자아이디
export ADMIN_PASSWORD=긴비밀번호
export UPLOAD_DIR=/var/jusin/uploads
java -jar build/libs/jusin-homepage-1.0.0.war
```
> 운영에서는 반드시 관리자 비밀번호를 바꿔 주세요. 업로드 폴더는 서버를 다시 배포해도 지워지지 않는 곳으로 정해요.

---

## 4. 사진 바꾸는 방법 (관리자)

1. `/admin` 로그인 → 왼쪽 **사진 관리**
2. 바꿀 카드에 사진을 끌어다 놓거나 **파일 선택** → 미리보기 확인 → **저장**
3. 되돌리려면 **기본 사진으로**

동작 원리: 사진이 들어가는 자리마다 `image_slot` 테이블에 한 줄이 있어요.
`default_path`(기본 사진)와 `upload_path`(올린 사진)를 두고, 올린 사진이 있으면 그것을 보여 줘요.
JSP 에서는 `${img['main-hero-pc'].url}` 처럼 자리 이름으로 꺼내 써요.
새 사진 자리가 필요하면 `data.sql` 에 한 줄 추가하고 JSP 에서 같은 이름으로 쓰면 돼요.

보안: 파일 확장자가 아니라 **파일 앞부분 바이트**로 진짜 JPG/PNG/WEBP 인지 확인하고, 이름은 무작위(UUID)로 바꿔 저장해요.

---

## 5. 아직 채워야 할 것

- **팩스 번호**: 생기면 `application.yml` 의 `company.fax` 에 적어 주세요. 비어 있으면 화면에서 팩스 줄이 숨겨져요.
  (회사 정보는 모두 `application.yml` 의 `company:` 부분에서 고쳐요)
- **사진**: 아래 사진은 관리자 화면에서 바로 바꿀 수 있어요.
  - 모바일 메인 사진 (세로, 글자 없는 버전)
  - 페이지 배너 5장 (회사·제품·설비·공지·문의)
- 일부 사진은 AI 로 만든 분위기용 이미지예요. 실제 설비·건물처럼 소개하지 않도록 했어요.
- 공지사항 중 "(예시)" 가 붙은 글은 샘플이에요. 관리자 화면에서 지우면 돼요.
