# 문자열 덧셈 계산기

## 1) Spec Sync — 규칙 요약

| 항목 | 규칙 | 예시 | 예외/메시지 | 비고 |
|---|---|---|---|---|
| 기본 구분자 | `,` 또는 `:` | `"1,2:3" → 6` | - | - |
| 커스텀 구분자 | 입력 앞 `//<d>\n` (한 글자) | `"//;\n1;2;3" → 6` | `[형식오류] 커스텀 구분자 형식: //<d>\n` | 멀티문자 불가 |
| 빈 입력 | 빈 문자열은 0 | `"" → 0` | - | 공백 `"  "`은 trim 후 빈 처리 |
| 숫자 | 0 이상 정수만 | `"0,1" → 1` | 음수 시 `IllegalArgumentException` + `[입력오류] 음수 금지: 0 이상 입력` | - |
| 형식 오류(비숫자) | 숫자만 입력 허용 | `"1,a"` | `IllegalArgumentException` + `[형식오류] 숫자만 입력: 'a'` |
| 형식 오류(구분자 배치) | 연속/말미 구분자 금지 | `"1,,2"`, `"1,"` | `IllegalArgumentException` + `[형식오류] 잘못된 구분자 배치` |
| 출력 | **"결과 : {합계}"** 출력 | 입력 `"1,2:3"` → 출력 `"결과 : 6"` | - |
| 입력 프롬프트 | 실행 시 1회 프롬프트 출력 | - | - | `"덧셈할 문자열을 입력해 주세요."` |

> 예시 칸의 값은 **계산 결과(정수)**만 표기합니다. 출력 문자열은 별도 ‘출력’ 행과 View 규격에서 관리합니다.

---

## 2) 아키텍처 — MVC-lite + Ports/Adapters

**역할/책임/금지**
- **Controller(App)**: 흐름만 담당(프롬프트→읽기→파싱→합산→포맷→쓰기). 예외는 전파.
- **Model**: 규칙/계산/검증(파싱, 양수 보장, 합산). I/O 의존 금지.
- **View**: 표현 규칙(정수→문자열). 콘솔 호출 금지.
- **Ports**: `InputPort#readLine()`, `OutputPort#writeLine(String)` — **인터페이스(계약)**.
- **Adapters**: MissionUtils Console을 감싼 실제 I/O 구현(입력: `Console.readLine()`, 출력: `System.out.println`).
- **금지**: Controller/View에 파싱·계산·정책 판단 넣지 않기. Model에서 콘솔 호출 금지.

Adapters (I/O 구현)
- MissionUtilsConsoleAdapter implements InputPort, OutputPort
    - 입력: camp.nextstep.edu.missionutils.Console.readLine()
    - 출력: System.out.println
    - 종료: 정상 흐름으로 main 종료

---

## 3) 기능 목록 (F-ID + GWT)

### F-1 (Model) 빈 문자열은 0을 반환
- GWT: Given `""` When 계산 Then `0`
- Edge: `"  "` → trim 후 빈 처리

### F-2 (Model) 기본 구분자(, :)로 분리해 합산
- GWT: `"1,2:3" → 6`
- Edge: 연속/말미 구분자 금지 → 예외

### F-3 (Model) 커스텀 구분자 `//<d>\n` 지원
- GWT: `"//;\n1;2;3" → 6`
- Edge: 형식 불일치 시 예외

### F-4 (Model) 음수 토큰 발견 시 예외
- GWT: `"1,-2,3" → IllegalArgumentException`
- Message: `[입력오류] 음수 금지: 0 이상 입력`

### F-5 (Model) 커스텀 구분자 형식 불일치 시 예외
- GWT: `"//\n1" → IllegalArgumentException`
- Message: `[형식오류] 커스텀 구분자 형식: //<d>\n`

### F-6 (View) 합계를 결과 문자열로 변환
- GWT: `6 → "결과 : 6"`

### F-7 (Controller) 흐름 오케스트레이션
- GWT: 입력 `"1,2:3"` → 출력 `"결과 : 6"` (Model+View에 위임)

### F-8 (Controller/View) 입력 전 프롬프트 출력
- GWT: Given 시작 When `run()` Then 출력 첫 줄은 `"덧셈할 문자열을 입력해 주세요."`

---

## 4) 예외 정책(결정표)

