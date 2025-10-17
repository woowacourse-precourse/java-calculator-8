package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public List<Integer> parse(Preprocessor.PreprocessResult preprocessResult) {
        // 빈 문자열 처리
        if (preprocessResult.numberPart.isEmpty()) {
            return new ArrayList<>();
        }

        // 구분자 리스트 구성
        List<Character> delimiters = new ArrayList<>();
        if (preprocessResult.hasCustomDelimiter) {
            delimiters.add(preprocessResult.customDelimiter);
        } else {
            delimiters.add(',');
            delimiters.add(':');
        }

        // 파싱: 데이터 변환
        return parseNumbers(preprocessResult.numberPart, delimiters);
    }

    private List<Integer> parseNumbers(String numberPart, List<Character> delimiters) {
        List<Integer> numbers = new ArrayList<>();
        StringBuilder currentNumber = new StringBuilder();

        for (int i = 0; i < numberPart.length(); i++) {
            char ch = numberPart.charAt(i);

            // 구분자인지 확인
            boolean isDelimiter = false;
            for (char delimiter : delimiters) {
                if (ch == delimiter) {
                    isDelimiter = true;
                    break;
                }
            }

            if (isDelimiter) {
                if (!currentNumber.isEmpty()) {
                    int number = Integer.parseInt(currentNumber.toString());
                    validateNumber(number);
                    numbers.add(number);
                    currentNumber = new StringBuilder();
                }
            } else {
                currentNumber.append(ch);
            }
        }

        // 마지막 숫자 처리
        if (!currentNumber.isEmpty()) {
            int number = Integer.parseInt(currentNumber.toString());
            validateNumber(number);
            numbers.add(number);
        }

        return numbers;
    }

    private void validateNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}