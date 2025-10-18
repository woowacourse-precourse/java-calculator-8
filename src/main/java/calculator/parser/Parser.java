package calculator.parser;

import static calculator.io.Output.exception;

public class Parser {

    private final String input;
    private String numbersPart;

    private final String DELIMITER = ",:"; // 기본 구분자 (,) 또는 (:)
    private String customDelimiter = "";

    public Parser(String input) {
        this.input = input;
        numbersPart = this.input;
    }

    // 커스텀 구분자 판별 여부
    public boolean isCustomDelimiterFormat() {
        // 문자열 앞부분의 "//"와 "\n" 사이에 위치하는지
        return input.startsWith("//") && input.startsWith("\\n", 3);
    }

    // 커스텀 구분자 지정하려다 실패한 경우 -> 예외처리
    public void validateCustomDelimiterFormat() {
        if (input.startsWith("/") || input.contains("\\n")) {
            exception("올바른 커스텀 구분자 형식 -> //;\\n");
        }
    }

    // 커스텀 구분자 추가
    public void addCustomParser() {
        // 커스텀 구분자 추출
        customDelimiter = input.substring(2, 3);

        // 커스텀 구분자 -> 숫자가 아닌지
        validateNotNumericDelimiter();

        // 커스텀 형식 제거 -> 숫자와 구분자만 추출
        numbersPart = input.substring(5);
    }

    // 커스텀 구분자가 숫자인지 판별 -> 숫자라면 예외, 문자라면 정상 처리
    private void validateNotNumericDelimiter() {
        try {
            exception(Integer.valueOf(customDelimiter) + " -> 잘못된 커스텀 구분자입니다. 숫자는 구분자로 사용할 수 없습니다.");
        } catch (NumberFormatException e) {
            // 숫자가 아님, 정상 처리
        }
    }

    public String[] parse() {
        return numbersPart.split("[" + DELIMITER + customDelimiter + "]");
    }

    public String getInput() {
        return input;
    }
}
