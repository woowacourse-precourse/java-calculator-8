## 기능 요구사항

### 입력

- "덧셈할 문자열을 입력해 주세요." 메시지 출력
- 사용자로부터 문자열 입력 받기

### 출력

- "결과 : {숫자}" 형식으로 결과 출력

### 구분자 처리

- **기본 구분자**: 쉼표(`,`), 콜론(`:`)
    - 한 문자열 내에서 동시 사용 가능
    - 예: `"1,2:3"` → 결과: 6
- **커스텀 구분자**: `//`와 `\n` 사이의 문자를 구분자로 지정
    - 형식: `"//{구분자}\n{숫자}"`
    - 예: `"//;\n1;2;3"` → 결과: 6
    - 커스텀 구분자와 기본 구분자 혼합 사용 가능

### 예외 처리

- **빈 문자열 입력 시 0 반환** (얼리 리턴)
    - 사용자가 아무것도 입력하지 않고 엔터만 누른 경우

#### 형식 오류 (`InputFormatValidator`)

다음 경우 `IllegalArgumentException` 발생:

- 커스텀 구분자 형식에 `\n`이 없는 경우 (예: `"//;"`)
- 구분자가 비어있는 경우 (예: `"//\n1,2"`)
- 숫자 부분이 비어있는 경우 (예: `"//;\n"`)

#### 유효성 오류 (`InputValidator`)

다음 경우 `IllegalArgumentException` 발생:

- 양의 정수가 아닌 경우 (음수, 0, 실수 등)
- 공백만 있는 경우
- 숫자 형식이 아닌 경우 (문자열 등)

---

## 기능 목록

### 1. 입력 처리 (`Application`)

- [ ] 입력 안내 메시지 출력
- [ ] 사용자 입력 받기
- [ ] 빈 문자열 입력 시 0 출력 후 종료 (얼리 리턴)
- [ ] 예외 발생 시 `IllegalArgumentException` 전파

### 2. 입력 형식 검증 (`InputFormatValidator`)

- [ ] 커스텀 구분자 형식 감지 (`//`로 시작 여부 확인)
- [ ] `\n` 존재 여부 검증
- [ ] 입력값 공백 여부 검증
- [ ] 형식 오류 시 명확한 메시지와 함께 예외 발생

### 3. 구분자 파싱 (`DelimiterParser`)

- [ ] 기본 구분자 처리 (`,`, `:`)
- [ ] 커스텀 구분자 추출
- [ ] 숫자 문자열 추출
- [ ] 정규식 특수문자 이스케이프 처리
- [ ] 기본 구분자와 커스텀 구분자 결합
- [ ] 파싱 결과 `ParsedInput` 반환

### 4. 숫자 유효성 검증 (`InputValidator`)

- [ ] 각 숫자의 공백 여부 검증
- [ ] 정수 형식 검증
- [ ] 양수 검증
- [ ] 유효하지 않은 값 발견 시 명확한 메시지와 함께 예외 발생

### 5. 계산 수행 (`StringCalculator`)

- [ ] 구분자로 문자열 분리
- [ ] 유효성 검증 수행
- [ ] 숫자 합계 계산
- [ ] 결과 반환

### 6. 결과 출력 (`Application`)

- [ ] "결과 : {숫자}" 형식으로 출력

---

## 클래스 구조

```
calculator/
├── Application.java           # 진입점 및 흐름 제어
├── InputFormatValidator.java  # 입력 형식 검증
├── DelimiterParser.java       # 구분자 파싱
├── InputValidator.java        # 숫자 유효성 검증
├── StringCalculator.java      # 핵심 계산 로직
└── ParsedInput.java           # 파싱 결과 DTO
```

### 클래스별 책임

| 클래스                    | 책임                         |
|------------------------|----------------------------|
| `Application`          | 입출력 처리, 전체 흐름 제어           |
| `InputFormatValidator` | 입력 형식 검증                   |
| `DelimiterParser`      | 구분자 추출 및 문자열 파싱            |
| `InputValidator`       | 숫자 값 유효성 검증                |
| `StringCalculator`     | 계산 프로세스 합계 산출              |
| `ParsedInput`          | 구분자와 숫자 문자열을 담는 불변 데이터 클래스 |

---

## 처리 흐름

```
입력 (Application)
  ↓
빈 문자열 체크 (얼리 리턴)
  ↓
형식 검증 (InputFormatValidator)
  ↓
파싱 (DelimiterParser)
  ↓
유효성 검증 (InputValidator)
  ↓
계산 (StringCalculator)
  ↓
출력 (Application)
```
