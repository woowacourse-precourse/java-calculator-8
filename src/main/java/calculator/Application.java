package calculator;

import static camp.nextstep.edu.missionutils.Console.*;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = readLine();
        StringCalculator str = new StringCalculator();
        int add = str.add(input);
        System.out.println("결과 : "+add);
    }
}
