package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        System.out.println("Input String: ");
        String input = readLine();

        Delimiter.setDelimiter(input);

        String[] splitString = Parser.stringSplit(Delimiter.getCalcString());
        Double[] calcNums = Parser.stringToNum(splitString);

        Double result = Calculator.addNums(calcNums);

        System.out.println("결과: " + result);
    }
}
