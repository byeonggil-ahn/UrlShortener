# URL Shortener 서비스 프로젝트 

Spring Boot 기반의 웹 애플리케이션으로,  
본 프로젝트는 URL을 단축하고 해당 URL로 리다이렉트하는 기능을 구현하며  
REST API 설계와 계층 구조 기반 백엔드 흐름을 이해하기 위해 진행되었습니다.

기존 Layered Architecture 구조를 기반으로  
Controller, Service, Repository 계층을 분리하여 설계하였으며,  
URL 단축 및 조회 기능을 중심으로 구현하였습니다.

POST 요청을 통해 전달된 Original URL을 Short URL로 변환하여 반환하는 기능과,  
생성된 Short URL을 통해 원본 URL로 리다이렉트되는 흐름을 구현하였습니다.

프로젝트는 로컬 개발 환경(Localhost)에서 구현되었습니다.

---

## 프로젝트 개요

* 프로젝트명: URL Shortener 서비스 프로젝트
* 개발 목적

  * URL 단축 서비스 구조 이해
  * REST API 설계 및 요청/응답 흐름 구현
  * Layered Architecture 기반 책임 분리 설계 경험
  * DB 기반 데이터 저장 및 조회 흐름 이해
* 개발 인원: 1명 (개인 프로젝트)
* 개발 환경: Eclipse 기반 STS 3

---

## 기술 스택

| 구분         | 기술              |
| ---------- | --------------- |
| Language   | Java 17         |
| Framework  | Spring Boot     |
| IDE        | Eclipse (STS 3) |
| Web        | Spring MVC      |
| ORM        | JPA             |
| Database   | MySQL           |
| Build Tool | Maven           |

---

## 프로젝트 구조

```
controller
 └─ ShortUrlController

service
 └─ ShortUrlService

domain
 └─ ShortUrl

repository
 └─ ShortUrlRepository
```

레이어드 아키텍처 구조를 기반으로
Controller는 HTTP 요청을 처리하고,
Service 계층에서 비즈니스 로직을 수행하며,
Repository 계층에서 데이터베이스 접근을 담당하도록 설계하였습니다.

---

## API 요청 흐름

```
Client  
↓  
Controller (/shorten)  
↓  
Service  
↓  
URL 저장 (DB)  
↓  
Short URL 생성  
↓  
Client Response (Short URL 반환)
```

---

## 주요 기능

* URL 단축 API (POST)
* Short URL → Original URL 리다이렉트 (GET)
* MySQL 기반 URL 저장 및 조회

---

## 실행 결과

### 1. Postman 요청 (URL 단축)

<img width="705" height="555" alt="스크린샷 2026-03-31 오후 10 44 44" src="https://github.com/user-attachments/assets/c04bc5a5-b06d-46f3-b832-523ac42c2c7d" />


* POST 요청을 통해 Original URL을 전달
* Short URL 생성 후 응답 반환

---

### 2. MySQL 저장 결과

<img width="611" height="673" alt="스크린샷 2026-03-31 오후 10 45 27" src="https://github.com/user-attachments/assets/3f181466-7844-4347-ac3c-4608da894372" />


* 입력된 URL이 데이터베이스에 저장된 것을 확인
* Short URL과 Original URL 매핑 구조 확인

---

## 설계 포인트

* Controller : HTTP 요청 처리 및 Service 위임
* Service : URL 생성 및 비즈니스 로직 처리
* Repository : 데이터베이스 접근
* Domain : URL 정보를 담는 엔티티 객체

---

## 프로젝트를 통해 얻은 경험

본 프로젝트는 URL Shortener 서비스가 실제 서비스에서 어떻게 활용되는지에 대한 이해를 바탕으로,  
핵심 기능을 직접 구현해보는 경험을 목표로 진행되었습니다.

URL 단축 서비스의 구조와 필요성은 이미 이해하고 있었지만,  
이를 실제로 직접 구현해보는 과정에서 클라이언트 요청 처리부터 데이터 저장,  
그리고 단축 URL을 통한 리다이렉트까지의 전체 흐름을 설계하고 구현하는 데 집중하였습니다.

다만 본 프로젝트는 Postman을 통한 수동 요청 기반으로 동작하기 때문에  
실제 서비스처럼 자동화된 사용자 흐름이나 확장성 측면에서는 한계가 존재합니다.  
그럼에도 불구하고 이러한 제약 속에서 핵심 로직과 구조를 직접 설계하고 구현해보는 경험 자체에 의미를 두고 진행하였습니다.

또한 Controller, Service, Repository 계층을 분리하여  
각 계층이 명확한 역할을 가지도록 설계하면서  
유지보수성과 확장성을 고려한 구조를 경험할 수 있었습니다.

Postman을 활용한 API 테스트와 MySQL 데이터 확인을 통해  
백엔드 서비스에서 요청 → 처리 → 저장 → 응답으로 이어지는 전반적인 흐름을 이해할 수 있었으며,  
REST API 설계 방식과 데이터 흐름 처리 구조, 그리고 계층 기반 설계의 중요성에 대한 이해를 얻을 수 있었습니다.
