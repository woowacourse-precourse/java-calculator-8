package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private final Validator validator;

    public Calculator(Validator validator) {
        this.validator = validator;
    }

    public int calculate(String userInput) {
        // 받은 입력에서 null 검증하기
        validator.validateNull(userInput);
        if (userInput.isBlank()) {
            return 0;
        }
        // 받은 입력에서 커스텀 구분자를 구분하기
        String[] separated = separate(userInput);
        // 문자열 구분자로 분리하는 기능
        String[] numberParts = splitInput(separated[0], separated[1]);
        // 분리한 배열에서 수를 추출하는 기능
        List<Integer> numbers = convert(numberParts);
        // 추출한 수를 합하여 결과를 계산하는 기능
        return makeSum(numbers);
    }

    private int makeSum(List<Integer> numbers) {
        int result = 0;
        for (int n : numbers) {
            result += n;
        }
        return result;
    }

    private List<Integer> convert(String[] numberParts) {
        List<Integer> numbers = new ArrayList<>();
        for (String part : numberParts) {
            numbers.add(parse(part));
        }
        return numbers;
    }

    private int parse(String part) {
        validator.validateNumber(part.trim());
        int n = Integer.parseInt(part.trim());
        validator.validatePositive(n);
        return n;
    }

    private String[] splitInput(String delimiterRegex, String numbersInput) {
        return numbersInput.split(delimiterRegex);
    }

    private String[] separate(String userInput) {
        if (userInput.startsWith("//")) {
            String[] separated = userInput.split("\\\\n", 2);
            String custom = processCustom(separated[0]);
            String tail = separated[1];
            String delimiterRegex = makeRegex(custom);
            return new String[]{delimiterRegex, tail};
        }
        return new String[]{makeRegex(), userInput};
    }

    private String makeRegex(String custom) {
        return "[,:" + custom + "]+";
    }

    private String makeRegex() {
        return "[,:]+";
    }

    private String processCustom(String customRaw) {
        String custom = customRaw.substring(2);
        validator.validateCustom(custom);
        return custom.replaceAll("[\\\\\\[\\]]", "\\\\$0");
    }
}
