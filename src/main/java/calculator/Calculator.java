package calculator;

import calculator.strategy.DelimiterStrategy;
import java.util.ArrayList;
import java.util.List;

/**
 * 계산 클래스
 */
public class Calculator {

    private InputParser parser;
    private String input;
    public Calculator(String input) {
        this.parser = new InputParser();
        this.input = input;
    }

    private List<Integer> getNumbers(String input){
        return parser.parseInput(input);
    }


    public int calc(){

        List<Integer> numList = getNumbers(input);
        return numList.stream().mapToInt(Integer::intValue).sum();
    }
}
