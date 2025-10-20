# java-calculator-precourse

## 구현할 기능 목록

### 1. 입출력 담당 클래스

#### `InputReader` 클래스
사용자 입력을 담당하는 클래스
- [x] `printInputMessage()` - "덧셈할 문자열을 입력해 주세요." 출력
- [x] `readInput()` - Console.readLine()으로 문자열 입력받기

#### `OutputWriter` 클래스
결과 출력을 담당하는 클래스
- [x] `printResult(double result)` - "결과 : {result}" 형식으로 출력
  - [x] 정수 결과는 소수점 없이 출력
  - [x] 소수 결과는 소수점 포함하여 출력

---

### 2. 문자열 파싱 및 변환 클래스

#### `StringParser` 클래스
구분자 추출, 문자열 분리, 숫자 변환을 담당
- [x] `hasCustomDelimiter(String input)` - "//"로 시작하는지 확인
- [x] `extractCustomDelimiter(String input)` - "//"와 "\n" 사이의 커스텀 구분자 추출
- [x] `removeDelimiterPrefix(String input)` - 커스텀 구분자 정의 부분 제거
- [x] `createDelimiterRegex(String customDelimiter)` - 기본 구분자(,,:)와 커스텀 구분자를 포함한 정규식 생성
- [x] `split(String input)` - 구분자로 문자열 분리하여 숫자 배열 반환
  - [x] 빈 문자열 필터링
  - [x] 각 토큰을 Double로 변환 (소수점 지원)

---

### 3. 검증 클래스

#### `Validator` 클래스
입력값 검증을 담당
- [x] `validateNotNull(String input)` - null 체크
- [x] `isEmpty(String input)` - 빈 문자열 체크 (true/false 반환)
- [x] `validateCustomDelimiterFormat(String input)` - 커스텀 구분자에 "\n" 포함 여부 확인
  - [x] 잘못된 형식 시 IllegalArgumentException
- [x] `validatePositive(double number)` - 양수 검증
  - [x] 음수일 경우 IllegalArgumentException
- [x] `validateDelimiterCharacter(String delimiter)` - 정규식 특수문자 검증
  - [x] 특수문자 사용 시 IllegalArgumentException

---

### 4. 계산 클래스

#### `Calculator` 클래스
계산 로직을 담당하는 도메인 핵심 클래스
- [x] `calculate(String input)` - 전체 계산 흐름 조율
  - [x] Validator로 null 체크
  - [x] 빈 문자열일 경우 0 반환
  - [x] 커스텀 구분자 형식 검증
  - [x] 커스텀 구분자 문자 검증 (정규식 특수문자)
  - [x] StringParser로 숫자 배열 변환
  - [x] 각 숫자에 대해 양수 검증
  - [x] 숫자 배열 합계 계산 및 반환 (double 타입)

---

### 5. 메인 애플리케이션

#### `Application` 클래스
전체 흐름을 조율하는 컨트롤러 역할
- [x] `main(String[] args)` - 프로그램 진입점
  - [x] InputReader로 입력 받기
  - [x] Calculator로 계산 수행
  - [x] OutputWriter로 결과 출력
  - [x] 예외 발생 시 애플리케이션 종료 (자연스럽게 종료)

---

## 객체지향 설계 원칙 적용

### 단일 책임 원칙 (SRP)
- **InputReader/OutputWriter**: 입출력 분리
- **StringParser**: 문자열 파싱 및 분리 전담
- **Validator**: 모든 검증 로직 집중
- **Calculator**: 계산 로직과 흐름 조율

### 의존성 최소화
- **StringParser**: Validator에 의존하지 않음 (추출만 담당)
- **Calculator**: Validator와 StringParser를 조합하여 흐름 제어

### 관심사의 분리
- **I/O 계층**: InputReader, OutputWriter
- **Domain 계층**: Calculator (비즈니스 로직)
- **Utility 계층**: StringParser, Validator (도메인 지원)

---

## 예외 상황 처리

### IllegalArgumentException 발생 케이스
- [x] 음수 입력
- [x] 숫자가 아닌 값 포함
- [x] 잘못된 커스텀 구분자 형식 ("//"로 시작하지만 "\n" 없음)
- [x] 정규식 특수문자를 커스텀 구분자로 사용
  - 특수문자: `.`, `*`, `+`, `?`, `^`, `$`, `(`, `)`, `[`, `]`, `{`, `}`, `|`, `\`

---

## 테스트 계획

### 구현 완료 테스트
- [x] 커스텀 구분자 사용: `"//;\n1"` → 1
- [x] 음수 예외: `"-1,2,3"` → IllegalArgumentException
- [x] 소수점 계산: `"1.4,2.1"` → 3.5
- [x] 소수점 혼합: `"1.5,2:3.34"` → 6.84
- [x] 커스텀 구분자 + 소수점: `"//;\n1.2;2.3;3"` → 6.5
- [x] 정규식 특수문자 예외: `"//.\n1.2.3"` → IllegalArgumentException