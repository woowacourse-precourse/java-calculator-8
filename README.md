# java-calculator-precourse

## 구현할 기능 목록

### 1. 덧셈 안내문 출력

- 프로그램 시작 시 "덧셈할 문자열을 입력해 주세요." 출력

### 2. 문자열 입력받기

- 사용자가 콘솔에 숫자와 구분자(기본: 쉼표 `,`, 콜론 `:`)로 이루어진 문자열 입력
- 예시 입력: `1,2:3`

#### 2.1 커스텀 구분자 확인하기

- 입력값의 시작이 `//`로 시작하는 경우 커스텀 구분자를 사용
- `//` 부터 `\n`까지의 문자열을 커스텀 구분자로 등록
- 예시 입력: `//;\n1;2;3` → 커스텀 구분자 `;`
- 만약 문자열 끝까지 `\n`을 찾지 못하면 `IllegalArgumentException` 발생

#### 2.2 입력값 검증

- 입력값이 `null`인 경우 `IllegalArgumentException` 발생
- 커스텀 구분자가 잘못된 경우(`숫자, ',', ':', '-', '//', '\n' 포함`) `IllegalArgumentException` 발생
- 구분자와 숫자 외의 문자가 포함된 경우 `IllegalArgumentException` 발생

### 3. 계산 기능 구현하기

- 등록된 구분자를 기준으로 문자열을 분리하여 숫자로 변환
- 모든 숫자의 합을 계산
- 입력 문자열이 비어있으면 결과는 `0`
- 숫자가 아닌 값이 포함되어 있을 경우 `IllegalArgumentException` 발생

### 4. 결과 출력하기

- 합산 결과를 "결과 : "라는 안내문과 함께 콘솔에 출력
- 예시 출력: `결과 : 6`

### 5. 예외 처리

- 잘못된 입력값 처리
    - `null` 입력 → `IllegalArgumentException`
    - 유효하지 않은 구분자 포함 → `IllegalArgumentException`
    - 숫자가 아닌 값 포함 → `IllegalArgumentException`