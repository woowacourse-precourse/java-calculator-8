# 문자열 덧셈 계산기

## 1. 구현 의도 및 설계 방향

1. 단일 책임 원칙(SRP)

- `StringAddService`: 문자열 입력 검증 및 파싱 담당
- `Calculator`: 숫자 리스트의 실제 합산 및 검증 담당
- 각 클래스가 “하나의 역할만 수행”하도록 명확히 분리

2. 방어적 프로그래밍

- 잘못된 입력(null, 빈 문자열, 음수, 잘못된 구분자 등)에 대해 명시적으로 예외 발생
- 오버플로우 발생 시 `Math.addExact`를 사용해 안정적으로 검출

3. TDD 기반 개발

- 모든 기능을 테스트 코드 우선 작성 (Red → Green → Refactor) 으로 구현
- `StringAddServiceTest`, `CalculatorTest`를 통해 정상/예외 케이스 전부 검증

---

## 2. 왜 TDD인가?

- 이번 과제는 **모든 기능을 테스트 코드로 먼저 정의한 뒤 구현하는 TDD(Test-Driven Development)** 방식으로 진행했습니다.
- 테스트를 먼저 작성하여 **요구사항의 경계를 명확히 하고**, 예외 상황(음수, 공백, 오버플로우 등)을 **사전에 설계**했습니다.
- 또한 테스트가 **명세서 역할**을 하여 리팩토링 시 동작이 깨지지 않음을 빠르게 검증할 수 있었고,
- 결과적으로 “**안전하게 수정 가능한 코드**”를 만드는 데 집중할 수 있었습니다.

---

## 3. 구현 요구사항 체크리스트

### 1️⃣ 입력 처리

- [x] `"덧셈할 문자열을 입력해 주세요."` 문구 출력
- [x] 사용자로부터 문자열 입력 받기

---

### 2️⃣ 입력 검증

- [x] 사용자에게 받은 입력값이 `null` 또는 빈 문자열인 경우 0 반환
- [x] 숫자 외 문자가 포함된 경우 `IllegalArgumentException` 발생
- [x] 음수가 포함된 경우 `IllegalArgumentException` 발생
- [x] 허용되지 않은 구분자가 포함된 경우 `IllegalArgumentException` 발생
- [x] 입력 리스트 내 `null` 값 존재 시 예외 발생

---

### 3️⃣ 기본 구분자 처리

- [x] 쉼표(`,`) 또는 콜론(`:`)을 기준으로 문자열 분리
- [x] 분리된 숫자들을 정수로 변환
- [x] 변환된 숫자들의 합계를 계산
- [x] 구분자 사이의 공백(` `)은 자동 제거
- [x] 연속된 구분자(`,,` 등)로 생긴 빈 토큰은 무시 (미합산)

---

### 4️⃣ 커스텀 구분자 처리

- [x] `"//<구분자>\n"` 형식이 존재하는지 확인
- [x] 커스텀 구분자를 추출하여 파싱
- [x] 추출한 구분자 + 기본 구분자(`,`, `:`)를 함께 사용 가능
- [x] 커스텀 구분자가 여러 글자(`//***\n1***2***3`)인 경우 처리
- [x] 커스텀 구분자가 특수문자(`//.$.\n1.$.2.$.3`)인 경우 처리

---

### 5️⃣ 계산 로직

- [x] 파싱된 모든 숫자를 더하여 합계 계산
- [x] 덧셈 중 정수 오버플로우 발생 시 `IllegalStateException` 발생
- [x] 결과값 반환

---

### 6️⃣ 계산 시 예외 상황

- [x] 음수 입력 시 → `IllegalArgumentException`
- [x] 계산 입력 리스트 대신 `null` 입력 시 → `IllegalArgumentException`
- [x] 계산 입력 리스트 내 `null` 값 존재 시 → `IllegalArgumentException`
- [x] 숫자 외 문자가 포함된 경우 → `IllegalArgumentException`
- [x] 구분자만 입력된 경우 → `IllegalArgumentException`
- [x] 잘못된 커스텀 구분자 형식일 경우 → `IllegalArgumentException`
- [x] 합산 값이 정수 범위를 초과할 경우 → `IllegalStateException`
- [x] 연속된 구분자로 인한 빈 토큰 무시 (미합산)

---

### 7️⃣ 출력

- [x] 계산 결과를 `"결과 : <합계>"` 형태로 콘솔에 출력

---

### 추가 고려 사항

- [x] `Calculator` 도메인 객체에서 **음수, null, 오버플로우** 검증 수행
- [x] `StringAddService`는 **문자열 파싱 및 구분자 처리** 담당
- [x] 모든 로직은 **단위 테스트(JUnit5)** 기반 **TDD 방식**으로 검증 완료

---

## 4. 프로젝트 구조

```
└── src
    ├── main
    │   └── java
    │       └── calculator
    │           ├── Application.java
    │           ├── application
    │           │   └── StringAddService.java
    │           ├── common
    │           │   └── exception
    │           │       └── ExceptionMessage.java
    │           ├── domain
    │           │   └── Calculator.java
    │           └── presentation
    │               ├── CalculatorController.java
    │               └── view
    │                   ├── InputView.java
    │                   └── OutputView.java
    └── test
        └── java
            └── calculator
                ├── ApplicationTest.java
                ├── application
                │   └── StringAddServiceTest.java
                └── domain
                    └── CalculatorTest.java

```