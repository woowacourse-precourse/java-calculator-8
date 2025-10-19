package calculator;

import adder.Add;
import camp.nextstep.edu.missionutils.Console;
import exception.CheckError;

public class Run {
    static void run() {

        String input;
        boolean isDefault;

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = Console.readLine();

        isDefault = CheckError.checkError(input);
        int result = Add.add(input, isDefault);

        System.out.println("결과 : " + result);
    }
}
