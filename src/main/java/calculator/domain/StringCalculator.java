package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator implements Calculator {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);

    @Override
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String trimmed = input.trim();

        String expression = trimmed;
        String splitRegex = "[,:]";
        Character customCh = null;

        if(trimmed.startsWith("//")){
            Matcher m = CUSTOM_HEADER.matcher(trimmed);
            if(!m.matches()){
                throw new IllegalArgumentException("커스텀 구분자 문법 오류");
            }

            customCh = m.group(1).charAt(0);

            if (Character.isDigit(customCh)) {
                throw new IllegalArgumentException("커스텀 구분자는 숫자일 수 없습니다.");
            }
            expression = m.group(2);
            splitRegex = "[,:" + Pattern.quote(String.valueOf(customCh)) + "]";
        }

        for(char c : expression.toCharArray()){
            if (Character.isDigit(c) || Character.isWhitespace(c) || c == ',' || c == ':')
                continue;
            if (customCh != null && c == customCh)
                continue;
            throw new IllegalArgumentException("허용되지 않은 구분자 또는 문자: " + c);
        }

        String[] tokens = expression.split(splitRegex, -1);
        int sum = 0;
        for (String t : tokens) {

            String token =  t.trim();

            if (token.isEmpty())
                throw new IllegalArgumentException("숫자 토큰이 비어있습니다.");

            if (!token.chars().allMatch(Character::isDigit))
                throw new IllegalArgumentException("숫자만 입력 가능합니다: "+ token);

            int n = Integer.parseInt(token);

            if(n <= 0)
                throw new IllegalArgumentException("양수만 허용합니다: "+ n);

            sum += n;
        }
        return sum;
    }
}

