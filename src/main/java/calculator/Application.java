package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = readLine();

        List<String> delimiter = new ArrayList<>(List.of(",", ":"));
        StringBuilder regexBuilder = new StringBuilder();
        regexBuilder.append("[");
        for (String delim: delimiter) {
            regexBuilder.append(delim);
        }
        regexBuilder.append("]");

        String regex = regexBuilder.toString();
        String[] numbers = input.split(regex);
    }
}
