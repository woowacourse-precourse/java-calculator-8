package calculator;

import java.math.BigDecimal;
import java.util.List;

public class Calculator {

    InputParser inputParser;

    public Calculator() {
        this.inputParser = new InputParser();
    }

    public BigDecimal getSum(String input) {
        List<BigDecimal> numbers = inputParser.getNumbers(input);

        BigDecimal answer = new BigDecimal(0);
        for (BigDecimal number : numbers) {
            answer = answer.add(number);
        }

        return answer;
    }
}
