package calculator;

import java.util.regex.Pattern;

/**
 * 문자열로 입력된 숫자들을 구분자로 분리하여 더하는 계산기
 */
public class Calculator {

    /**
     * 주어진 문자열의 숫자들을 구분자로 나누어 합산한 후 반환
     * 기본 구분자: 쉼표(,)와 콜론(:)
     * 커스텀 구분자: 문자열 앞부분의 "//"와 "\n" 사이에 위치
     *
     * @param input 구분자와 양수로 구성된 문자열
     * @return 숫자들의 합
     * @throws IllegalArgumentException 음수 입력, 잘못된 형식, 정수 범위 초과 시
     */
    public int calculate(String input) {

        String delimiter;
        boolean isCustomDelimiter = false;

        if (input.isEmpty()) {
            return 0;
        }

        if (input.startsWith("//")) {
            int endOfCustomIdx = input.indexOf("\\n");

            if (endOfCustomIdx != -1) { // 커스텀 구분자 형식인 경우
                delimiter = input.substring(2, endOfCustomIdx);

                input = input.substring(endOfCustomIdx + 2);
                isCustomDelimiter = true;

            } else { // 커스텀 구분자 형식이 아닌 경우
                throw new IllegalArgumentException("유효하지 않은 커스텀 구분자 형식입니다. " +
                        "\\n이 존재하지 않거나 잘못된 문자열이 포함되어 있습니다.");
            }
        } else { // 기본 구분자: 쉼표 또는 콜론으로 토큰 추출
            delimiter = ",|:";
        }

        String[] tokenArr;
        if (isCustomDelimiter) {
            // 커스텀 구분자가 정규표현식 특수 문자로 인식되는 것을 방지
            tokenArr = input.split(Pattern.quote(delimiter));

        } else {
            tokenArr = input.split(delimiter);

        }

        int sumOfTokens = 0;
        for (String token : tokenArr) {
            token = token.trim();
            if (token.isEmpty()) {
                continue;
            }

            int value;
            try {
                value = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("파싱된 토큰이 숫자가 아닌 문자이거나, " +
                        "정수 범위를 초과하였습니다. 토큰 원본: " + token);
            }

            if (value < 0) {
                throw new IllegalArgumentException("입력된 숫자에 음수가 포함되어 있습니다: " + value);
            }
            sumOfTokens += value;
        }

        return sumOfTokens;
    }
}
