package calculator.domain;

import java.util.*;

import static calculator.domain.constant.SeparatorRule.*;

public class StringCalculator {

    /**
     * 문자열 덧셈을 수행하는 메서드
     *
     * @param userString 사용자 입력 문자열
     * @return 덧셈 결과
     */
    public long sum(String userString) {
        Set<Character> separators = new HashSet<>(defaultSeparators);

        Optional<Character> customSeparator = getCustomSeparator(userString);
        if (customSeparator.isPresent()) {
            separators.add(customSeparator.get());
            userString = userString.substring(
                    CUSTOM_SEPARATOR_START.length() + CUSTOM_SEPARATOR_END.length() + 1);
        }

        List<String> strings = separateUserString(userString, separators);
        List<Integer> numbers = convertToInteger(strings);

        return numbers.stream().mapToLong(i -> i).sum();
    }

    /**
     * 커스텀 구분자가 선언되어 있는지 검사하고, 존재할 경우 이를 추출합니다.
     *
     * @param userInput 사용자 입력 문자열
     * @return 남은 본문 문자열과 커스텀 구분자(Optional)
     * @throws IllegalArgumentException 커스텀 구분자 선언 형식이 잘못된 경우
     */
    private ParsedSeparator extractSeparators(String userInput) {
        if (!userInput.startsWith(CUSTOM_SEPARATOR_START)) {
            return new ParsedSeparator(userInput, Optional.empty());
        }

        int endIndex = userInput.indexOf(CUSTOM_SEPARATOR_END);
        if (endIndex == -1) {
            throw new IllegalArgumentException("[Separator] 커스텀 구분자를 인식할 수 없습니다.");
        }

        String customSeparator = userInput.substring(CUSTOM_SEPARATOR_START.length(), endIndex);
        String remaining = userInput.substring(endIndex + CUSTOM_SEPARATOR_END.length());

        return new ParsedSeparator(remaining,
                customSeparator.isEmpty() ? Optional.empty() : Optional.of(customSeparator));
    }

    /**
     * 지정된 구분자들을 기준으로 입력 문자열을 분리합니다.
     *
     * @param userInput  분리 대상 문자열
     * @param separators 사용할 구분자 집합
     * @return 분리된 문자열 리스트 (빈 문자열은 제거됨)
     */
    private List<String> splitBySeparators(String userInput, Set<String> separators) {
        String regex = String.join("|", separators.stream()
                .map(Pattern::quote)
                .toList());

        return Arrays.stream(userInput.split(regex))
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private String getDelim(Set<Character> separators) {
        StringBuilder sb = new StringBuilder();
        for (Character separator : separators) {
            sb.append(separator);
        }
        return sb.toString();
    }

    private List<Integer> convertToInteger(List<String> strings) {
        List<Integer> ans = new ArrayList<>();
        try {
            for (String string : strings) {
                int number = Integer.parseInt(string);
                if (number < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                ans.add(number);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("문자열 숫자 변환에 실패했습니다.", e);
        }
        return ans;
    }
}

    /**
     * 문자열 파싱 결과를 표현하는 불변 데이터 객체.
     *
     * @param remaining       구분자 추출 후 남은 문자열
     * @param customSeparator 커스텀 구분자 (없으면 Optional.empty)
     */
    private record ParsedSeparator(String remaining, Optional<String> customSeparator) {
    }
}