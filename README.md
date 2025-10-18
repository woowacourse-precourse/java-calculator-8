# java-calculator-precourse

---
구현할 기능 목록

- [ ] 기본 구분자를 사용해 문자열에서 숫자를 골라내 합을 구한다
    - [ ] 숫자가 없다면 0을 반환한다
- [ ] 커스텀 구분자를 지정할 수 있다
- [ ] 적절한 입력이 아닐 경우 `IllegalArgumentException` 을 발생시킨다
    - [ ] 음수가 포함되면 `IllegalArgumentException` 예외를 발생시킨다
    - [ ] 커스텀 구분자를 표시하는 `//` 와 `\n` 사이에 문자 이외의 것(문자열, 숫자 등)이 위치한다면 `IllegalArgumentException` 예외를 발생시킨다
- [ ] 프로그램은 사용자로부터 입력을 받고 출력을 할 수 있다

## 도메인 모델링

### 1. 요구사항 분석 및 이해
- `StringCalculator` 는 사용자로부터 문자열을 입력 받고 양수를 찾아 더한 값을 반환하는 서비스 객체이다
- 구분자는 `,` 와 `:` 을 기본 구분자로 가진다
- 구분자는 `//` 와 `\n` 사이의 문자를 커스텀 구분자로 가진다
- 잘못된 입력에는 `IllegalArgumentException` 을 발생시키고 프로그램을 종료시킨다

### 2. 핵심 개념 식별
- `StringCalculator` : 더한 값을 출력하는 서비스 객체이다
- `StringParser` : 받은 문자열을 파싱해 원하는 값을 얻는 작업 수행한다
- `Delimiters` : 기본 구분자와 커스텀 구분자를 가지고 구분자를 이용해 문자열을 다룬다
- `ExtractedNumbers` : 추출된 양수들을 가지고 검증, 더하는 객체이다

### 3. 관계와 상호작용 정의, 연결 고리 찾기
- `StringCalculator` 는 `StringParser` 에게 문자열 파싱을 요청한다
- `StringParser` 는 요청 받은 문자열에서 `Delimiters` 를 추가하고 그걸 토대로 `ExtractedNumbers` 를 생성한다
- `ExtractedNumbers` 는 자신이 가진 숫자들이 양수인지 체크하고 음수일 경우 예외처리한다
- `StringCalculator` 는 `ExtractedNumbers` 에게 합을 요청한다

### 4. 속성 및 행위 구체화
- `StringCalculator`
    - 책임

      서비스 객체, 기능 동작 흐름을 제일 상부에서 제어, 서비스 진입점
    - 행위

      `add()` : 문자열 덧셈 작업 실행

- `StringParser`
    - 책임

      문자열 파싱 작업을 수행, Delimiters 와 ExtractedNumbers 와 협력
    - 행위

      `parse()`
      `Delimiters 를 생성, 이때 커스텀 구분자도 정의, 커스텀 구분자 지정 문자열 제거`
      `delimiters 에게 숫자 부분만 파싱하도록 요청, 숫자와 구분자들로 이루어진 문자열`
      `delimiters 에게 가지고 있는 구분자를 통해 숫자들(문자)을 반환 받음`
      `문자열로 이루어진 숫자들을 숫자로 변환`
      `ExtractedNumbers 객체 생성`

- `Delimiters`
    - 책임

      커스텀 구분자를 파악하고 문자열을 구분자를 이용해 알맞게 가공

    - 행위
      `커스텀 구분자를 찾고 검증, 구분자 목록 생성`
      `문자열에서 구분자 표시 부분을 제거`
      `문자열에서 구분자를 이용해 숫자 값 반환`

- `ExtractedNumbers`
    - 책임

      숫자들이 적절한지 검증하고 생성, 숫자들의 합을 더해 반환

    - 행위
      `생성 시 숫자들 검증`
      `숫자들 합 반환`