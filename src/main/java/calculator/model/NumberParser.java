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

        String separatorRegex = separators.stream() // 구분자로 정규식 문자열 생성
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));

        List<Integer> numberList = Arrays.stream(inputString.split(separatorRegex)) // 문자열 파싱
            .filter(s -> !s.isEmpty())
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        return new NumberList(numberList);
    }
}
