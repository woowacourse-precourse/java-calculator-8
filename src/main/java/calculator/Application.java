package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Application {
    private static List<String> spliterList = new LinkedList<>();

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println(input);

        boolean isLongerOrEqualsThan5 = input.length() >= 5;
        if (isLongerOrEqualsThan5) {
            String customSpliter = checkCustomSpliter(input);

            boolean existsCustomSpliter = customSpliter != null;
            if (existsCustomSpliter) {
                addSpliter(customSpliter);
                input = input.substring(5);
            }
        }

        validateInput(input);

        List<String> splitedInput = splitString(input);
        int sum = sum(splitedInput);
        System.out.println("결과 : " + sum);
    }

    private static void validateInput(String input) {
        for (char c : input.toCharArray()) {
            boolean isDigit = Character.isDigit(c);
            if (isDigit) {
                // 모든 값이 양수인지 판단
                int v = Integer.parseInt(String.valueOf(c));
                if (v <= 0) throw new IllegalArgumentException();
            }
            else {
                // 구분자가 아닌 값 존재 판단
                boolean containsSpliter = spliterList.contains(String.valueOf(c));
                if (!containsSpliter) throw new IllegalArgumentException();
            }
        }




    }

    private static String checkCustomSpliter(String input) {

        String customSpliter = input.substring(0, 5);

        if (customSpliter.startsWith("//") && customSpliter.endsWith("\\n")) {
            return String.valueOf(customSpliter.charAt(2));
        }
        return null;
    }

    private static int sum(List<String> splitedInput) {
        return splitedInput.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private static void addSpliter(String spliter) {
        spliterList.add(spliter);
    }

    private static String getSpliter() {
        StringBuilder sb = new StringBuilder();
        for(String spliter: spliterList) {
            sb.append(spliter);
        }
        return sb.toString();
    }

    private static List<String> splitString(String input) {
        String spliter = getSpliter();
        List<String> stringList = List.of(input.split("[,:" + spliter + "]"));
        return stringList;
    }


}
