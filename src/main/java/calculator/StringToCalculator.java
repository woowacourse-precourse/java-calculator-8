package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringToCalculator {

    public static int calculate(String input){
        if (input == null || input.isEmpty()) { // 값이 비어있는 경우
            return 0;
        }

        String delimiter = ",|:"; // 기본 구분자
        String numbers = input; // 그 뒤 문자열

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.)\\\\?n(.*)").matcher(input);

            if (matcher.find()) {
                delimiter += "|" + matcher.group(1);
                numbers = matcher.group(2);
            }
        }

        String[] tokens = numbers.split(delimiter); // 구분자들 저장
        int sum = 0;

        for (String token : tokens) {
            token = token.trim(); // 공백 제거

            if (token.isEmpty()) continue;

            // 숫자 유효성 검사
            if (!token.matches("-?\\d+")) {
                throw new IllegalArgumentException("잘못된 입력: " + token);
            }

            int number = Integer.parseInt(token);

            // 음수 예외
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }

            sum += number;
        }

        return sum;
    }
}