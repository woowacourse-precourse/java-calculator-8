package calculator.domain;

import java.util.*;
import java.util.regex.*;

//실제 계산 담당
public class StringAddCalculator {

    public int add(String input) {
        //F01: 빈 입력이면 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }


        // F02~F03:구분자 처리
        String[] tokens;
        if (input.startsWith("//")) {
            String[] parts = input.split("\n", 2);
            String delimiter = parts[0].substring(2);
            String delimiterRegex = java.util.regex.Pattern.quote(delimiter);
            tokens = parts[1].split(delimiterRegex);

        } else {
            String delimiter = ",|:";
            //숫자 split
            tokens = input.split(delimiter);

        }

        // F04: 토큰이 숫자 문자열인지 검증한다.
        int sum = 0;
        int i = 0;
        while (i < tokens.length) {
            String raw = tokens[i];
            String t = raw.trim();

            //F04-1: 빈 토큰 금지
            if (t.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다.");

            }
            //F04-2: 숫자 문자열 검증(Integer.parseInt로 판별)
            final int n;
            try {
                n = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + t);
            }

            //F05: 음수 금지
            if (n < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + n);
            }
            sum += n;
            i++;

        }

        return sum;


    }
}
