| 조건 | 결과 | 메시지(원인+조치) | 레이어 |
|---|---|---|---|
| 음수 토큰 존재 | `IllegalArgumentException` | `[입력오류] 음수 금지: 0 이상 입력` | Model |
| 커스텀 형식 불일치 | `IllegalArgumentException` | `[형식오류] 커스텀 구분자 형식: //<d>\n` | Model |
| 비숫자 토큰 포함 | `IllegalArgumentException` | `[형식오류] 숫자만 입력: '{token}'` | Model |
| 연속/말미 구분자 | `IllegalArgumentException` | `[형식오류] 잘못된 구분자 배치` | Model |

> 외부로 던지는 예외 타입은 항상 `java.lang.IllegalArgumentException`. 메시지는 위 규격을 따른다.

---

## 5) 테스트 계획 (T-ID, 레이어별)

### Model
| T-ID | 대상 | 시나리오 |
|---|---|---|
| T-1 | Parser | `"" -> []` (공백 포함) |
| T-2 | Parser | `"1,2:3" -> [1,2,3]` |
| T-3 | Parser | `"//;\n1;2;3" -> [1,2,3]` |
| T-4 | PositiveNumber | `-1 -> IllegalArgumentException + 메시지` |
| T-5 | Parser | `"//\n1" -> IllegalArgumentException + 메시지` |
| T-6 | Calculator | `[1,2,3] -> 6` |

### View
| T-ID | 대상 | 시나리오 |
|---|---|---|
| T-7 | MessageFormatter | `6 -> "결과 : 6"` |

### Controller (Stub/Spy)
| T-ID | 대상 | 시나리오 |
|---|---|---|
| T-8 | Controller | `InputStub("1,2:3")` → `OutputSpy`의 **마지막 줄**이 `"결과 : 6"` |
| T-9 | Controller | `ParserStub`이 예외 던지면 **전파**되고 출력 호출 없음 |
| T-11 | Controller | `run()` 호출 시 `OutputSpy.lines()`가 길이 **2**이며 `[0]="덧셈할 문자열을 입력해 주세요."`, `[1]="결과 : 6"` |

### Adapter (경계 통합 1건)
| T-ID | 대상 | 시나리오 |
|---|---|---|
| T-10 | MissionUtilsConsoleAdapter | 실제 `Console.readLine()` 래핑 1건 |

원칙: AAA, 한 테스트 한 개념, 메시지까지 검증. Model/View는 System I/O 없이 순수 테스트.

---

## 6) 구현/커밋 순서 (TDD)

1. `test(model.parser): 빈 입력은 0 처리 (T-1)`
2. `feat(model.parser): 빈 입력 0 로직 구현 (F-1)`
3. `test(model.parser): 기본 구분자 , : 파싱 (T-2)`
4. `feat(model.parser): 기본 구분자 파싱 구현 (F-2)`
5. `test(model.parser): 커스텀 //;\n 파싱 (T-3)`
6. `feat(model.parser): 커스텀 구분자 지원 (F-3)`
7. `refactor(model.parser): 토크나이저 추출/중복 제거`

8. `test(model.number): 음수 예외 메시지 (T-4)`
9. `feat(model.number): PositiveNumber 음수 금지 (F-4)`

10. `test(model.calculator): [1,2,3] -> 6 (T-6)`
11. `feat(model.calculator): 합산 로직 구현`

12. `test(view.formatter): 6을 "결과 : 6"으로 (T-7)`
13. `feat(view.formatter): MessageFormatter 구현 (F-6)`

14. `test(app.controller): 프롬프트 1회 출력 (T-11)`
15. `feat(app.controller): readLine 직전 프롬프트 출력 (F-8)`
16. `test(app.controller): happy path "결과 : 6" (T-8)`
17. `test(app.controller): 파서 예외 전파 시 출력 없음 (T-9)`
18. `feat(app.controller): 오케스트레이션 완성 (F-7)`

19. `test(io.adapter): Console.readLine 래핑 1건 (T-10)`
20. `feat(io.adapter): MissionUtils Console 어댑터 추가`

---

## 7) 제약/의존
	•	입력: camp.nextstep.edu.missionutils.Console.readLine()은 Adapter에서만 사용
	•	출력: System.out.println 사용(어댑터)
	•	종료: 정상 흐름으로 main 종료
	•	Model/View/Controller는 missionutils에 직접 의존 금지

⸻
