# java-calculator-precourse

입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.

## 기능 목록

### 입출력

- 사용자 입력
- 입력 메세지 출력
- 계산 결과 출력

### 계산

- 기본 구분자 쉼표(,) 또는 콜론(:) 처리
- 커스텀 구분자 
  - 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자
  - ex ) "//;\n1;2;3"과 같이 값을 입력할 경우 커스텀 구분자는 세미콜론(;)이며, 결과 값은 6이 반환

### 예외

- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시키며 애플리케이션 종료
- 음수는 입력 불가
- 기본 구분자와 커스텀 구분자 외의 특수문자


## 사용 라이브러리
- `camp.nextstep.edu.missionutils`에서 제공하는 Console API를 사용
- 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 활용

