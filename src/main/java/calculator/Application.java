package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        int result = calculate(input);
        System.out.println("결과 : " + result);
    }

    private static int calculate(String input) {
        // 빈 문자열이면 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자는 쉼표와 콜론
        String delimiter = "[,:]";
        String numbersString = input;

        // 커스텀 구분자 확인 (// 로 시작하는 경우)
        if (input.startsWith("//")) {
            // \n 위치 찾기 (실제 줄바꿈 문자)
            int delimiterEndIndex = input.indexOf("\n");
            // 리터럴 \n도 확인 (백슬래시와 n)
            if (delimiterEndIndex == -1) {
                delimiterEndIndex = input.indexOf("\\n");
            }
            if (delimiterEndIndex > 0) {
                // // 와 \n 사이의 문자를 커스텀 구분자로 추출
                String customDelimiter = input.substring(2, delimiterEndIndex);
                // 정규식 특수 문자를 리터럴로 처리
                delimiter = Pattern.quote(customDelimiter);
                // \n 이후의 문자열을 숫자 부분으로 사용
                // 리터럴 \n인 경우 2글자이므로 +2
                numbersString = input.substring(delimiterEndIndex + (input.charAt(delimiterEndIndex) == '\\' ? 2 : 1));
            }
        }

        // 구분자로 문자열 분리
        String[] numbers = numbersString.split(delimiter);

        // 모든 숫자의 합 계산
        int sum = 0;
        for (String number : numbers) {
            // 빈 문자열이나 공백은 건너뛰기
            if (number.trim().isEmpty()) {
                continue;
            }
            int num = Integer.parseInt(number.trim());
            // 음수는 허용하지 않음
            if (num < 0) {
                throw new IllegalArgumentException();
            }
            sum += num;
        }

        return sum;
    }
}
