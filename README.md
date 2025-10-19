# java-calculator-precourse

## 문자열 덧셈 계산기

> **입력한 문자열**에서 **숫자를 추출**하여 **더하는** 계산기

### 필요한 주요 기능

- **문자열 입력**
    - 문자열 입력 문구 출력
    - 문자열 입력 받기
- **문자열 해석**
    - 문자열에서 커스텀 구분자 유무 확인
    - 문자열에서 구분자와 숫자 분리
- **양수 검증**
    - 분리된 수가 양수인지 확인
- **숫자 합 계산**
    - 검증된 숫자를 합산
- **결과 출력**
    - 결과 문구 출력
    - 합산된 수 출력

### 클래스 설계

#### PositiveNumber

입력이 양수인지 검증하고 저장합니다.

- **멤버변수**
    - private final int number
- **생성자**
    - PositiveNumber(String text)
        - parseToInt 호출
        - validateIsPositive 호출
- **메서드**
    - **private int parseToInt(String text)**
        - 문자열을 숫자로 변환합니다.
        - 숫자가 아닐 경우 IllegalArgumentException를 발생시킵니다.
    - **private void validateIsPositive(int number)**: 양수가 아닐 시 예외를 발생시킵니다.
        - 양수가 아닐 경우 IllegalArgumentException를 발생시킵니다.

#### Parser

입력 받은 문자열을 구분자를 기준으로 분리하여 리스트로 반환합니다.

- **메서드**
    - **public List<PositiveNumber> parse(String inputString)**
        - 커스텀 구분자를 확인합니다.
        - inputString 앞부분이 `//(구분자)\n`패턴인지 확인합니다.
        - 문자열을 구분자 기준으로 분리합니다.
        - `PositiveNumber`리스트를 만들어서 반환합니다.

#### Calculator

입력, 계산, 출력의 전체 흐름을 담당합니다.

- **메서드**
    - **public void run()**: 계산기 프로그램을 시작합니다.
        - 문자열을 입력받습니다.
        - Parser을 통해 문자열을 파싱합니다.
        - 결과를 합산합니다.
        - 결과를 출력합니다.

### 예외 입력 케이스

- `""` (빈 입력)
- `"//;\n"` (커스텀 구분자만 있고 숫자는 없음)
- `null` (입력값이 null)
