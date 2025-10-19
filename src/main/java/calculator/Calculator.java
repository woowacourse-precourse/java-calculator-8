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

            int endOfCustomIdx = input.indexOf("\\n"); // "\n"의 인덱스 번호를 가져옴.

            if (endOfCustomIdx != -1) { // 커스텀 구분자 형식인 경우
                delimiter = input.substring(2, endOfCustomIdx); // "//"와 "\n" 사이의 커스텀 구분자를 가져옴.
                input = input.substring(endOfCustomIdx + 2); // 문자열 앞 "//"부터 "\n" 까지를 제외한 문자열
                isCustomDelimiter = true;

            } else { // 커스텀 구분자 형식이 아닌 경우
                throw new IllegalArgumentException("유효하지 않는 커스텀 구분자 형식입니다." +
                        "\\n이 존재하지 않거나 잘못된 문자열이 포함되어 있습니다.");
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

            int value;
            try { // 파싱된 토큰이 숫자가 아닌 상황 or 정수 범위 초과 상황을 예외 처리
                value = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("파싱된 토큰이 숫자가 아닌 문자이거나," +
                        "정수 범위를 초과하였습니다. 토큰 원본: " + token);
            }

            if (value < 0) { // 음수 토큰의 경우 예외 처리
                throw new IllegalArgumentException("입력된 숫자에 음수가 포함되어 있습니다: " + value);
            }
            sumOfTokens += value;
        }

        // 토큰 값의 합 반환
        return sumOfTokens; // 덧셈 결과

    }
}
