package calculator.view;

import camp.nextstep.edu.missionutils.Console;
import java.math.BigDecimal;

public class CalculatorView {
    public String input() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }


    public void output(BigDecimal number) {
        System.out.println("결과 : " + number);
    }
}
