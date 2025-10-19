package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String intput = Console.readLine();

        InputParser parser = new InputParser();
//        List<Integer> numList = parser.extractNumList();

//        System.out.println("결과 : {}", new Calculator().sum(parser.extractNumList()));
    }
}
