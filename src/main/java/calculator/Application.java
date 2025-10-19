package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    public static void main(String[] args) {
        String inputText = getInputText();

        TextParser parser = new TextParser(inputText);
        String[] parsedText = parser.parseNumbers();
    }


    private static String getInputText(){
        System.out.println(INPUT_MESSAGE);
        return Console.readLine();
    }
}
