package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class NumberParser {

    public static NumberList parseInputString(String inputString, Separator separators) {
        if (separators.size() > 2) { // 커스텀 구분자가 있는 경우
            inputString = inputString.substring(inputString.indexOf("\\n") + 2); // 입력 문자열 커스텀 구분자 뒤부터 재정의
        }
        validInput(inputString, separators);

        String separatorRegex = separators.stream() // 구분자로 정규식 문자열 생성
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));

        List<Integer> numberList = Arrays.stream(inputString.split(separatorRegex)) // 문자열 파싱
            .filter(s -> !s.isEmpty())
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        return new NumberList(numberList);
    }

    private static void validInput(String inputString, Separator separators) { // 구분자 외 문자가 포함되어있는지 검증하는 메서드
        String allowedCharsRegex = separators.stream() // 정수와 구분자들로 이루어진 정규식
            .map(Pattern::quote)
            .collect(Collectors.joining("|", "[0-9", "]"));

        String pattern = "^(" + allowedCharsRegex + ")+$";

        if (!inputString.matches(pattern)) {
            throw new IllegalArgumentException("입력 문자열에 구분자 외의 허용되지 않은 문자가 포함되어 있습니다.");
        }

    }
}
