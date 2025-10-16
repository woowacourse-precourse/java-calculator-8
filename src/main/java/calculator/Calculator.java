package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    public Sum add(String input) {
        Sum sum = new Sum(0L);
        //입력이 비어있으면 0이 답이므로
        if (input == null || input.isBlank()) return sum;

        //기본 구분자
        Token token = new Token("[:,]");
        String content = input;

        //커스텀 구분자 탐색
        final Pattern pattern = Pattern.compile("//(.)\n(.*)");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            content = matcher.group(2);
            token = token.addToken(customDelimiter);
        }

        //문자열에서 숫자만 분리하기
        Numbers nums = new Numbers(content.split(token.toString()));
        sum = nums.plus();

        return sum;
    }
}
