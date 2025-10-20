package calculator;

import static camp.nextstep.edu.missionutils.Console.close;
import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        StringCalculator stringCalculator = new StringCalculator();

        String input = readLine();
        int result = stringCalculator.calculate(input);
        System.out.println("결과 : " + result);
    }
}
