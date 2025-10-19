package calculator.parser;

import calculator.validation.Validator;

public class Parser {

    private final String input;
    private String numbersPart;

    private final String DELIMITER = ",:"; // 기본 구분자 (,) 또는 (:)
    private String customDelimiter = "";

    public Parser(String input) {
        this.input = input;
        numbersPart = this.input;
    }

    // 커스텀 구분자 추가
    public void addCustomParser() {
        // 커스텀 구분자 추출
        customDelimiter = input.substring(2, 3);

        // 커스텀 구분자 -> 숫자가 아닌지
        Validator.notNumeric(customDelimiter, "= 잘못된 커스텀 구분자입니다. 숫자는 구분자로 사용할 수 없습니다.");

        // 커스텀 형식 제거 -> 숫자와 구분자만 추출
        numbersPart = input.substring(5);
    }

    public String[] parse() {
        return numbersPart.split("[" + DELIMITER + customDelimiter + "]");
    }

    public String getInput() {
        return input;
    }
}
