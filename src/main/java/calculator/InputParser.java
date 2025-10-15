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
}
