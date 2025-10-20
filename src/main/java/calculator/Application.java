package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 개행 문자 처리
        input = input.replace("\\n", "\n");

        // 빈 문자열이면 0 출력
        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        // 커스텀 구분자 파싱
        char customDelimiter = StrCalculator.setCustomDelimiter(input);

        // 본문 추출
        String body = input;
        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            if (nl < 0) {
                throw new IllegalArgumentException();
            }
            body = input.substring(nl + 1);
        }

        // 숫자 토큰 분리
        String[] tokens = StrCalculator.splitNumbers(body, customDelimiter);

        // 합산 & 검증
        int total = StrCalculator.sumNumbers(tokens);

        // 결과 출력
        System.out.println("결과 : " + total);
    }
}
