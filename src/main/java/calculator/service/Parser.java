package calculator.service;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private final List<Long> parsedNumbers;

    public Parser() {
        parsedNumbers = new ArrayList<>();
    }

    /**
     * 문자열 숫자 리스트를 파싱한 숫자 리스트를 반환하는 메서드
     *
     * @param rawNumbers
     * @return parsedNumbers
     */
    public List<Long> getParsedNumbers(List<String> rawNumbers) {
        for (String rawNumber : rawNumbers) {
            parsedNumbers.add(getValidNumber(rawNumber));
        }
        return parsedNumbers;
    }

    /**
     * 유효한 숫자만 파싱하는 메서드
     *
     * @param rawNumber
     * @return number
     */
    private Long getValidNumber(String rawNumber) {
        Long number = Long.parseLong(rawNumber);
        if (number <= 0) throw new IllegalArgumentException("양의 정수만 입력으로 허용합니다.");
        return number;
    }
}
