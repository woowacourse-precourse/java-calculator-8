package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;


public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.\n");
        String input = Console.readLine();
        long result = stringAdditionCalculator(input);
        System.out.println("결과 : "+result);
        Console.close();
    }

    // 문자열 덧셈 계산기 함수
    private static long stringAdditionCalculator(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력이 비어 있습니다.");
        }

        // 입력 포맷을 확인 후 구분자 설정 및 시작 지점 파악
        if (Character.isDigit(input.charAt(0))) { // 기본 구분자
            return calculateSum(List.of(',', ':'), input);
        } else if (input.matches("//.\\\\n.*")) { // 커스텀 구분자
            // 커스텀 구분자는 1개 문자이므로 구분자 인덱스는 2, 덧셈 기능 동작 시작 인덱스는 5
            return calculateSum(List.of(input.charAt(2)), input.substring(5));
        } else {
            throw new IllegalArgumentException("입력 형식이 잘못되었습니다.");
        }
    }

    // 덧셈 기능 함수
    private static long calculateSum(List<Character> delimiters, String numberString) {
        if(delimiters == null || delimiters.isEmpty()) {
            throw new IllegalArgumentException("가능한 구분자가 비어있습니다.");
        }
        if(numberString == null || numberString.isEmpty()) {
            throw new IllegalArgumentException("파싱할 문자열이 비어있습니다.");
        }

        long sum = 0L;
        StringBuilder current = new StringBuilder(); //

        for (int i = 0; i < numberString.length(); i++) {
            char c = numberString.charAt(i); // numberString의 문자를 하나씩 탐색
            if (delimiters.contains(c)) { // c가 구분자인 경우
                sum += requirePositiveLong(current); // current의 값을 파싱해 sum에 더함
                current.setLength(0); // current 초기화
            } else if (Character.isDigit(c)) { // c가 구분자가 아닌 숫자라면 누적
                current.append(c); // current에 붙이기
            } else {
                throw new IllegalArgumentException("구분자 외의 문자는 숫자여야 합니다.");
            }
        }
        // 남아있는 current를 처리
        sum += requirePositiveLong(current);
        return sum;
    }

    // 숫자가 양수임을 검증, 누적 문자열을 Long으로 파싱한 값을 반환
    private static long requirePositiveLong(StringBuilder current) {
        if (current.isEmpty()) {
            return 0;
        }
        long num = Long.parseLong(current.toString());
        if (num <= 0) {
            throw new IllegalArgumentException("양수만 입력 가능합니다.");
        }
        return num;
    }
}
