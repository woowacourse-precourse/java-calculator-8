package calculator.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StringCalculatorService {

    private final String customDelimiterPrefix = "//";
    private final String customDelimiterSuffix = "\\n";

    private final Integer delimiterSectionLength = customDelimiterPrefix.length() + customDelimiterSuffix.length() + 1;


    /**
     * 입력 문자열을 파싱하여 숫자의 합을 구한다.
     *
     * @param input 계산할 문자열 입력값
     * @return 계산된 숫자의 합
     */
    public Double calculate(String input) {
        Set<Character> delimiters = new HashSet<>(Set.of(':', ','));

        String stripedInput = extractCustomDelimiterAndStripDeclaration(input, delimiters);
        ArrayList<Double> tokens = tokenizeByDelimiter(stripedInput, delimiters);

        return calculateSum(tokens);
    }

    /**
     * 입력에서 커스텀 구분자를 추출하고 지정문 이후의 본문을 반환한다.
     *
     * @param input 커스텀 구분자 지정문을 포함할 수 있는 원본 입력
     * @return 구분자 지정문이 제거된 입력 본문
     * @throws IllegalArgumentException 구분자 지정문 형식이 올바르지 않은 경우
     */
    public String extractCustomDelimiterAndStripDeclaration(String input, Set<Character> delimiters) {
        if (!input.startsWith(customDelimiterPrefix)) {
            return input;
        }

        if (input.length() < delimiterSectionLength) {
            return input;
        }

        char[] charsOfInput = input.toCharArray();

        int suffixIndex = 0;
        for (int i = customDelimiterPrefix.length() + 1; i < delimiterSectionLength; i++) {
            char charOfInput = charsOfInput[i];
            char charOfSuffix = customDelimiterSuffix.charAt(suffixIndex);
            if (charOfInput != charOfSuffix) {
                throw new IllegalArgumentException("입력값이 올바르지 않습니다.");
            }
            suffixIndex++;
        }

        char customDelimiter = input.charAt(customDelimiterPrefix.length());
        delimiters.add(customDelimiter);

        return input.substring(delimiterSectionLength);
    }

    /**
     * 등록된 구분자를 기준으로 문자열을 분리해 숫자 리스트로 변환한다.
     *
     * @param input 구분자로 분리할 문자열
     * @return 파싱된 숫자 리스트
     * @throws IllegalArgumentException 숫자로 해석할 수 없는 문자가 포함된 경우
     */
    public ArrayList<Double> tokenizeByDelimiter(String input, Set<Character> delimiters) {
        ArrayList<Double> parsedNumbers = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char now = input.charAt(i);

            if (delimiters.contains(now)) {
                if (!currentToken.isEmpty()) {
                    parsedNumbers.add(parseStringToDouble(currentToken.toString()));
                    currentToken.setLength(0);
                }
                continue;
            }

            if (Character.isDigit(now) || now == '.') {
                currentToken.append(now);
                continue;
            }

            throw new IllegalArgumentException("입력값이 올바르지 않습니다.");
        }

        if (!currentToken.isEmpty()) {
            parsedNumbers.add(parseStringToDouble(currentToken.toString()));
        }
        return parsedNumbers;
    }

    /**
     * 문자열을 실수로 변환한다.
     *
     * @param numString 변환할 문자열
     * @return 변환된 실수 값
     * @throws IllegalArgumentException 숫자가 아닌 입력이 존재하는 경우
     */
    public double parseStringToDouble(String numString) {
        try {
            return Double.parseDouble(numString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값은 입력될 수 없습니다.");
        }
    }

    /**
     * 숫자 리스트의 합계를 계산한다.
     *
     * @param tokens 합계를 구할 숫자 리스트
     * @return 합계 결과
     */
    public Double calculateSum(List<Double> tokens) {
        if (tokens.isEmpty()) {
            return 0.0;
        }
        return tokens.stream().reduce(0.0, Double::sum);
    }
}
