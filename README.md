# java-calculator-precourse

## 기능 요구 사항

입력:

- 입력 안내문
- 사용자가 문자를 입력한다.
    - _사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다._
        - 구분자와 양수로 구성된 문자열
- 커스텀 구분자를 추출한다.
    - _커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다._
    - // 만 있거나 \n만 있는 경우에는 IllegalArgumentException 오류 발생
- (커스텀 구분자를 통해) 숫자를 추출한다.
  계산:
- 숫자를 더한다.
- 숫자를 반환한다.
  출력:
- 결과를 출력한다.

## 매직넘버

- 입력 안내
    - INPUT_INFORMATION
    - OUTPUT_INFORMATION
- 구분자 (쉼표, 콜론, 커스텀 구분자, 커스텀 구분자 인식 문자)
    - REST_SEPARATOR
    - COLON_SEPARATOR
    - CUSTOM_SEPARATOR
    - SEPARATOR_BEFORE_CUSTOM
    - SEPARATOR_AFTER_CUSTOM

## 도메인

- 계산기