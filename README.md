# java-calculator-precourse: week_1

## TODOLIST

- [x] **StringCalculator 클래스 초기 설정**
    - [x] StringCalculator 생성
    - [x] TestStringCalculator 생성
- [x] **1차 test 케이스 작성**
    - [x] 빈 문자열 입력 시
    - [x] 음수 입력 시
    - [x] 숫자가 아닌 값 입력 시
    - [x] 숫자 하나 입력 시
    - [x] 쉼표 구분자 덧셈 시
    - [x] 콜론 구분자 덧셈 시
    - [x] 쉼표 콜론 구분자 덧셈 시
    - [x] 커스텀 구분자 덧셈 시
- [x] **기능구현**
    - [x] `basic inpurt`: 기본 입력
    - [x] `parsing by delimiter "," and ":"`: 기본 구분자 파싱
    - [x] `parsing by custom delimiter`: 커스텀 구분자 파싱
    - [x] `string add`: 문자열 덧셈 기능
    - [x] `check custom delimiter`: 커스텀 구분자 조건 검사 (인지, 아닌지)
- [x] **예외처리**
    - [x] "" 검사
    - [x] 길이 검사
    - [x] non-digit 검사
    - [x] int 오버플로우 검사 -> integer.parseInt 의 예외처리
    - [x] 커스텀 구분자 판별
- [x] **리팩토링**
    - [x] 파싱과 계산 클래스 기능 구분
    - [x] DTO 클래스 도입
    - [x] 원시값과 문자열 포장
    - [x] 일급 콜렉션 적용

## 고민거리

- 입력
    - 입력은 무조건 구분자와 양수로 구성된 문자열이라 가정
    - only 구분자도, 구분자or양수도 아닌 문자열은 검사할 필요 X
- int 오버플로우의 경우
    - 각각의 오퍼랜드 오버플로우 검사 -> 넘을 경우 에러처리
    - 계산 결과 또한 오버플로우 검사 -> 넘을 경우 에러처리
- 커스텀 구분자 입력 형식 에러처리
    - 기본은 //여기\n 인정
    - // 검사 -> \n 위치 찾기 -> 사이가 1 초과인 경우 -> 에러처리
- 커스텀 구분자가 입력된 경우의 구분자는
    - 기존구분자 + 커스텀 구분자 둘다 구분자로
- 커스텀 구분자에 문자열이 들어온 경우? (ex: `abc`)
    - `abc` 을 구분자로 두기 vs `a`, `b`, `c` 따로 구분자로 두기
    - 그냥 예외처리하기로 -> `커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.`

## Test.java

``` java
package calculator;

import java.util.ArrayList;
import java.util.List;

public class Tester {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    private static final List<String> allTests = new ArrayList<>();

    static {
        // basic
        allTests.add("");
        allTests.add("-1");
        allTests.add("aa");
        allTests.add("10");
        allTests.add("1,2,3");
        allTests.add("1:2:3");
        allTests.add("1,2:3");
        allTests.add("//;\\n1;2;3");

        // edge
        allTests.add("2147483647");
        allTests.add("-2147483648");
        allTests.add("2147483648");
        allTests.add("-2147483649");
        allTests.add("1, 2, 3");
        allTests.add("1,    2,     3");
        allTests.add(",1,2,3");
        allTests.add("1,2,3,");
        allTests.add(":1:2:3");
        allTests.add("1,2,3,,");
        allTests.add(",1");

        // Custom
        allTests.add("//asdf\\n1asdf2asdf3");
        allTests.add("//\\n123");
        allTests.add("// \\n1 2 3");
        allTests.add("//1\\n12131111111");
        allTests.add("//1\\n112131111111");
    }

    void run() {
        System.out.println("Test Start...");
        int i = 0;
        for (String input : allTests) {
            String output = "";

            System.out.println("TEST_" + i + ":");
            i++;
            try {
                System.out.println("      INPUT: \"" + input + "\"");
                System.out.println("     OUTPUT: " + ANSI_GREEN + Application.run(input) + ANSI_RESET);
            } catch (Exception e) {
                System.out.println("     OUTPUT: " + ANSI_RED + e + ANSI_RESET);
            }
        }
    }
}
```