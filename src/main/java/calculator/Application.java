package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Application {
    private static final List<String> DEFAULT_DELIMITER = List.of(",", ":");

    private static List<String> escapeRegex(List<String> delimiters) {
        List<String> escaped = new ArrayList<>();
        for (String d : delimiters) {
            escaped.add(Pattern.quote(d)); // ⚠️ 핵심 부분
        }
        return escaped;
    }

    public static void main(String[] args) {
        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITER);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 커스텀 구분자 존재 여부 확인
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            String customDelimiter = input.substring(2, newlineIndex);
            delimiters.add(customDelimiter);
            input = input.substring(newlineIndex + 2); // 숫자 부분만 남김
        }

        String regex = String.join("|", escapeRegex(delimiters));

        // 구분자를 통해서 문자열 분리
        String[] tokens = input.split(regex);

        // 분리된 문자열 숫자로 변환
        int[] numbers = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = Integer.parseInt(tokens[i]);
        }

        // 숫자들 더하기
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        System.out.println("결과: " + total);
    }
}
