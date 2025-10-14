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

    private Optional<Character> getCustomSeparator(String userString) {
        if (!userString.startsWith(CUSTOM_SEPARATOR_START)) {
            return Optional.empty();
        }
        if (!userString.contains(CUSTOM_SEPARATOR_END)) {
            throw new IllegalArgumentException("커스텀 구분자를 인식할 수 없습니다.");
        }

        String customSeparator = userString.substring(
                CUSTOM_SEPARATOR_START.length(), userString.indexOf(CUSTOM_SEPARATOR_END));

        if (customSeparator.isEmpty()) return Optional.empty();
        if (customSeparator.length() > 1) {
            throw new IllegalArgumentException("커스텀 구분자의 길이는 1이어야 합니다.");
        }
        return Optional.of(customSeparator.charAt(0));
    }

    private List<String> separateUserString(String userString, Set<Character> separators) {
        String delim = getDelim(separators);
        StringTokenizer st = new StringTokenizer(userString, delim);
        List<String> strings = new ArrayList<>();
        while (st.hasMoreTokens()) {
            strings.add(st.nextToken());
        }
        return strings;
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
