package calculator.service;

import java.util.regex.Pattern;

public class StringCalculator {

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 1. 기본 구분자
        String delimiter = "[,:]";
        String nums = input;

        // 2. 커스텀 구분자 지정
        input = input.replace("\\n", "\n"); // \로 개행문자 입력할 경우 변환

        if (input.startsWith("//")) {
            int numsIndex = input.indexOf("\n");
            delimiter = Pattern.quote(input.substring(2, numsIndex));
            nums = input.substring(numsIndex + 1);
        }

        // 문자열 파싱
        String[] parts = nums.split(delimiter);
        int total = 0;
        for (String p : parts) {
            String token = p.strip();
            if (token.isEmpty()) continue;

            int n = Integer.parseInt(token);
            total += n;
        }
        return total;
    }
}
