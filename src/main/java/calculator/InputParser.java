package calculator;

import java.math.BigDecimal;
import java.util.ArrayList;

public class InputParser {

    InputChecker inputChecker;

    public InputParser() {
        this.inputChecker = new InputChecker();
    }

    public ArrayList<BigDecimal> getNumbers(String s) {
        extractCustomSeparatorsToChecker(s);

        ArrayList<BigDecimal> numbers = new ArrayList<>();
        ArrayList<String> numbersWithString = extractNumbersWithStringFormat(s);

        for (String number : numbersWithString) {
            Boolean isValidNumber = inputChecker.isValidNumber(number);

            if (isValidNumber) {
                numbers.add(new BigDecimal(number));
            } else {
                throw new IllegalArgumentException("올바른 숫자 형식이 아닙니다.");
            }
        }

        return numbers;
    }

    public void extractCustomSeparatorsToChecker(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '/' && i + 4 < s.length()) {
                String str = s.substring(i, i + 5);

                if (inputChecker.isCustomSeparator(str)) {
                    inputChecker.addSeparator(s.charAt(i + 2));
                }
            }
        }

        inputChecker.makeSeparatorChecker();
        inputChecker.printSeparator();
    }

    public ArrayList<String> extractNumbersWithStringFormat(String s) {

        String expressions = extractExpressions(s);
        ArrayList<String> numbers = new ArrayList<>();
        String numberNow = "";

        for (int i = 0; i < expressions.length(); i++) {
            char characterNow = expressions.charAt(i);

            if (inputChecker.isNumber(String.valueOf(characterNow)) || characterNow == '.') {
                numberNow = numberNow.concat(String.valueOf(characterNow));
                continue;
            }

            if (inputChecker.isSeparator(String.valueOf(characterNow))) {
                if (!numberNow.isEmpty()) {
                    numbers.add(numberNow);
                    numberNow = "";
                    continue;
                }
            }

            throw new IllegalArgumentException("올바른 숫자가 아닙니다.");
        }

        numbers.add(numberNow);

        System.out.println("numbers: " + numbers);
        return numbers;
    }

    public String extractExpressions(String s) {
        int i = 0;
        String expressions = "";

        for (; i < s.length(); i++) {
            if (inputChecker.isNumber(s.substring(i, i + 1))) {
                break;
            }
        }

        expressions = s.substring(i);
        System.out.println("expressions: " + expressions);
        return expressions;
    }
}
