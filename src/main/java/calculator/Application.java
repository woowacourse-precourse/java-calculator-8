package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String separator = ",:";

        String input = Console.readLine();
        if (input.startsWith("//")) {
            separator += input.substring(2); // 커스텀 구분자는 [2]부터 '\n'까지 이므로 substring 사용

            input = Console.readLine(); // 첫 줄에서 커스텀 구분자를 받았다면 두번째 입력으로 더할 문자열 받기
        }

        try {
            if (separator.matches(".*[0-9].*")) { // 구분자에 숫자가 포함되어있으면 예외처리
                throw new IllegalArgumentException();
            }

            for (int i = 0; i < input.length(); i++) {
                if (("0123456789" + separator).indexOf(input.charAt(i)) == -1) { // 입력이 구분자도 숫자도 아닌 다른 문자일 경우
                    throw new IllegalArgumentException();
                }
            }
        } catch (Exception e) {
            return;
        }
    }
}
