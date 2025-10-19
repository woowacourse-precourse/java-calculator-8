package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String text) {
        // null이거나 빈 문자열인지 확인하자.
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        // "//"로 시작하는 경우 커스텀 구분자 로직으로 분기
        if (text.startsWith("//")) {
            return calculateWithCustomDelimiter(text);
        }

        // 커스텀 구분자가 없는 경우
        return calculateWithDefaultDelimiter(text);
    }

    private int calculateWithCustomDelimiter(String text) {
        // 테스트 입력값인 "\\n"을 실제 줄바꿈 문자인 '\n'으로 변환
        text = text.replace("\\n", "\n");
        // 정규 표현식 패턴을 정의.
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(text);

        if (matcher.find()) {
            // 첫 번째 그룹(구분자) 추출
            String customDelimiter = matcher.group(1);
            // 두 번째 그룹(숫자 부분) 추출
            String numbersText = matcher.group(2);

            // 추출된 숫자 부분을 커스텀 구분자로 자르기
            String[] numbers = numbersText.split(Pattern.quote(customDelimiter));
            return sum(numbers);
        }
        // 패턴이 맞지 않는 비정상적인 경우
        return 0;
    }

    private int calculateWithDefaultDelimiter(String text) {
        // 기본 구분자인 쉼표(,) 또는 콜론(:)으로 자르기
        String[] numbers = text.split("[,:]");
        return sum(numbers);
    }

    // 반복적으로 사용되는 합계 로직을 별도의 private 메서드로 분리
    // 이렇게 하면 코드 중복을 줄이고, add 메서드를 더 깔끔하게 만들 수 있음.
    private int sum(String[] numbers) {
        int total = 0;
        for (String number : numbers) {
            String trimmedNumber = number.trim();
            // 문자열 비어있나 확인.
            if (trimmedNumber.isEmpty()) {
                continue;
            }

            int parsedNumber;
            try {
                // 먼저 숫자로 변환
                parsedNumber = Integer.parseInt(trimmedNumber);
            } catch (NumberFormatException e) {
                // 숫자가 아닌 경우 요구사항에 맞는 예외로 변경하여 발생
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다.");
            }

            // 음수인지 확인하기
            if (parsedNumber < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            // 음수아니면 더하기.
            total += parsedNumber;
        }
        return total;
    }
}