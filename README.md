# java-calculator-precourse

## 설계

### 기능 요구 사항

입력:

- 입력 안내문
- 사용자가 문자를 입력한다.
    - _사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되어야 한다._
        - 구분자와 양수로 구성된 문자열
- 커스텀 구분자를 추출한다.
    - _커스텀 구분자는 문자열 앞부분의 "`//`"와 "`\n`" 사이에 위치하는 문자를 커스텀 구분자로 사용한다._
    - `//` 만 있거나 `\n`만 있는 경우에는 `IllegalArgumentException` 오류 발생
- (커스텀 구분자를 통해) 숫자를 추출한다.

계산:

- 숫자를 더한다.

출력:

- 결과 안내문

예외:

- 입력값이 ""가 아닌 공백인 경우
- 입력값 중 음수값이 포함된 경우
- 커스텀 구분자를 인식하는 "`//`"와 "`\n`" 중 하나만 인식되는 경우
- 기타 입력값 오류 (구분자를 제외하고, 입력값 중 숫자가 아닌 값이 포함된 경우)

### 매직넘버

- 입력 안내
    - `INPUT_INFORMATION`
    - `OUTPUT_INFORMATION`
- 구분자 (쉼표, 콜론, 커스텀 구분자, 커스텀 구분자 인식 문자)
    - `REST_SEPARATOR`
    - `COLON_SEPARATOR`
    - `SEPARATOR_BEFORE_CUSTOM`
    - `SEPARATOR_AFTER_CUSTOM`
    - `SEPARATOR_AFTER_CUSTOM_FOR_REGEX`
    - `BEFORE_STRING_INDEX`
    - `AFTER_STRING_INDEX`

### 도메인

- `Calculator`