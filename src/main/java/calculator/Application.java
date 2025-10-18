package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application {
    /**
     * 입력 및 기능 요구사항 :
     * - 구분자와 양수로 구성된 문자열
     * - 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.
     *
     * 분명 구분자와 양수가로 구분된다고 했었는데
     * 테스트 코드에서 음수 부호가 나오면 -> 잘못된 코드
     * 입력값이 모두 0일 때도 잘못된 케이스
     *
     * 구분자를 양수(0~9)로 생성하지는 않을 것 - 그렇지 않으면 [구분자와 양수] 라는 표현에 문제 발생함

     * 1. 0이 첫번째 자리인지 (01, 001, 0001 등) -> 불가능한 케이스 : 자연수의 형식을 따르지 않음
     * 2. 0만 나온다든지 (0, 00, 000,,,) -> 0만 있으면 불가능, (0, 1, 2) 등 0이 있어도 합산 양수면 가능
     * 3. -1처럼 숫자로 변환될 수 있는데 음수로 인식되어 Illegal로 인식할 것인지
     * 4. -1 / -01 / 0.0001 등 소수, 음수, 0으로 시작하는 숫자 변환 모두 고려 필요
     * 5. 아예 빈 문자열 입력은 잘못된 입력 형식
     */

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        /** Step 1 : 한 줄 입력받기 */
        System.out.println("덧셈할 문자열을 입력해 주세요 >> ");
        String input = Console.readLine();

        // System.out.println("입력한 문자열 : [" + input + "]");

        /** Step 2 : 커스텀 구분자 확인 */
        List<String> divisors = getDivisors(input);

        /** Step 3 : 구분자 리스트 기반 문자열 분할 */
        String[] tokens = split(input, divisors);

        /** Final : 분할된 문자열 기반 연산 처리 및 최종 결과 */

        // 빈 문자열 : 입력 형식에 맞지 않음
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력이 비어 있습니다.");
        }

        // 분할 결과가 비어 있음 → 구분자만 존재하는 잘못된 입력
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력이 비어 있습니다.");
        }

        // 구분자만 존재하는 입력
        if (tokens.length == 0) {
            throw new IllegalArgumentException("유효하지 않은 입력 형식입니다: " + input);
        }

        int sum = 0;
        boolean hasPositive = false; // 합산 가능한 자연수 존재 여부
        boolean allZero = true;      // 모든 값이 0인지 여부 확인

        for (String token : tokens) {
            // 숫자 형식 검사 : 음수, 소수, 0으로 시작하는 숫자 방지
            if (!token.matches("[1-9]\\d*|0")) { // 자연수 또는 0만 허용
                throw new IllegalArgumentException("잘못된 숫자 입력: " + token);
            }

            int num = Integer.parseInt(token);

            // 음수 방지 (정규식에서 이미 걸러지지만 안정성 위해 추가)
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }

            if (num > 0) {
                hasPositive = true;
                allZero = false;
            } else if (num == 0) {
                // 0이 존재하더라도 일단 allZero 유지
            }

            sum += num;
        }

        // 모든 숫자가 0이면 예외
        if (allZero) {
            throw new IllegalArgumentException("모든 피연산자가 0입니다.");
        }

        // 정상 출력
        System.out.println("결과 : " + sum);
    }

    /** Step 2 : 커스텀 구분자 생성 */
    public static List<String> getDivisors(String input) {
        List<String> divisors = new ArrayList<>();
        divisors.add(",");
        divisors.add(":");

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n"); // 테스트 코드 기반 입력 대응
            if (newlineIndex == -1) newlineIndex = input.indexOf("\n"); // 실제 개행 대응

            if (newlineIndex != -1) {
                String customDelimiter = input.substring(2, newlineIndex);

                // 커스텀 구분자가 비어있지 않고 기존 구분자와 겹치지 않을 때만 추가
                if (!customDelimiter.isEmpty() && !divisors.contains(customDelimiter)) {
                    divisors.add(customDelimiter);
                } else if (divisors.contains(customDelimiter)) {
                    System.out.println("기존 구분자(" + customDelimiter + ")는 이미 등록되어 있습니다.");
                }
            }
        }

        return divisors;
    }

    /** Step 3 : 구분자 리스트 기반으로 피연산자 분할 */
    public static String[] split(String input, List<String> divisors) {
        /** 기능 :
        * - getDivisors()로 구한 모든 구분자를 기준으로 문자열을 분할
        * - 커스텀 구분자 선언부(//...\n) 제거
        * - 구분자 사이의 공백 및 빈 토큰 제거
        */

        // 입력값이 비었으면 빈 배열 반환
        if (input == null || input.isEmpty()) {
            return new String[0];
        }

        // 커스텀 구분자 선언부 제거 (//...\n 형태)
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            if (newlineIndex == -1) newlineIndex = input.indexOf("\n");
            if (newlineIndex != -1) {
                input = input.substring(newlineIndex + 2);
            }
        }

        // 호출 시 실수로 구분자 리스트가 비었거나 null이면 기본 구분자만 추가
        if (divisors == null || divisors.isEmpty()) {
            divisors = new ArrayList<>();
            divisors.add(",");
            divisors.add(":");
    }

    // 정규식 결합 (모든 구분자를 OR(|)로 연결)
    String regex = divisors.stream() // 스트림 파이프라인 시작
            .map(Pattern::quote) // 특수문자를 메타문자로 인식하는 문제 해결한 안전한 문자 리터럴로 처리
            .collect(Collectors.joining("|")); // "\\Q,\\E|\\Q:\\E"

    // 분할 수행
    String[] tokens = input.split(regex);

    // 공백 및 빈 문자열 제거
    return Arrays.stream(tokens) // 스트림 파이프라인 시작, 뒤의 종단 연산(toArray)이 호출될 때 실제로 동작
        .map(String::trim) // 양끝 빈칸 삭제
            .filter(s -> !s.isEmpty()) // 공백만 남은 토큰(빈 문자열) 제거
            .toArray(String[]::new); // 최종 결과를 String[]로 반환
    }
}