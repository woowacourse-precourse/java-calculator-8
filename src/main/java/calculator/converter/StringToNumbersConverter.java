package calculator.converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class StringToNumbersConverter {

    public List<Long> convert(String input) {

        List<Character> delimiters = new ArrayList<>(List.of(',',':'));

        if (input.startsWith("//")) {
            int endIdx = input.indexOf("\\n");
            if (endIdx == -1) {
                throw new IllegalArgumentException("입력 형식이 잘못되었습니다.");
            }

            String customDelimiter = input.substring(2, endIdx);

            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 문자(한 글자)여야 합니다.");
            }

            delimiters.add(customDelimiter.charAt(0));
            input = input.substring(endIdx + 2);
        }

        String regex = makeRegex(delimiters);

        try {
            return Arrays.stream(input.split(regex))
                    .map(Long::valueOf)
                    .filter(num -> {
                        if (num < 0) throw new IllegalArgumentException("양수만 입력받을 수 있습니다.");
                        return true;
                    })
                    .toList();

        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("숫자가 아닌 값은 더할 수 없습니다.", ex);
        }
    }

    private String makeRegex(List<Character> delimiters) {
        StringBuilder regex = new StringBuilder("[");
        for (Character d : delimiters) {
            if ("\\|^][-".contains(d.toString())) regex.append("\\");
            regex.append(d);
        }
        regex.append("]");
        return regex.toString();
    }
}

