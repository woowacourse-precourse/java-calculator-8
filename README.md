# java-calculator-precourse

## 기능 요구 사항

- 사용자 입력 받는 기능
  - `Console.readLine()`을 사용
  - 입력 유효성 검사
    - `if` 커스텀 구분자가 있는 경우
      - `//{custom_separator}\n{number}{custom_separator}{number}{custom_separator}{number` 형식으로 들어와야 한다.
    - `else` 커스텀 구분자가 없는 경우
      - 기본적으로 `,`와 `:`를 입력할 수 있다.
    - `IllegalArgumentException`을 발생시키고 어플리케이션을 종료한다.
- 출력 기능

  - 결과 출력 기능
    - `결과 : {result}` 형식으로 출력한다.

- 입력 문자열 파싱 기능

  - 입력 문자열을 구분자로 하여금 파싱한다.

- 더하기 기능
  - 배열을 받아서 더한다.

## 비기능 요구사항

- java style guide와 angular git commit message 규칙을 따른다.
- 프로그램 종료시 `System.exit()`를 호출하지 않는다.
- `build.gradle` 파일을 수정하지 않는다.
