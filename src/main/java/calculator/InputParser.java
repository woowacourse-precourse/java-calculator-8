package calculator;

import java.math.BigDecimal;
import java.util.ArrayList;

public class InputParser {

    InputChecker inputChecker;

    public InputParser() {
        this.inputChecker = new InputChecker();
    }

    public ArrayList<BigDecimal> getNumbers(String s) {
        ArrayList<BigDecimal> numbers = new ArrayList<>();
        ArrayList<String> numbersWithString = extractNumbersWithStringFormat(s);

        for (String number : numbersWithString) {
            inputChecker.checkValidNumber(number);
            numbers.add(new BigDecimal(number));
        }
        return numbers;
    }

    public ArrayList<String> extractNumbersWithStringFormat(String s) {

        String expressions = extractExpressions(s);
        ArrayList<String> numbers = new ArrayList<>();
        String numberNow = "";

        for (int i = 0; i < expressions.length(); i++) {
            char characterNow = expressions.charAt(i);

            if (inputChecker.isSingleNumber(String.valueOf(characterNow)) || characterNow == '.') {
                numberNow = numberNow.concat(String.valueOf(characterNow));
                continue;
            }

            if (inputChecker.isSeparator(String.valueOf(characterNow)) && !numberNow.isEmpty()) {
                numbers.add(numberNow);
                numberNow = "";
                continue;
            }

            throw new IllegalArgumentException("올바른 입력 형식이 아닙니다.");
        }

        numbers.add(numberNow);
        return numbers;
    }

    public String extractExpressions(String s) {
        int expressionStartIndex = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '/' && i + 4 < s.length()) {
                String str = s.substring(i, i + 5);

                if (inputChecker.isCustomSeparator(str)) {
                    inputChecker.addSeparator(s.charAt(i + 2));
                    expressionStartIndex = i + 5;
                }
            }
        }

        inputChecker.completeSeparateRegexp();

        return s.substring(expressionStartIndex);
    }
}
