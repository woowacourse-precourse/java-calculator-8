# 문자열 덧셈 계산기 (MVC 리팩토링)

## TODO (기능 목록)
- [ ] 기본 구분자(`,` `:`)로 숫자 합산
- [ ] 커스텀 구분자 지원 `//x\n` 형식만 허용(단일 문자)
- [ ] 커스텀 구분자 숫자 금지 및 형식 검증 실패 시 예외
- [ ] 연속 구분자 허용 시 빈 토큰은 0으로 처리
- [ ] 숫자 외 문자가 포함되면 `IllegalArgumentException` 발생 후 종료
- [ ] 입출력 형식 준수: 프롬프트/결과 출력
- [ ] JDK 21, `Application.main()` 시작점 유지
- [ ] 외부 라이브러리 금지, `missionutils` Console 사용
- [ ] `System.exit()` 사용 금지

## 커밋 컨벤션
- feat: 신규 기능
- fix: 버그 수정
- refactor: 리팩토링 (기능 변화 없음)
- test: 테스트 추가/수정
- docs: 문서 변경

## 실행 예시
입력: `1,2:3` → 출력: `결과 : 6`

## MVC 동작 로직
1) `Application.main`이 컨트롤러 실행을 시작한다.
2) `CalculatorController`는 다음 순서로 동작한다.
   - 안내 문구 출력 (`OutputView`)
   - 사용자 입력 읽기 (`InputView`)
   - 합계 계산 (`StringCalculator`)
   - 결과 출력 (`OutputView`)
3) 예외가 발생하면 테스트에서 `IllegalArgumentException`을 검증한다.

## 추가 테스트 아이디어
- 빈 문자열 입력: `""` → `결과 : 0`
- 연속 구분자: `",,,"` → `결과 : 0`
- 커스텀 구분자: `"//;\n1;2;3"` → `결과 : 6`
- 연속 숫자 `"//;\n10;20;30"` → `결과 : 60`
