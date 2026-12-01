
# UNIST Study Platform ERD

## 1. 데이터베이스 설계 목적

사용자, 스터디, 참가 정보, 게시글을
관계형 데이터베이스에서 일관성 있게 관리한다.

## 2. ERD

```mermaid
erDiagram
    USERS ||--o{ STUDIES : owns
    USERS ||--o{ STUDY_MEMBERS : joins
    STUDIES ||--o{ STUDY_MEMBERS : contains
    USERS ||--o{ POSTS : writes
    STUDIES ||--o{ POSTS : contains

    USERS {
        bigint id PK
        varchar email UK
        varchar password_hash
        varchar nickname
        timestamptz created_at
    }

    STUDIES {
        bigint id PK
        bigint owner_id FK
        varchar title
        text description
        integer capacity
        timestamptz created_at
        timestamptz updated_at
    }

    STUDY_MEMBERS {
        bigint id PK
        bigint study_id FK
        bigint user_id FK
        timestamptz joined_at
    }

    POSTS {
        bigint id PK
        bigint study_id FK
        bigint author_id FK
        varchar title
        text content
        timestamptz created_at
        timestamptz updated_at
    }
```

## 3. 연관관계

| Parent | Child | Relationship |
|---|---|---|
| User | Study | 1:N |
| User | StudyMember | 1:N |
| Study | StudyMember | 1:N |
| User | Post | 1:N |
| Study | Post | 1:N |

User와 Study의 N:M 참가 관계는
StudyMember를 통해 관리한다.

## 4. 제약조건

- 모든 테이블의 id는 PRIMARY KEY로 설정한다.
- 연관관계는 FOREIGN KEY로 관리한다.
- users.email에는 UNIQUE를 적용한다.
- study_members의 study_id와 user_id 조합에
  복합 UNIQUE를 적용한다.
- 필수 컬럼에는 NOT NULL을 적용한다.
- studies.capacity에는 CHECK (capacity >= 1)을 적용한다.

## 5. 삭제 정책

| Foreign Key | ON DELETE |
|---|---|
| studies.owner_id | RESTRICT |
| study_members.user_id | RESTRICT |
| study_members.study_id | CASCADE |
| posts.author_id | RESTRICT |
| posts.study_id | CASCADE |

스터디 삭제 시 해당 스터디의 참가 정보와
게시글도 함께 삭제한다.

참조되는 사용자는 삭제하지 못하도록 한다.

## 6. JPA 매핑 전략

- 외래키 관계에는 @ManyToOne을 사용한다.
- 기본적으로 단방향 연관관계를 사용한다.
- FetchType.LAZY를 적용한다.
- @JoinColumn으로 외래키 컬럼을 지정한다.
- StudyMember를 별도의 Entity로 관리한다.
- Entity 대신 Response DTO를 반환한다.

## 7. 인덱스 전략

- PRIMARY KEY와 UNIQUE의 자동 생성 인덱스를 활용한다.
- studies.owner_id에 인덱스를 생성한다.
- study_members.user_id에 인덱스를 생성한다.
- posts.study_id에 인덱스를 생성한다.
- posts.author_id에 인덱스를 생성한다.

## 8. 추가 비즈니스 규칙

- 스터디 개설자는 자동으로 참가자로 등록한다.
- 개설자는 스터디 정원에 포함한다.
- 현재 참가 인원보다 작게 정원을 변경할 수 없다.
- 동시에 참가 요청이 발생해도 정원을 초과하면 안 된다.
- 게시글 작성자는 작성 시점에 해당 스터디 참가자여야 한다.

위 규칙은 Service와 트랜잭션,
동시성 제어 등을 통해 검증한다.
