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

        // 커스텀 구분자 추가
        if (str.startsWith("//") && str.contains("\\n")) {
            // "\n" 위치 확인
            int index = str.indexOf("\\n");
            if (index == 2) {
                throw new IllegalArgumentException("커스텀 구분자가 존재하지 않습니다.");
            }

            // 문자 하나씩 구분자 리스트에 추가
            for (int i = 2; i < index; i++) {
                String newDelimiter = str.substring(i, i + 1);
                delimiterList.add(newDelimiter);
            }
            str = str.substring(index + 2);
        }

        // 문자열에서 숫자와 구분자 분류한 뒤 결과 계산하기
        long sum = 0L;
        String regex = listToRegex(delimiterList);
        String[] numbers = str.split(regex);
        for (String number : numbers) {
            try {
                long num = Long.parseLong(number);
                if (num < 0) {
                    throw new IllegalArgumentException("양수를 입력해야 합니다.");
                }
                sum += num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("형식이 올바르지 않습니다.");
            }
        }

        System.out.println("결과 : " + sum);

        Console.close();
    }

    private static String listToRegex(List<String> list) {
        String delimiters = String.join("", list);
        return "[" + delimiters + "]";
    }
}
