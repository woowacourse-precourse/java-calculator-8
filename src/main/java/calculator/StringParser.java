package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {

    private static final String DEFAULT_DELIMITER = "[,:]"; // 기본 구분자

    public List<Integer> parse(String input) {
        // " 따옴표 제거
        if (input != null) {
            input = input.trim().replaceAll("^\"|\"$", "");
        }
        // 빈 문자열 -> 빈 배열 반환
        if (input == null || input.isEmpty()) {
            return new ArrayList<>();
        }

        // 커스텀 구분자 확인
        String delimiter = DEFAULT_DELIMITER;
        String numbersString = input;

        Matcher m = Pattern.compile("//(.+)\\\\n(.*)").matcher(input);

        if (m.find()) {
            delimiter = Pattern.quote(m.group(1)); // 커스텀 구분자를 정규식 패턴으로 이스케이프
            numbersString = m.group(2);          // 실제 숫자 부분만 추출
        }

        String[] tokens = numbersString.split(delimiter);   // 분리된 문자열
        List<Integer> numbers = new ArrayList<>();  // 숫자를 저장할 배열

        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                continue;
            }

            int number = convertToNumber(token);

            // 음수 입력 확인
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다 " + "(" + number + ")");
            }

            numbers.add(number);
        }

        return numbers;
    }

    private int convertToNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            // 잘못된 입력 예외처리
            throw new IllegalArgumentException("유효하지 않은 입력 값입니다 " + "(" + token + ")");
        }
    }
}