package calculator.service;

import calculator.Validator;

import java.util.ArrayList;
import java.util.List;

public class Separator {

    private final Validator validator;

    public Separator(Validator validator) {
        this.validator = validator;
    }

    public String getCustomDelimiter(String input) {
        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            validator.validateCustomDelimiterFormat(endIdx);
            String delimiter = input.substring(2, endIdx);
            validator.validateCustomDelimiter(delimiter);
            return escapeIfSpecialChar(delimiter);
        }
        return null;
    }

    public List<Integer> getNumbers(String input, String delimiter) {
        if(delimiter == null) {
            delimiter = "[,:]";
        } else {
            int idxAfterDelimiter = input.indexOf("\\n") + 2;
            input = input.substring(idxAfterDelimiter);
        }

        String[] tokens = input.split(delimiter);
        validator.validateTokens(tokens);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int num = Integer.parseInt(token);
            validator.validateNumber(num);
            numbers.add(num);
        }
        return numbers;
    }

    // 구분자에 특수 문자가 있는 경우 escape 처리
    public String escapeIfSpecialChar(String delimiter) {
        StringBuilder escaped = new StringBuilder();
        String regexSpecialChars = ".^$|?*+()[]{}\\";
        for (char c : delimiter.toCharArray()) {
            if (regexSpecialChars.indexOf(c) != -1) {
                escaped.append("\\");
            }
            escaped.append(c);
        }
        return escaped.toString();
    }

}
