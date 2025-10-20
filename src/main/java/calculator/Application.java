package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    private static final String RESULT_MESSAGE = "결과 : %d";
    public static void main(String[] args) {
        String inputText = getInputText();

        StringCalculator calculator = new StringCalculator();
        int result = calculator.calculate(inputText);
        System.out.printf(RESULT_MESSAGE, result);
    }

    private static String getInputText(){
        System.out.println(INPUT_MESSAGE);
        return Console.readLine();
    }
}
