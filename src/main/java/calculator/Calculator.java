package calculator;

import java.util.regex.Pattern;

public class Calculator {

    // 덧셈 계산 수행
    public int calculate(String input) {

        String delimiter; // 구분자 역할을 하는 문자열
        boolean isCustomDelimiter = false;  // 플래그 추가

        // 빈 문자열의 경우 숫자 0 반환
        if (input.isEmpty()) {
            return 0;
        }

        if (input.startsWith("//")) { // 커스텀 구분자 인식 시작
            // 끝나는 지점 인식 필요

            int endOfCustomIdx = input.indexOf("\\n"); // "\n"의 인덱스 번호를 가져옴.

            if (endOfCustomIdx != -1) { // 커스텀 구분자 형식인 경우
                delimiter = input.substring(2, endOfCustomIdx); // "//"와 "\n" 사이의 커스텀 구분자를 가져옴.
                input = input.substring(endOfCustomIdx + 2); // 문자열 앞 "//"부터 "\n" 까지를 제외한 문자열
                isCustomDelimiter = true;

            } else { // 커스텀 구분자 형식이 아닌 경우
                delimiter = ",|:";
            }
        } else { // 기본 구분자: 쉼표 또는 콜론으로 토큰 추출
            delimiter = ",|:";
        }


        String[] tokenArr; // 구분자를 기준으로 문자열을 분해, 문자 토큰을 배열에 저장.
        if (isCustomDelimiter) {
            // 커스텀 구분자가 정규표현식 특수기호로 인식되는 것을 막음.
            tokenArr = input.split(Pattern.quote(delimiter));

        } else {
            tokenArr = input.split(delimiter);

        }

        int sumOfTokens = 0;
        for (String token : tokenArr) {
            token = token.trim();
            if (token.isEmpty()) { // 숫자가 아닐 경우 패스
                continue;
            }
            sumOfTokens += Integer.parseInt(token);
            // System.out.println(sumOfTokens);
        }

        // for logging
        // System.out.println("final sum: " + sumOfTokens + "\n");

        // 토큰 값의 합 반환
        return sumOfTokens; // 덧셈 결과

    }
}
