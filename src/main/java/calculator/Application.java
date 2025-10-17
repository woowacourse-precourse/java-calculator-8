package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 1. 사용자 입력
        String input = Console.readLine();

        // 2. 구분자 찾기
        String delim = "[,;]";

        String regex = "//(.*?)\\\\n(.*)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        boolean isCustom = matcher.find();
        if (isCustom) {
            delim = matcher.group(1);
            input = matcher.group(2);
        }

        // 3. 문자열 분리
        String[] strArr = input.split(delim);

        // 4. 문자열 숫자 변환
        List<Integer> nums = new ArrayList<>();
        for (String s : strArr) {
            nums.add(Integer.parseInt(s));
        }

        // 5. 각 숫자 덧셈
        int sum = nums.stream().mapToInt(n -> n).sum();

        // 6. 덧셈 결과 출력
        System.out.println("결과 : " + sum);
    }
}
