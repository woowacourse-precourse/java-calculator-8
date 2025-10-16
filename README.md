# java-calculator-precourse

우아한테크코스 프리코스 1주차 과제 “문자열 덧셈 계산기” 요구사항 정리 문서입니다.  
입력 문자열에서 숫자를 추출해 합을 계산하는 프로그램을 구현합니다.

---

## 프로그램 개요

- 입력: 구분자와 양수로 구성된 문자열
- 처리: 문자열 분리 → 숫자 변환/검증 → 합계 계산
- 출력: `결과 : <합계>`
- 예외: 잘못된 입력 시 `IllegalArgumentException` 발생 후 애플리케이션 종료

---

## 기능 세부 요구 사항

1. 기본 구분자 지원
    - 쉼표(`,`), 콜론(`:`)을 구분자로 사용
    - 예: `"" => 0`, `"1,2" => 3`, `"1,2,3" => 6`, `"1,2:3" => 6`

2. 커스텀 구분자 지원
    - 입력 앞부분의 `"//"`와 `"\n"` 사이의 단일 문자를 커스텀 구분자로 사용
    - 형식: `"//<구분자>\n<숫자들>"`
    - 예: `"//;\n1;2;3" => 6`

3. 기본 + 커스텀 구분자 동시 지원
    - 커스텀 구분자와 기본 구분자를 동시에 지원
    - 형식: `"//<구분자>\n<숫자들>"`
    - 예: `"//;\n1,2;3:4" => 6`

4. 숫자 규칙
    - 양수(0 포함)만 허용
    - 공백 입력(`""`)은 0 반환
    - 숫자 이외의 토큰, 음수, 잘못된 포맷은 예외 처리

5. 예외 처리
    - 다음 상황에서 `IllegalArgumentException` 발생
        - 음수 포함: `"1,-2,3"`
        - 숫자 외 문자 포함: `"1,a:3"`
        - 잘못된 커스텀 구분자 헤더: `"//;\r1;2"`

---

## 구현할 기능 목록 (Commit 단위)

### A. 입력 처리

- [ ] A1. 콘솔에서 한 줄 입력을 받는다. (프롬프트: `덧셈할 문자열을 입력해 주세요.`)
- [ ] A2. 빈 문자열(`""` 또는 공백만) 입력 시 0을 반환하도록 기본값을 적용한다.

### B. 구분자 파싱

- [ ] B1. 기본 구분자 `,`와 `:`를 인식한다.
- [ ] B2. 커스텀 구분자 헤더 형식 `"//<구분자>\\n"`을 인식하고, 단일 문자 구분자를 추출한다.
- [ ] B3. 커스텀 구분자와 기본 구분자 혼용 여부 정책을 결정하고 적용한다. 커스텀 + 기본 **동시 허용**

### C. 토큰화 및 숫자 변환

- [ ] C1. 최종 구분자 집합으로 입력 본문을 분리하여 토큰 배열을 생성한다.
- [ ] C2. 각 토큰을 정수로 변환한다. (선행/후행 공백 트리밍)
- [ ] C3. 0 이상(양수 포함 0)만 허용한다.

### D. 검증 및 예외 처리

- [ ] D1. 음수 발견 시 `IllegalArgumentException`을 발생시킨다. (메시지: `음수는 허용되지 않습니다: <값>`)
- [ ] D2. 숫자가 아닌 토큰이 존재하면 예외를 발생시킨다. (예: `1,a:3`)

### E. 계산 및 출력

- [ ] E1. 변환된 정수 리스트를 합산한다.
- [ ] E2. 출력 형식을 `결과 : <합계>`로 일관되게 출력한다.

---

### 디렉터리 구조

~~~
src/
├── main/
│   └── java/
│       └── calculator/
│           ├── io/
│           │   ├── ConsoleInput.java
│           │   ├── ConsoleOutput.java
│           │   ├── Input.java
│           │   └── Output.java
│           ├── number/
│           │   ├── NumberConverter.java
│           │   └── SumCalculator.java
│           ├── parser/
│           │   └── DelimiterParser.java
│           ├── service/
│           │   └── StringCalculator.java
│           ├── view/
│           │   ├── Prompt.java
│           │   └── ResultFormatter.java
│           ├── Application.java
│           └── AppRunner.java
└── test/
    └── java/
        └── calculator/
            ├── io/
            │   ├── ConsoleInputTest.java
            │   └── ConsoleOutputTest.java
            ├── number/
            │   ├── NumberConverterTest.java
            │   └── SumCalculatorTest.java
            ├── parser/
            │   └── DelimiterParserTest.java
            ├── service/
            │   ├── CustomDelimiterTest.java
            │   ├── DelimiterTest.java
            │   └── NegativeNumberTest.java
            ├── view/
            │   └── ResultFormatterTest.java
            └── ApplicationTest.java
~~~

