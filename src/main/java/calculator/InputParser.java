package calculator;

import java.math.BigDecimal;
import java.util.ArrayList;

public class InputParser {

    InputChecker inputChecker;

    public InputParser() {
        this.inputChecker = new InputChecker();
    }

    public ArrayList<BigDecimal> getNumbers(String s) {
        ArrayList<String> numbersWithString = getNumbersWithStringFormat(s);

        ArrayList<BigDecimal> numbers = new ArrayList<>();
        for (String number : numbersWithString) {
            inputChecker.checkValidNumber(number);
            numbers.add(new BigDecimal(number));
        }
        return numbers;
    }

    public ArrayList<String> getNumbersWithStringFormat(String s) {
        String expressions = getExpressions(s);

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

    public String getExpressions(String s) {
        int expressionIndex = 0;

        for (int i = 0; i + 4 < s.length(); i++) {
            if (s.charAt(i) == '/' && inputChecker.isCustomSeparator(s.substring(i, i + 5))) {
                inputChecker.addSeparator(s.charAt(i + 2));
                expressionIndex = i + 5;
            }
        }

        inputChecker.makeSeparatorRegexp();
        return s.substring(expressionIndex);
    }
}
