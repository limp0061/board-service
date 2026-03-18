# board-service

- Spring Boot 기반의 게시판 서비스 REST API 연습

## 기술 스택

- JAVA 17, Spring Boot 3.x
- Spring Data JPA, H2 Database, QueryDSL
- JWT, Lombok, Spring Validation

## 주요 기능

- JWT 기반 회원 인증/인가
- 게시글 CRUD
- 댓글 CRUD
- 첨부파일 업로드(local)

## API 명세

| Method | URL                         | 설명         |
|--------|-----------------------------|------------|
| POST   | /api/auth/signup            | 회원 가입      |
| POST   | /api/auth/login             | 로그인        |
| GET    | /api/posts                  | 게시글 목록 조회  |
| POST   | /api/posts                  | 게시글 등록     |
| GET    | /api/posts/{id}             | 게시글 단건 조회  |
| PUT    | /api/posts/{id}             | 게시글 수정     |
| DELETE | /api/posts/{id}             | 게시글 삭제     |
| GET    | /api/posts/{id}/comments    | 댓글 목록 조회   | 
| POST   | /api/posts/{id}/comments    | 댓글 등록      | 
| DELETE | /api/comments/{id}          | 댓글 삭제      |
| POST   | /api/posts/{id}/like        | 좋아요 토글     | 
| POST   | /api/posts/{id}/attachments | 파일 첨부      |
| GET    | /api/posts/{id}/attachments | 첨부파일 목록 조회 |

## 실행 방법

```bash
./gradlew bootRun
```