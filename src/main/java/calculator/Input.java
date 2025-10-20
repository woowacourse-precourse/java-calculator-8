package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public String readInput() {
        System.out.println("덧셈할 문자열을 입력해주세요");

        String firstLine = Console.readLine();

        if (firstLine == null || firstLine.isEmpty() || firstLine.isBlank()) {
            return "";
        }

        if (firstLine.contains("\\n")) {
            return firstLine.replace("\\n", "\n");
        }

        if (firstLine.startsWith("//") && firstLine.length() == 3) {
            char customDelimiter = firstLine.charAt(2);
            if (Character.isDigit(customDelimiter)) {

                return firstLine;
            }
            String secondLine = Console.readLine();
            return firstLine + "\n" + secondLine;
        }

        return firstLine;
    }
}
