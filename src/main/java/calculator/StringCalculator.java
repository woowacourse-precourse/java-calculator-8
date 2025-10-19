package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String text) {
        // null이거나 빈 문자열인지 확인하자.
        if (text == null || text.isEmpty()) {
            return 0;
        }

        // 정규 표현식 패턴을 정의.
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(text);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1); // 첫 번째 그룹(구분자) 추출
            String[] numbers = matcher.group(2).split(customDelimiter); // 두 번째 그룹(숫자 부분)을 커스텀 구분자로 자르기
            return sum(numbers);
        }

        // 커스텀 구분자가 없는 경우
        String[] numbers = text.split("[,:]");
        return sum(numbers);
    }

    // 반복적으로 사용되는 합계 로직을 별도의 private 메서드로 분리
    // 이렇게 하면 코드 중복을 줄이고, add 메서드를 더 깔끔하게 만들 수 있음.
    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            int parseNumber = Integer.parseInt(number); // 먼저 숫자로 변환

            // 음수인지 확인하기
            if (parseNumber < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            total += parseNumber; // 음수아니면 더하기.
        }
        return total;
    }
}