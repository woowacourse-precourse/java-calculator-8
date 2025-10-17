package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberParser {

    public List<Integer> parse(String input) {
//        첫번째 조건, 입력 문자열이 올바른 형식인지 판단

//        빈문자열이 입력되면 0을 반환
        if (input.isEmpty()) {
            return List.of(0);
        }
        
        char first = input.charAt(0);
        boolean startsWithDigit = Character.isDigit(first);
        boolean startsWithCustom = input.startsWith("//");

        // 1-1. 숫자 or "//"로 시작하지 않으면 잘못된 값
        if (!(startsWithDigit || startsWithCustom)) {
            throw new IllegalArgumentException("잘못된 값: 숫자 또는 // 로 시작해야 합니다.");
        }

        String[] tokens;

        if (startsWithDigit) {
            // 1-2. 숫자로 시작하는데 기본 구분자 외 다른 문자가 있으면 잘못된 값
            // 허용: 숫자(0-9), 쉼표, 콜론
            if (!input.matches("[0-9,:]+")) {
                throw new IllegalArgumentException("잘못된 값: 기본 구분자(, :) 외의 문자가 포함됨");
            }
            // 2. 기본 구분자(, :)로 분리
            tokens = input.split("[,:]");
        } else {
            // 1-3. //{커스텀 구분자}\n 형식인지 확인 (여기서는 단일 문자 구분자 가정)
            Matcher m = Pattern.compile("^//(.)\\n(.*)$").matcher(input);
            if (!m.matches()) {
                throw new IllegalArgumentException("잘못된 커스텀 형식");
            }
            String delimiter = m.group(1);
            String numbersPart = m.group(2);

            // 커스텀 구분자 외 다른 문자가 있으면 잘못된 값 (숫자 또는 해당 구분자만 허용)
            String allowed = "^[0-9" + Pattern.quote(delimiter) + "]+$";
            if (!numbersPart.matches(allowed)) {
                throw new IllegalArgumentException("잘못된 값: 커스텀 구분자 외의 문자가 포함됨");
            }

            // 3. 커스텀 구분자로 분리
            tokens = numbersPart.split(Pattern.quote(delimiter));
        }


//        토큰 → 정수 변환
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            String t = token.trim();

            // 연속 구분자 등으로 빈 토큰이 나오면 0으로 취급
            if (t.isEmpty()) {
                numbers.add(0);
                continue;
            }

            int n;

            try {
                n = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함됨: " + t);
            }

            numbers.add(n);
        }

        return numbers;

    }

}
