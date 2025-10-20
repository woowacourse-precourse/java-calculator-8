package calculator;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    static String input;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 문자열 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = sc.nextLine();
        String delimiter = getDelimiter();
        int sum = add(delimiter);

        System.out.println("결과 : " + sum);
    }

    // 구분자 구하기
    static String getDelimiter() {
        // 기본 구분자
        String delimiter = ",|:";

        // 커스텀 구분자 확인
        String regex = "//(.+)\\\\n(.*)";
        Matcher matcher = Pattern.compile(regex).matcher(input);
        if (matcher.matches()) {
            delimiter += "|" + Pattern.quote(matcher.group(1));
            input = matcher.group(2);
        }
        return delimiter;
    }

    // 덧셈
    static int add(String delimiter) {
        // 자르기
        String[] numbers = input.split(delimiter);

        // 덧셈 수행
        int sum = 0;
        for (String num : numbers) {
            int numInt = 0;
            try {
                numInt = Integer.parseInt(num);
            } catch (NumberFormatException e) {
                // 지정된 구분자 이외의 구분자가 있는 경우
                // 숫자가 들어오지 않은 경우
                throw new IllegalArgumentException();
            }
            if (numInt <= 0) {
                // 양수 외의 값이 들어온 경우
                throw new IllegalArgumentException();
            }
            sum += numInt;
        }
        return sum;
    }
}
