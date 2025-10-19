package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    public int calculate(String userInput) {
        // 받은 입력에서 null 검증하기
        validateNull(userInput);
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
        try {
            int n = Integer.parseInt(part.trim());
            validateNumber(n);
            return n;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력하신 [" + part + "] 은(는) 양의 정수가 아닙니다. 다시 입력해 주세요.");
        }
    }

    private void validateNumber(int n) {
        if(n < 1) {
            throw new IllegalArgumentException("입력하신 [" + n + "] 은(는) 양의 정수가 아닙니다. 다시 입력해 주세요.");
        }
    }

    private String[] splitInput(String delimiterRegex, String numbersInput) {
        return numbersInput.split(delimiterRegex);
    }

    private void validateNull(String userInput) {
        if (userInput == null) {
            throw new IllegalArgumentException("null은 입력할 수 없습니다.");
        }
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
        validateCustom(custom);
        return custom.replaceAll("[\\\\\\[\\]]", "\\\\$0");
    }

    private void validateCustom(String custom) {
        // 한개보다 많은 구분자 입력
        if (custom.length() > 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 자리의 문자를 입력해주세요.");
        }
        // 기본 구분문자
        if (custom.equals(":") || custom.equals(",")) {
            throw new IllegalArgumentException("기본 구분자 이외의 문자를 커스텀 구분자로 지정해 주세요.");
        }
        if (custom.isBlank() || custom.equals(" ")) {
            throw new IllegalArgumentException("커스텀 구분자를 지정해 주세요. 빈 칸은 지정할 수 없습니다.");
        }
        if (custom.matches("[0-9]")) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 사용할 수 없습니다. 다시 입력해 주세요.");
        }
    }
}
