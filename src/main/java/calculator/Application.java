package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        List<String> delimiterList = new ArrayList<>();
        delimiterList.add(",");
        delimiterList.add(":");

        // 앞에 "//"가 있는지 확인
        if (str.startsWith("//")) {
            str = str.substring(2);
        }

        // 그 뒤에 "\n"이 있는지 확인
        if (str.contains("\\n")) {
            int index = str.indexOf("\\n");
            String newDelimiter = str.substring(0, index);
            delimiterList.add(newDelimiter);
            str = str.substring(index + 2);
        }

        // 문자열에서 숫자와 구분자 분류한 뒤 결과 계산하기
        long sum = 0L;
        String regex = listToRegex(delimiterList);
        String[] numbers = str.split(regex);
        for (String number : numbers) {
            sum += Long.parseLong(number);
        }

        System.out.println("결과 : " + sum);

        Console.close();
    }

    private static String listToRegex(List<String> list) {
        String delimiters = String.join(",", list.toString());
        return "[" + delimiters + "]";
    }
}
