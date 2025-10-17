# java-calculator-precourse

---
## 구현할 기능 목록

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
- `StringParser` : 받은 문자열을 파싱해 커스텀 구분자를 정의하고 양수를 추출한다
- `Delimiters` : 기본 구분자와 커스텀 구분자를 가진다
- `ExtractedNumbers` : 추출된 양수들을 가지고 검증, 더하는 객체이다

### 3. 관계와 상호작용 정의, 연결 고리 찾기
- `StringCalculator` 는 `StringParser` 에게 문자열 파싱을 요청한다
- `StringParser` 는 요청 받은 문자열에서 `Delimiters` 를 추가하고 그걸 토대로 `ExtractedNumbers` 를 생성한다
- `ExtractedNumbers` 는 자신이 가진 숫자들이 양수인지 체크하고 음수일 경우 예외처리한다
- `StringCalculator` 는 `ExtractedNumbers` 에게 합을 요청한다

### 4. 속성 및 행위 구체화
- `StringCalculator`
    - 책임

      문자열 덧셈 기능을 제공하는 객체
    - 행위
  
      `add()` : 문자열 덧셈 작업 실행
    - 속성
- `StringParser`
    - 책임
  
      문자열을 파싱해 커스텀 구분자를 찾고 숫자를 파싱한다
    - 행위
  
      `parse()`
      `parseDelimiters()`
      `splitByDelimiters()`
    - 속성
- `Delimiters`
    - 책임
  
      구분자들을 보관
    - 행위
    - 속성
  
      `delimiters` : 구분자들 리스트
- `ExtractedNumbers`
    - 책임
  
      숫자들을 보관하고 검증, 연산하는 객체
    - 행위
  
      `validateNoNegativeNumbers()`
  
      `sum()`
    - 속성
      `numbers` : 양수 숫자 리스트