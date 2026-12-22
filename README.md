# 주신기업사 홈페이지

가스레인지 노브 전문 기업 **주신기업사(Jusin Company)** 의 회사 홈페이지입니다.

| 역할 | 기술 | 위치 |
|---|---|---|
| 서버 · REST API | Java 21, Spring Boot 3 | `src/main/java/com/jusin/homepage` |
| 페이지 틀 (헤더·히어로·푸터) | JSP + JSTL | `src/main/webapp/WEB-INF/views/index.jsp` |
| 공통 동작 (메뉴·스크롤) | JavaScript | `src/main/resources/static/js/common.js` |
| 본문 섹션 (소개·연혁·제품·설비·인증·문의) | React 19 + Vite | `frontend/src` |
| 사진 | JPG (웹용으로 줄인 사진) | `src/main/resources/static/images` |

## 실행 방법

필요한 프로그램: **JDK 21**, **Node.js 20 이상**

```bash
./gradlew bootRun
```

브라우저에서 http://localhost:8080 을 열면 돼요. (Windows는 `gradlew.bat bootRun`)
Gradle이 React 화면(`frontend/`)을 먼저 빌드한 다음 서버를 켭니다.

### 화면만 고칠 때 (빠른 개발 모드)

서버를 켜 둔 상태에서 다른 터미널을 열고:

```bash
cd frontend && npm install && npm run dev
```

http://localhost:5173 에서 저장할 때마다 화면이 바로 바뀌어요. API와 사진은 8080 서버에서 가져옵니다.

### 배포 파일 만들기

```bash
./gradlew build
```

`build/libs/jusin-homepage-0.1.0.war` 가 만들어지고, `java -jar build/libs/jusin-homepage-0.1.0.war` 로 실행할 수 있어요. 외부 Tomcat 10.1 이상에 WAR로 올려도 됩니다.

## 내용 바꾸기

- **회사 정보 (대표, 주소, 전화, 이메일 등)**: `src/main/resources/application.yml` 의 `company:` 항목. `(입력 필요)` 로 표시된 곳을 실제 정보로 바꿔 주세요.
- **제품 · 설비 · 인증 · 연혁**: `src/main/java/com/jusin/homepage/service/CatalogService.java`
- **사진**: `src/main/resources/static/images` 에 넣고 위 파일에서 경로를 지정해요.

## API

| 메서드 | 주소 | 설명 |
|---|---|---|
| GET | `/api/company` | 회사 정보 |
| GET | `/api/products`, `/api/products/{id}` | 제품 |
| GET | `/api/facilities` | 생산·검사 설비 |
| GET | `/api/certifications` | 인증 |
| GET | `/api/history` | 연혁 |
| POST | `/api/inquiries` | 문의 접수 (이름·이메일·내용 필수) |

> 문의 내용은 지금 서버 메모리에만 저장되고 서버를 다시 켜면 사라져요. 실제로 운영하기 전에 DB 저장이나 이메일 발송을 붙여야 합니다.
