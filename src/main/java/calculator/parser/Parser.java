package calculator.parser;

import calculator.validation.Validator;
import java.util.ArrayList;
import java.util.List;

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
        if (Validator.isNumeric(customDelimiter)) {
            Validator.exception(Validator.inputFormat(customDelimiter) + " = 잘못된 커스텀 구분자입니다. 숫자는 구분자로 사용할 수 없습니다.");
        }

        // 커스텀 형식 제거 -> 숫자와 구분자만 추출
        numbersPart = input.substring(5);
    }

    public List<Integer> parseToNumbers() {
        return toNumbers(numbersPart.split("[" + DELIMITER + customDelimiter + "]"));
    }

    private List<Integer> toNumbers(String[] tokens) {
        List<Integer> numbers = new ArrayList<>();

        for (String token : tokens) {
            Validator.validatePositiveNumber(token, input); // ex) 숫자 형태인지, 숫자가 양수인지 -> 아니라면 예외
            numbers.add(Integer.valueOf(token));
        }

        // 구분자로만 이루어진 입력 값이었을 경우 리스트가 비어서 예외처리
        Validator.isEmpty(numbers);

        return numbers;
    }

    public int sum(List<Integer> numbers) {
        int sum = 0;
        for (Integer i : numbers) {
            sum += i;
        }
        return sum;
    }
}
