# 문자열 덧셈 계산기

## 기능 요구사항
입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.

## 기능 목록 (체크리스트)

### 핵심 기능
- [x] 빈 문자열이면 0 반환
  - AC: `""` → `0`

- [x] 기본 구분자(쉼표, 콜론)로 분리 후 합산
  - AC: `"1,2"` → `3`
  - AC: `"1,2:3"` → `6`

- [x] 커스텀 구분자 단일 문자 지원
  - AC: `"//;\n1;2;3"` → `6`
  - AC: `"//|\n1|2|3"` → `6`

### 예외 처리
- [x] 양수만 허용, 음수 입력 시 예외
  - AC: `"-1,2"` → `IllegalArgumentException`

- [x] 비숫자 토큰 예외
  - AC: `"1,a"` → `IllegalArgumentException`

- [x] 잘못된 포맷 예외
  - AC: `"1,2,"` → `IllegalArgumentException` (끝에 구분자)
  - AC: `"1:"` → `IllegalArgumentException` (끝에 구분자)
  - AC: `"//;\n"` → `IllegalArgumentException` (피연산자 없음)

### 입출력
- [x] 출력 형식 준수
  - AC: 표준 출력 `"결과 : <합계>"` 정확히 일치

- [x] 콘솔 I/O로 입력 받기
  - AC: `camp.nextstep.edu.missionutils.Console.readLine()` 사용

### 코드 품질
- [x] 객체지향 9가지 규칙 준수
  - 메서드 들여쓰기 1단계
  - else 금지
  - 모든 원시값/문자열 포장
  - 한 줄에 점 하나
  - 축약 금지
  - 작은 엔티티
  - 인스턴스 변수 ≤ 3
  - 일급 컬렉션 사용
  - 게터/세터/프로퍼티 최소화

- [x] 모든 테스트 통과
  - AC: `./gradlew clean test` → `BUILD SUCCESSFUL`

---

## 테스트 케이스

| 분류 | 입력 예시 | 기대 출력 | 설명 |
|------|-----------|-----------|------|
| **정상 케이스** |
| 빈 문자열 | `""` | `0` | 빈 문자열은 0 반환 |
| 단일 숫자 | `"1"` | `1` | 구분자 없는 단일 숫자 |
| 쉼표 구분자 | `"1,2"` | `3` | 기본 구분자: 쉼표 |
| 콜론 구분자 | `"1:2:3"` | `6` | 기본 구분자: 콜론 |
| 혼합 구분자 | `"1,2:3"` | `6` | 쉼표와 콜론 혼합 |
| 커스텀 구분자(;) | `"//;\n1;2;3"` | `6` | 세미콜론 커스텀 구분자 |
| 커스텀 구분자(|) | `"//|\n1|2|3"` | `6` | 파이프 커스텀 구분자 |
| **경계 케이스** |
| 큰 숫자 | `"100,200,300"` | `600` | 여러 자릿수 |
| 0 포함 | `"0,1,2"` | `3` | 0은 유효한 양수 |
| **오류 케이스** |
| 음수 | `"-1,2"` | `IllegalArgumentException` | 음수 불가 |
| 비숫자 | `"1,a"` | `IllegalArgumentException` | 문자 포함 |
| 끝에 구분자 | `"1,2,"` | `IllegalArgumentException` | 구분자로 끝남 |
| 연속 구분자 | `"1,,2"` | `IllegalArgumentException` | 빈 토큰 |
| 커스텀 구분자 없음 | `"//;\n"` | `IllegalArgumentException` | 숫자 없음 |
| 잘못된 커스텀 포맷 | `"//\n1,2"` | `IllegalArgumentException` | 구분자 문자 누락 |

---

## 도메인 설계 (책임 주도 설계)

### 클래스 다이어그램 (레이어드 아키텍처)

```
[Application] - 실행 진입점
    |
    v
[CalculatorController] - 흐름 제어 레이어
    |
    +-- uses --> [InputView] - 입력 담당 (Presentation)
    +-- uses --> [OutputView] - 출력 담당 (Presentation)
    +-- uses --> [StringCalculatorService] - 비즈니스 로직 오케스트레이션
                    |
                    +-- uses --> [Expression] (VO: 원본 입력 문자열)
                    +-- uses --> [Delimiter] (VO: 구분자)
                    +-- uses --> [StringSplitter] (유틸: 문자열 분리)
                    +-- uses --> [Numbers] (일급 컬렉션: 숫자 목록)
```


### 책임 분배

| 클래스 | 레이어 | 책임 | 주요 메서드                                            |
|--------|--------|------|---------------------------------------------------|
| `Application` | Application | 프로그램 진입점 | `main()`                                          |
| `CalculatorController` | Controller | 전체 흐름 제어 (입력→계산→출력) | `run()`                                           |
| `InputView` | Presentation | 사용자 입력 받기 | `readExpression()`                                |
| `OutputView` | Presentation | 결과 출력 | `printResult(int)`                                |
| `StringCalculatorService` | Service | 계산 로직 오케스트레이션 | `calculate(String)`                               |
| `Expression` (VO) | Domain | 원본 입력 문자열 보관 | `getValue()`, `isEmpty()`, `hasCustomDelimiter()` |
| `Delimiter` (VO) | Domain | 구분자 정보 보관 및 추출 | `of(Expression)`, `getPattern()`                  |
| `Numbers` (일급 컬렉션) | Domain | 숫자 목록 관리 및 합산 | `sum()`                                           |
| `StringSplitter` | Utility | 문자열 분리 로직 | `split(Expression, Delimiter)`                    |

