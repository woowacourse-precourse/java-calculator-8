package calculator.io;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class IoView {
    static final String printInput = "덧셈할 문자열을 입력해 주세요.";
    static final String printResult = "결과 : ";

    public static void printAnswer(long answer){
        System.out.println(printResult+answer);
    }

    public static String input() {
        System.out.print(printInput);
        return readLine();
    }

}
