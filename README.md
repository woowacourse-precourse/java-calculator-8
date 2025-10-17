# 문자열 덧셈 계산기

## 기능 목록
- [ ] 빈 문자열 또는 공백 입력이면 `0`을 반환한다.
- [ ] 기본 구분자 `,` 또는 `:`로 분리된 숫자들을 모두 더한다.
- [ ] 커스텀 구분자 형식 `//{구분자}\n{숫자들}`을 지원한다(구분자 1문자).
- [ ] 숫자가 아닌 값, 빈 토큰, 음수가 포함되면 `IllegalArgumentException`을 발생시킨다.
- [ ] 합계를 `결과 : {정수}` 형식으로 출력한다.
- [ ] 예외 발생 시 `[ERROR] {메시지}`를 출력하고 종료한다(`System.exit()` 금지).

## 실행 방법
- Java 21 확인: `java -version`
- 테스트: mac/Linux `./gradlew clean test`, Windows `gradlew.bat clean test`

## 커밋 컨벤션(AngularJS)
- `docs(readme): ...`
- `test(calculator): ...`
- `feat(app): ...`
- `feat(calculator): ...`
- `refactor(parser): ...`
