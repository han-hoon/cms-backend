# BackEnd CLAUDE.md

## Tech Stack
- Spring Boot 3.x, Java 17, Gradle (Groovy)
- Spring Data JPA, Spring Security, JWT (jjwt)
- PostgreSQL

## Project Structure
```
src/main/java/com/cms/
├── config/        # 설정 (Security, CORS 등)
├── controller/    # REST API 컨트롤러
├── dto/
│   ├── request/   # 요청 DTO
│   └── response/  # 응답 DTO
├── entity/        # JPA 엔티티
├── enums/         # Enum 타입
├── exception/     # 예외 처리
├── repository/    # JPA Repository
├── security/      # JWT, 인증/인가
├── service/       # 비즈니스 로직
└── util/          # 유틸리티
```

## API Spec 규칙 (필수)

**`../APISpec.md`는 BackEnd/FrontEnd 간 API 계약 문서이다.**

### 아래 파일 수정 시 반드시 `../APISpec.md`도 함께 업데이트:
- `controller/**` — 엔드포인트 추가/수정/삭제 시 해당 API 섹션 업데이트
- `dto/request/**` — Request 필드 변경 시 Request Body 섹션 업데이트
- `dto/response/**` — Response 필드 변경 시 Response 스키마 섹션 업데이트

### 체크리스트
1. 컨트롤러에 엔드포인트를 추가/수정/삭제했는가? → APISpec.md 업데이트
2. DTO 필드를 추가/변경/삭제했는가? → APISpec.md 업데이트
3. Query Parameter를 변경했는가? → APISpec.md 업데이트
4. HTTP Status Code를 변경했는가? → APISpec.md 업데이트

### 검증
```bash
cd .. && node scripts/validate-api-spec.js
```

## Build & Run
```bash
./gradlew bootRun        # 실행
./gradlew build          # 빌드
./gradlew test           # 전체 테스트
./gradlew test --tests "com.cms.클래스명.메서드명"  # 단일 테스트
```
