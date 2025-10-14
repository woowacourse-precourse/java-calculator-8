# java-calculator-precourse

> 입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.

### Functional Requirements
- 쉼표(`,`) 또는 콜론(`:`)으로 구분된 문자열의 합을 계산합니다.
- 커스텀 구분자를 지정할 수 있습니다. (`//;\n1;2;3` → 6)
- 잘못된 입력 시 `IllegalArgumentException` 발생.

### Execution Examples
| 입력             | 출력  |
|----------------|-----|
| `""`           | `0` |
| `"1,2:3"`      | `6` |
| `"//;\n1;2;3"` | `6` |

### Features

| # | Features | Descriptions                          | Status         | Commit / Issues |
|---|----------|:--------------------------------------|:---------------|-----------------|
| 1 | 기본 덧셈 기능 | 공백으로 구분된 숫자들을 더하여 합계를 계산              | 🤔 In Progress |                 |
| 2 | 기본 구분자   | , 와 :                                 | 🫥 Not Started |                 |
| 3 | 커스텀 구분자  | "//"와 "\n" 사이의 문자 하나                  | 🫥 Not Started |                 |
| 4 | 빈 문자열 입력 | 결과를 0으로 처리                            | 🫥 Not Started |                 |
| 5 | 숫자 외 입력  | IllegalArgumentException 발생 후 프로그램 종료 | 🫥 Not Started |                 |
| 6 | 음수 입력    | IllegalArgumentException 발생 후 프로그램 종료 | 🫥 Not Started |                 |
| 7 | 입출력      | 콘솔 입력 -> 합계 출력                        | 🫥 Not Started |                 |

### Test for TDD
| #  | Test Case     | Purpose / Behavior               | Input        | Expected Output            | Status         |
|----|---------------|:---------------------------------|:-------------|----------------------------|----------------|
| 1  | 기본 덧셈 (공백 구분) | 공백으로 구분된 숫자의 합을 계산               | `3 6`        | `9`                        | 🫥 Not Started |
| 2  | 빈 문자열 입력      | 빈 문자열이면 결과는 0                    | `0`          | `0`                        | 🫥 Not Started |
| 3  | 숫자 외 입력 예외    | 숫자 외의 값 입력 시 예외 발생               | `a 3`        | `IllegalArgumentException` | 🫥 Not Started |
| 4  | 음수 입력 예외      | 음수 입력 시 예외 발생                    | `3 -1`       | `IllegalArgumentException` | 🫥 Not Started |
| 5  | 쉼표 구분자 처리     | 쉼표(`,`)로 구분된 문자열의 합을 계산          | `1,2,3`      | `6`                        | 🫥 Not Started |
| 6  | 콜론 구분자 처리     | 콜론(`:`)으로 구분된 문자열의 합을 계산         | `1:2:3`      | `6`                        | 🫥 Not Started |
| 7  | 혼합 구분자 처리     | 쉼표와 콜론 혼합 입력을 지원                 | `1,2:3`      | `6`                        | 🫥 Not Started |
| 8  | 커스텀 구분자 처리    | `"//;\n1;2;3"` 입력 시 커스텀 구분자를 적용  | `//;\n1;2;3` | `6`                        | 🫥 Not Started |
| 9  | 잘못된 커스텀 구분자   | `"//;\n"` 등 잘못된 입력 시 예외 발생       | `//;\n`      | `IllegalArgumentException` | 🫥 Not Started |
| 10 | 입출력 결과 확인     | 콘솔 입력 `"1,2:3"` -> 출력 `"결과 : 6"` | -            | -                          | 🫥 Not Started |

