# UNIST Study Platform API Specification

## 1. 기본 정보

- Base URL: http://localhost:8080/api
- Data Format: JSON
- Database: PostgreSQL
- API Style: REST

현재 명세는 MVP 설계 초안이며, 구현 과정에서 변경될 수 있다.

## 2. User API

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | /users | 회원 등록 | 201 |
| GET | /users | 회원 목록 조회 | 200 |
| GET | /users/{id} | 개별 회원 조회 | 200 |

## 3. Study API

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | /studies | 스터디 생성 | 201 |
| GET | /studies | 스터디 목록 조회 | 200 |
| GET | /studies/{id} | 개별 스터디 조회 | 200 |
| PUT | /studies/{id} | 스터디 수정 | 200 |
| DELETE | /stdueis/{id} | 스터디 삭제 | 204 |

## 4. StudyMember API

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | /studies/{studyId}/members | 스터디 참가 | 201 |
| GET | /studies/{studyId}/members | 참가자 조회 | 200 |
| DELETE | /studies/{studyId}/members/{userId} | 스터디 탈퇴 | 204 |

## 5. Post API

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | /studies/{studyId}/posts | 게시글 작성 | 201 |
| GET | /studies/{studyID}/posts | 게시글 목록 | 200 |
| GET | /posts/{postId} | 개별 게시글 조회 | 200 |
| PUT | /posts/{postId} | 게시글 수정 | 200 |
| DELETE | /posts/{postId} | 게시글 삭제 | 204 |

## 6. 주요 Request / Response 예시

### 6.1 회원 등록

POST /api/users

Request:

```json
{
    "email": "student@example.com",
    "password": "example-password",
    "nickname": "Student A"
}
```

Response: 201 Created

```json
{
    "id": 1,
    "email": "student@example.com",
    "nickname": "Student A"
}
```

### 6.2 스터디 생성

POST /api/studies

Request:

```json
{
    "title": "Java Study",
    "description": "Spring Boot and JPA",
    "ownerId": 1,
    "capacity": 5
}
```

Response: 201 Created

```json
{
    "id": 10,
    "title": "Java Study",
    "description": "Spring Boot and JPA",
    "ownerId": 1,
    "ownerNickname": "Student A",
    "capacity": 5,
    "memberCount": 1
}
```

### 6.3 스터디 참가

POST /api/studies/10/members

Request:

```json
{
    "userId": 2
}
```

Response: 201 Created

```json
{
    "studyId": 10,
    "userId": 2
}
```

### 6.4 게시글 작성

POST /api/studies/10/posts

Request:

```json
{
    "authorId": 2,
    "title": "Week 1 Study Plan",
    "content": "Learn Java collections."
}
```

Response: 201 Created

```json
{
    "id": 100,
    "studyId": 10,
    "authorId": 2,
    "title": "Week 1 Study Plan",
    "content": "Learn Java collections."
}
```

## 7. HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |

## 8. Error Codes

| Error Code | HTTP Status |
|---|---|
| INVALID_REQUEST | 400 |
| USER_NOT_FOUND | 404 |
| STUDY_NOT_FOUND | 404 |
| POST_NOT_FOUND | 404 |
| MEMBER_NOT_FOUND | 404 |
| DUPLICATE_EMAIL | 409 |
| ALREADY_JOINED | 409 |
| STUDY_FULL | 409 |
| INVALID_CAPACITY | 409 |
| OWNER_CANNOT_LEAVE | 409 |
| ACCESS_DENIED | 403 |

INVALID_CAPACITY는 현재 참가 인원보다 작게
정원을 변경하려는 경우를 의미한다.
0 이하의 정원 입력은 400으로 처리한다.

## 9. Error Response Example

Response: 409 Conflict

```json
{
    "error": "STUDY_FULL",
    "message": "The study has reached its capacity."
}
```

## 10. Authentication

현재 API는 로컬 학습 환경에서 사용자 ID를
직접 전달하는 방식으로 설계한다.

실제 인증을 도입한 이후에는 인증된 사용자의
신원을 기준으로 접근 권한을 판단한다.

401 및 실제 인증 기반 403 처리는
인증 기능 도입 단계에서 구체화한다.

## 11. Remaining Design Tasks

- 전체 API의 Request / Response DTO 확정
- 입력 필드별 유효성 검사 조건 확정
- 스터디 삭제 시 연관 데이터 처리 정책 확정
- 사용자 권한 검증 방식 구체화
- 목록 조회 및 페이지네이션 방식 결정
- 동시성 제어 및 테스트 설계