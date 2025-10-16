# 🧮 1주차 미션 - 문자열 덧셈 계산기

## 📋 기능 목록

- [ ] 구분자를 통해 숫자를 추출하여 더하는 기능
    - [x] 입력값이 기본 지정자 `, or :` 와 `양수`로 구성된 문자열인지 검증
    - [ ] 구분자를 통해 `숫자를 추출하는` 기능 구현
    - [ ] 추출된 숫자를 `더하는 기능` 구현
- [ ] 커스텀 구분자 지정 기능
    - [ ] 입력값이 `커스텀 등록 문자열(//{char}\n)` + `구분자와 양수로 구성된 문자열`인지 검증
    - [ ] `커스텀 구분자 등록` 기능 구현
    - [ ] 커스텀 구분자를 적용하도록 덧셈 기능 수정
- [ ] 코드 리팩토링
    - [ ] `자바 코드 컨벤션`에 부합하도록 리팩토링

## 🔎 요구사항 점검

- [x] 기능을 구현하기 전 `기능 목록`을 작성하였는가?
- [ ] 프로그램 실행의 시작점은 `Application`의`main()`인가?
- [ ] 사용자가 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의`readLine()`을 활용했는가?
- [ ] `build.gradle` 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 `외부 라이브러리`는 사용하지 않았는가?
- [ ] 프로그램 종료 시 `System.exit()`를 호출하지 않았는가?
- [ ] [AngularJS Git Commit Message Conventions](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)에 맞춰
  `Commit Message`를 작성하였는가?
- [ ] [Java Style Guide](https://github.com/woowacourse/woowacourse-docs/tree/main/styleguide/java)에 맞춰 `자바 코드 컨벤션`을
  지켰는가?
- [ ] `JDK21`로 실행이 되는가?
- [ ] 구현한 기능은 `테스트 코드`를 통과하는가?
- [ ] 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되는가?