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


// F02~F03: 구분자 처리
        String[] tokens;
        if (input.startsWith("//")) {
            // 1) 개행 위치 찾기: \n, \r\n, 또는 리터럴 "\n" 모두 대응
            int splitPos = input.indexOf('\n');           // ...\n...
            int step = 1;
            if (splitPos == -1) {
                splitPos = input.indexOf("\r\n");         // ...\r\n...
                if (splitPos != -1) step = 2;
            }
            if (splitPos == -1) {
                splitPos = input.indexOf("\\n");          // ...\ <-- 백슬래시 n 두 글자
                if (splitPos != -1) step = 2;
            }

            // 2) 구분자 명세(spec)와 숫자 본문(numbers) 분리
            String spec;
            String numbers;
            if (splitPos == -1) {
                // 개행이 전혀 없으면: 구분자만 있고 숫자 본문이 비었다고 간주
                // (스펙상 허용하지 않는다면 여기서 예외로 바꿔도 됨)
                spec = input.substring(2);  // //;  혹은 //[***][#] 만 들어온 상황
                numbers = "";               // 본문 없음 → 아래 로직에서 0 처리
            } else {
                spec = input.substring(2, splitPos);        // 예: ";" 또는 "[***][#]"
                numbers = input.substring(splitPos + step); // 개행 이후 본문
            }

            // 3) 단일/복수/가변 길이 구분자 모두 지원
            String delimiterRegex;
            if (spec.startsWith("[") && spec.endsWith("]")) {
                java.util.regex.Matcher m = java.util.regex.Pattern
                        .compile("\\[(.*?)]")
                        .matcher(spec);
                java.util.List<String> quoted = new java.util.ArrayList<>();
                while (m.find()) quoted.add(java.util.regex.Pattern.quote(m.group(1)));
                if (quoted.isEmpty())
                    throw new IllegalArgumentException("구분자 명세가 비었습니다.");
                delimiterRegex = String.join("|", quoted);
            } else {
                delimiterRegex = java.util.regex.Pattern.quote(spec);
            }

            // 4) 빈 토큰 보존(-1) → 아래 F04에서 빈 토큰 예외 처리
            tokens = numbers.split(delimiterRegex, -1);

        } else {
            // 기본 구분자(, :)
            tokens = input.split(",|:", -1); // 빈 토큰 보존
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
















