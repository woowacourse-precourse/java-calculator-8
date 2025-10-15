package calculator.controller;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class CalculatorController {

    private final Pattern CUSTOM_DELIMITER_SPECIFIER = Pattern.compile("^//.{1}\\\\n.*");
    private final Pattern DEFAULT_DELIMITER_PATTERN = Pattern.compile("^[,:0-9].*");
    private final Set<String> DELIMITERS =  new HashSet<>(Arrays.asList(",", ":"));

    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String[] parsed = parse(input);

        if (parsed.length == 0) {
            System.out.println("결과: " + 0);
            return;
        }

        List<Integer> numbers = getNumbers(parsed);
        int answer = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("결과: " + answer);
    }

    public List<Integer> getNumbers(String[] parsed) {
        List<Integer> numbers = new ArrayList<>();
        for (String string : parsed) {
            try {
                int number = Integer.parseInt(string);
                if (number < 0) {
                    throw new IllegalArgumentException("[ERROR] 음수는 계산할 수 없습니다.");
                }
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 문자가 입력되었습니다.");
            }
        }
        return numbers;
    }

    public String[] parse(String input) {
        if (CUSTOM_DELIMITER_SPECIFIER.matcher(input).matches()) {
            return customParser(input);
        }
        if (DEFAULT_DELIMITER_PATTERN.matcher(input).matches()) {
            return defaultParser(input);
        }
        if (input.isBlank()) {
            return new String[0];
        }
        throw new IllegalArgumentException("[ERROR] 입력 형식에 맞지 않습니다.");
    }


    private String[] customParser(String rawInput) {
        String[] split = rawInput.replaceFirst("//", "")
                .split("\\\\n");
        String[] delimiters = split[0].split("");
        DELIMITERS.addAll(Arrays.asList(delimiters));
        String input = split[1];
        return input.split(getDelimiter());
    }

    private String[] defaultParser(String input) {
        return input.split("[,:]");
    }

    private String getDelimiter() {
        return "[" + String.join("", DELIMITERS) + "]";
    }
}
