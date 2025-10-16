package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        startCalculator();
        inputUserString();
    }

    private static void startCalculator() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    private static void inputUserString(){
        String str = Console.readLine();
        System.out.println(str);
    }
}
