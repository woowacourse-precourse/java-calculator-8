package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String readInput(){
        String input = Console.readLine();
        return convertEscapeSequences(input);
    }

    private String convertEscapeSequences(String input) {
        return input.replace("\\n", "\n")
                .replace("\\t", "\t")
                .replace("\\r", "\r");
    }

    public void close(){
        Console.close();
    }
}