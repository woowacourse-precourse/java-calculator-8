package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = Console.readLine();

        try {
            StringCalculator calculator = new StringCalculator();
            int result = calculator.add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("잘못된 입력입니다: " + e.getMessage());
        }
    }
}

class StringCalculator {
    int add(String text) {
        // 문자열이 비었거나 null이면 0 반환
        if (text == null || text.isEmpty()) {
            return 0;
        }
        text = text.replace("\\n", "\n");

        String[] numbers;
        String numberString = text;

        if (text.startsWith("//")) {
            // 줄바꿈 문자 인덱스 번호
            int newLineIndex = text.indexOf('\n');

            // 만약 '\\n'을 찾지 못했다면 문제있는 입력으로 처리
            if (newLineIndex == -1) {
                throw new IllegalArgumentException("Custom separator format is invalid.");
            }
            String customSeparator = text.substring(2, newLineIndex);
            numberString = text.substring(newLineIndex + 1); // 줄바꿈 문자 다음 인덱스부터 문자열 반환

            // String의 split() 메소드가 구분자를 단순한 글자가 아닌 정규표현식으로 인식 -> Pattern.quote()로 해결
            numbers = numberString.split(Pattern.quote(customSeparator));
        } else { // 쉼표(,) 또는 콜론(:)을 구분자로 가지는 경우
            // 기본 구분자 통일
            String basicSeperator = text.replace(':', ','); // 기본 구분자 통일
            basicSeperator = basicSeperator.replace('\n', ',');
            numbers = basicSeperator.split(",");

            // 예외 케이스: 입력이 1\n2:3 인 경우
        }
        int sum = 0;
        for (String s : numbers) {
            if (s.isEmpty()) {
                continue;
            }

            int number;
            // 예외 처리 구문
            try {
                number = Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력 가능합니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }

            sum += number;
        }
        return sum;
    }
}