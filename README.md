# java-calculator-precourse

## 기능 요구사항

---

- 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달하는 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
    - 예: "" => 0, "1,2" => 3, "1,2,3" => 6, "1,2:3" => 6
- 앞의 기본 구분자(쉼표, 콜론) 외에 커스텀 구분자를 지정할 수 있다. 커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.
    - 예를 들어 "//;\n1;2;3"과 같이 값을 입력할 경우 커스텀 구분자는 세미콜론(;)이며, 결과 값은 6이 반환되어야 한다.
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.


## 구현 기능
1. 프롬프트 출력 기능
2. 문자열 입력 기능
3. 입력값 검증 기능
4. 기본/커스텀 구분자 구분 기능
5. 문자열 분리 기능
6. 덧셈 기능
7. 결과 출력 기능

## 예외처리

1. 빈 문자열이 아닌데 구분자 기준으로 분리한 결과가 비어 있는 경우 예외 발생
2. 커스텀 구분자 선언 형식이 잘못된 경우 예외 발생 (`//<구분자>\n` 형식이 아닐 때)
3. 커스텀 구분자가 1자 이상이거나 비어 있는 경우 예외 발생
4. 후행 구분자 또는 빈 토큰이 존재하는 경우 예외 발생 (예: `1,`)
5. 음수 또는 0이 포함된 경우 예외 발생
6. 숫자가 아닌 값이 포함된 경우 예외 발생

## 클래스 역할 정리

| 클래스 | 역할                                       |
|--------|------------------------------------------|
| CalculatorController | 프로그램 전체 실행 흐름 제어|
| InputView | 사용자로부터 문자열을 입력받는 콘솔 입출력 담당|
| OutputView | 계산 결과 또는 에러 메시지를 콘솔에 출력|
| ExpressionCalculator | 문자열 계산 과정의 진입점|
| StringAddCalculator | 입력값 검증 → 구분자 해석 → 분리 → 합산까지 전체 계산 프로세스 관리|
| DelimiterResolver | 기본/커스텀 구분자 여부 판단 및 구분자 추출|
| DelimiterPolicy (Default / Custom) | 문자열을 어떤 방식으로 분리할지 정책 정의|
| SplitPlan | 구분자와 숫자 본문 정보를 보관하는 객체|
| StringSplitter | 구분자 정책에 따라 문자열을 실제 토큰 리스트로 분리|
| Operands | 분리된 숫자 토큰을 일급 컬렉션으로 관리, 덧셈 연산 처리|
| CalculatorConstant / DelimiterConstant / UiMessage | 상수 및 UI 메시지 정의|
| CalculatorAppConfig | Calculator 인스턴스 생성 및 의존성 설정|

## 구조

```
src
└─ main
   └─ java
      └─ calculator
         ├─ common
         │  ├─ config
         │  │  └─ CalculatorAppConfig.java
         │  └─ constant
         │     ├─ CalculatorConstant.java
         │     ├─ DelimiterConstant.java
         │     └─ UiMessage.java
         │
         ├─ controller
         │  └─ CalculatorController.java
         │
         ├─ model
         │  │
         │  ├─ service
         │  │  ├─ ExpressionCalculator.java
         │  │  ├─ StringAddCalculator.java
         │  │
         │  ├─ delimiter
         │  │  ├─ CustomDelimiterPolicy.java
         │  │  ├─ DefaultDelimiterPolicy.java
         │  │  ├─ DelimiterPolicy.java
         │  │  └─ DelimiterResolver.java
         │  │
         │  ├─ splitter
         │  │  ├─ SplitPlan.java
         │  │  └─ StringSplitter.java
         │  │
         │  └─ value
         │     └─ Operands.java
         │
         └─ view
            ├─ InputView.java
            └─ OutputView.java
```
