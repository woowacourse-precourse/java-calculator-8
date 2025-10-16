# java-calculator-precourse

## ✅ 기능 목록

- [x] **기본 구분자 처리**
    - [x] 쉼표와 콜론을 모두 구분자로 사용하여 각 숫자의 합을 계산한다.
- [x] **커스텀 구분자 처리**
    - [x] `//`와 `\n` 사이의 문자를 커스텀 구분자로 사용하여 합을 계산한다.
- [x] **예외 처리**
    - [x] 입력 값에 음수가 포함될 경우 `IllegalArgumentException`을 발생시킨다.
    - [x] 입력 값에 숫자가 아닌 문자가 포함될 경우 `IllegalArgumentException`을 발생시킨다.
    - [x] 커스텀 문자열에 숫자가 포함될 경우 `IllegalArgumentException`을 발생시킨다.
    - [x] 숫자 입력 없이 구분자만 입력될 경우 `IllegalArgumentException`을 발생시킨다.
- [x] **입출력 처리**
    - [x] 사용자에게 입력을 요청하는 안내 문구를 출력한다.
    - [x] `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 통해 사용자 입력을 받는다.
    - [x] 최종 계산 결과를 형식에 맞게 출력한다.
<br>

## 🔄 실행 흐름

1.  **프로그램 시작**
2.  "덧셈할 문자열을 입력해 주세요." 안내 문구 출력
3.  사용자가 문자열 입력
4.  입력된 문자열 분석
    - **커스텀 구분자 확인**: 문자열이 `//`와 `\n`으로 시작하는지 확인하고, 맞다면 해당 문자를 구분자로 설정한다.
    - **기본 구분자 사용**: 커스텀 구분자가 없는 경우, 쉼표(`,`)와 콜론(`:`)을 기본 구분자로 사용한다.
5.  구분자를 기준으로 문자열을 분리하여 숫자 문자열 배열 생성
6.  각 숫자 문자열에 대해 유효성 검증
    - **음수 확인**: 음수일 경우 `IllegalArgumentException` 발생 후 애플리케이션 종료
    - **숫자 형식 확인**: 정수 형태가 아닐 경우 `IllegalArgumentException` 발생 후 애플리케이션 종료
7.  유효성 검증을 통과한 숫자들의 합 계산
8.  "결과 : [계산된 값]" 형식으로 결과 출력
9.  애플리케이션 정상 종료

<br>

## 💻 프로그래밍 요구 사항

- JDK 21 버전에서 실행 가능해야 한다.
- `Application.main()`에서 프로그램을 시작한다.
- `build.gradle` 파일은 변경하지 않는다.
- `camp.nextstep.edu.missionutils` 라이브러리 외 외부 라이브러리를 사용하지 않는다.
- `System.exit()`를 호출하지 않는다.
- 제공된 파일 및 패키지 구조를 변경하지 않는다.
- Google Java Style Guide를 준수하여 코드를 작성한다.

<br>

## ✍️ 커밋 메시지 규칙

- AngularJS Git Commit Message Conventions를 따른다.

- **커밋 메시지 구조**

  ```
  type: subject

  body (optional)

  footer (optional)
  ```

- **Type 종류**

    - `feat`: 새로운 기능 추가
    - `fix`: 버그 수정
    - `docs`: 문서 수정
    - `style`: 코드 포맷팅, 세미콜론 누락 등 (코드 변경이 없는 경우)
    - `refactor`: 코드 리팩토링
    - `test`: 테스트 코드 추가/수정
    - `chore`: 빌드 업무 수정, 패키지 매니저 수정 등

- **예시**

  ```
  feat: 쉼표 구분자로 숫자 덧셈 기능 구현
  ```