package calculator.domain;

import calculator.domain.parser.InputParser;
import calculator.domain.parser.Numbers;

public class StringCalculator {

    public static int add(String txt) {
        if (txt == null || txt.isEmpty()) return 0;

        Numbers nums = InputParser.parse(txt);

        return nums.sum();
    }

}
