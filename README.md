# jpa-prac-07063

> Spring Data JPA 기반 프로젝트에 QueryDSL을 적용해 타입 안전한 조회, 조건 검색, 그룹 집계를 실습한 JPA QueryDSL 학습 프로젝트입니다.

<br>

## 목차

1. [프로젝트 소개](#1-프로젝트-소개)
2. [주요 기능](#2-주요-기능)
3. [기술 스택](#3-기술-스택)
4. [프로젝트 구조](#4-프로젝트-구조)
5. [실행 방법](#5-실행-방법)
6. [구현 포인트](#6-구현-포인트)
7. [테스트 및 검증](#7-테스트-및-검증)
8. [개선 예정 사항](#8-개선-예정-사항)
9. [참고 사항](#9-참고-사항)

<br>

## 1. 프로젝트 소개

이 프로젝트는 Spring Data JPA에서 QueryDSL을 사용하는 방법을 학습하기 위해 만든 실습 프로젝트입니다.

기본 Repository 조회를 넘어서, QueryDSL의 `JPAQueryFactory`, Q타입, `BooleanBuilder`를 사용해 타입 안전한 조회와 동적 조건 검색을 구현하는 것을 목표로 했습니다.

주요 목표는 다음과 같습니다.

* QueryDSL 설정 방식 학습
* `JPAQueryFactory`를 이용한 조회 구현
* Custom Repository 구조 이해
* 조건 검색과 동적 쿼리 작성 실습
* 그룹 집계 조회와 DTO Projection 실습

<br>

## 2. 주요 기능

### QueryDSL 조회 기능

* 회원 전체 조회
* 이름이 특정 문자로 시작하는 회원 조회
* 회원 등급별 인원 수 집계
* id, name, grade 조건을 조합한 동적 검색

### Repository 구조 실습

* Spring Data JPA Repository 구성
* Custom Repository 인터페이스 분리
* QueryDSL 구현체 작성
* `JPAQueryFactory` Bean 등록

### 테스트 기능

* Service 계층을 통한 회원 목록 조회 테스트
* 조회 결과 크기 검증

<br>

## 3. 기술 스택

| 구분 | 기술 |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 4.1.0, Spring WebMVC |
| View | Thymeleaf |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Query | QueryDSL 5.0.0 |
| Build Tool | Gradle |
| Test | JUnit, Spring Boot Test |
| Library | Lombok |

<br>

## 4. 프로젝트 구조

```text
jpa-prac-07063
├── gradle
│   └── wrapper
├── src
│   ├── main
│   │   ├── generated
│   │   │   └── com.example.jpaPrac07063
│   │   │       ├── QMember.java
│   │   │       └── QMemberGroupDTO.java
│   │   ├── java
│   │   │   └── com.example.jpaPrac07063
│   │   │       ├── GradeCountDto.java
│   │   │       ├── JpaPrac07063Application.java
│   │   │       ├── Member.java
│   │   │       ├── MemberGroupDTO.java
│   │   │       ├── MemberRepository.java
│   │   │       ├── MemberRepositoryCustom.java
│   │   │       ├── MemberRepositoryImpl.java
│   │   │       ├── MemberService.java
│   │   │       └── QueryDSLConfig.java
│   │   └── resources
│   │       ├── application.properties.example
│   │       └── static
│   │           └── index.html
│   └── test
│       └── java
│           └── com.example.jpaPrac07063
│               ├── JpaPrac07063ApplicationTests.java
│               └── MemberServiceTest.java
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

### 주요 파일 설명

| 경로 | 설명 |
|---|---|
| `QueryDSLConfig.java` | `JPAQueryFactory` Bean 등록 설정 |
| `MemberRepository.java` | Spring Data JPA Repository |
| `MemberRepositoryCustom.java` | QueryDSL 커스텀 조회 메서드 정의 |
| `MemberRepositoryImpl.java` | QueryDSL을 이용한 실제 조회 로직 구현 |
| `MemberService.java` | Repository 조회 결과를 서비스 계층에서 사용 |
| `MemberGroupDTO.java` | 그룹 집계 결과를 담는 DTO |
| `src/main/generated` | QueryDSL Q타입 생성 파일 |
| `application.properties.example` | DB 접속 정보와 JPA 설정 예시 파일 |

<br>

## 5. 실행 방법

### 5-1. 저장소 클론

```bash
git clone https://github.com/Rustapex/jpa-prac-07063.git
cd jpa-prac-07063
```

### 5-2. 환경 설정 파일 생성

이 프로젝트는 MySQL 연결 정보가 필요합니다.

예시 설정 파일을 복사한 뒤, 로컬 환경에 맞게 값을 수정합니다.

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Windows PowerShell 환경에서는 다음 명령어를 사용할 수 있습니다.

```bash
copy src\main\resources\application.properties.example src\main\resources\application.properties
```

### 5-3. application.properties 설정 예시

```properties
spring.application.name=jpaPrac07063
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/[database-name]
spring.datasource.username=[username]
spring.datasource.password=[password]

spring.jpa.database=mysql
spring.jpa.hibernate.ddl-auto=update
spring.jpa.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.enable_lazy_load_no_trans=true

logging.level.org.hibernate.SQL=debug
logging.level.org.hibernate.type.descriptor.sql=trace
```

실제 DB 계정, 비밀번호, 운영 환경 정보는 README에 작성하지 않습니다.

### 5-4. 애플리케이션 실행

```bash
./gradlew bootRun
```

Windows 환경:

```bash
gradlew.bat bootRun
```

### 5-5. 테스트 실행

```bash
./gradlew test
```

Windows 환경:

```bash
gradlew.bat test
```

<br>

## 6. 구현 포인트

### 6-1. QueryDSL 설정 구성

* QueryDSL 사용을 위해 `JPAQueryFactory`를 Bean으로 등록했습니다.
* `EntityManager`를 주입받아 QueryDSL 쿼리 작성에 사용할 수 있도록 설정했습니다.

```java
@Configuration
@RequiredArgsConstructor
public class QueryDSLConfig {
    private final EntityManager entityManager;

    @Bean
    public JPAQueryFactory jpaQueryFactory() {
        return new JPAQueryFactory(entityManager);
    }
}
```

### 6-2. Custom Repository 구조 분리

* 기본 Spring Data JPA Repository와 QueryDSL 전용 조회 로직을 분리했습니다.
* `MemberRepositoryCustom` 인터페이스에 QueryDSL 조회 메서드를 정의했습니다.
* `MemberRepositoryImpl` 구현체에서 실제 QueryDSL 쿼리를 작성했습니다.

```text
MemberRepository
  ↓
MemberRepositoryCustom
  ↓
MemberRepositoryImpl
  ↓
JPAQueryFactory
```

### 6-3. QueryDSL을 이용한 전체 조회

* `QMember`를 사용해 member Entity를 타입 안전하게 조회했습니다.
* 문자열 기반 JPQL보다 컴파일 시점에 필드 오류를 확인하기 쉬운 구조입니다.

```java
QMember member = QMember.member;

return jpaQueryFactory
        .selectFrom(member)
        .fetch();
```

### 6-4. 조건 조회 구현

* 이름이 `김`으로 시작하는 회원만 조회하는 조건 조회를 구현했습니다.
* QueryDSL의 `startsWith()` 조건을 사용했습니다.

```java
return jpaQueryFactory
        .selectFrom(member)
        .where(member.name.startsWith("김"))
        .fetch();
```

### 6-5. 그룹 집계 조회

* 회원의 `grade`를 기준으로 그룹화하고, 등급별 회원 수를 조회했습니다.
* 집계 결과는 DTO로 반환하도록 구성했습니다.

```java
return jpaQueryFactory
        .select(new QMemberGroupDTO(member.grade, member.id.count()))
        .from(member)
        .groupBy(member.grade)
        .fetch();
```

### 6-6. BooleanBuilder 기반 동적 검색

* 검색 조건으로 `id`, `name`, `grade`를 받을 수 있도록 구성했습니다.
* 값이 있는 조건만 `BooleanBuilder`에 추가했습니다.
* 이를 통해 하나의 메서드에서 여러 검색 조합을 처리할 수 있습니다.

```java
BooleanBuilder builder = new BooleanBuilder();

if (id != null && !id.isEmpty()) {
    builder.and(member.id.eq(id));
}

if (name != null && !name.isEmpty()) {
    builder.and(member.name.contains(name));
}

if (grade != null && !grade.isEmpty()) {
    builder.and(member.grade.eq(grade));
}

return jpaQueryFactory
        .selectFrom(member)
        .where(builder)
        .fetch();
```

<br>

## 7. 테스트 및 검증

### 테스트 실행

```bash
./gradlew test
```

Windows 환경:

```bash
gradlew.bat test
```

### 주요 테스트 범위

* Spring Boot 애플리케이션 context 로드 여부 확인
* `MemberService`를 통한 회원 목록 조회 확인
* QueryDSL Repository 조회 결과 확인

### 수동 검증 범위

* QueryDSL 전체 조회 결과 확인
* 이름 prefix 조건 조회 확인
* grade별 회원 수 집계 결과 확인
* id, name, grade 조건 조합 검색 확인
* SQL 로그를 통해 실행 쿼리 확인

<br>

## 8. 개선 예정 사항

현재 프로젝트를 기준으로 앞으로 개선하면 좋은 사항입니다.

* Controller 또는 API 계층 추가
* 검색 조건을 요청 파라미터로 받는 API 구현
* QueryDSL 조회 결과를 DTO 응답으로 통일
* 페이징 및 정렬 기능 추가
* 테스트 데이터 SQL 추가
* QueryDSL generated source 관리 방식 정리
* 동적 검색 테스트 코드 보강
* 조건별 쿼리 결과 비교 문서화

<br>

## 9. 참고 사항

### 프로젝트 형태

* 프로젝트 형태: 개인 학습 프로젝트
* 주제: JPA + QueryDSL 조회 실습
* 주요 목적: 타입 안전한 쿼리, 동적 검색, 그룹 집계 학습

### 담당 기능

* QueryDSL 설정 구성
* Custom Repository 작성
* QueryDSL 조회 로직 구현
* 동적 조건 검색 구현
* 그룹 집계 DTO 조회 구현
* Service 테스트 작성

### 외부 리소스

* Spring Boot
* Spring Data JPA
* QueryDSL
* Hibernate
* MySQL
* Gradle

### 라이선스

* 별도 라이선스가 명시되어 있지 않습니다.
