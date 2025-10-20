package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static String findCustomSplitter(String input) {
        Pattern pattern = Pattern.compile("^//(.*?)\\\\n");
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            String splitter = matcher.group(1).trim();
            if (splitter.isEmpty()) {
                throw new IllegalArgumentException("splitter.empty");
            }
            return splitter;
        }
        return null;
    }

    private static List<Integer> findNumbers(String input, String customSplitter) {
        String numbersPart = input.replaceAll("//.*?\\\\n", "");

        if (numbersPart.isEmpty()) {
            return List.of(0);
        }

        String[] split;

        if (customSplitter != null) {
            split = numbersPart.split(Pattern.quote(customSplitter));
        } else {
            split = numbersPart.replaceAll(":", ",").split(",");
        }

        List<Integer> list = new ArrayList<>();
        for (String string : split) {
            Integer apply = getInteger(string);
            list.add(apply);
        }
        return list;
    }

    private static Integer getInteger(String string) {

        if (string.isEmpty()) {
            throw new IllegalArgumentException("splitNumber.empty");
        }

        int i;

        try {
            i = Integer.parseInt(string);
        } catch (Exception e) {
            throw new IllegalArgumentException("splitNumber.parse.fail");
        }

        if (i < 0) {
            throw new IllegalArgumentException("splitNumber.negative");
        }
        return i;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = sc.nextLine();
        String customSplitter = findCustomSplitter(input);
        List<Integer> numbers = findNumbers(input, customSplitter);

        int result = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("결과 : " + result);
    }
}
