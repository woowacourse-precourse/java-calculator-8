package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {

    public String[] parse(String text) {
        // "//"로 시작하는 경우 커스텀 구분자 로직으로 분기
        if (text.startsWith("//")) {
            return parseWithCustomDelimiter(text);
        }
        // 커스텀 구분자가 없는 경우
        return parseWithDefaultDelimiter(text);
    }

    private String[] parseWithCustomDelimiter(String text) {
        // 테스트 입력값인 "\\n"을 실제 줄바꿈 문자인 '\n'으로 변환
        text = text.replace("\\n", "\n");
        // 정규 표현식 패턴을 정의.
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(text);

        if (matcher.find()) {
            // 첫 번째 그룹(구분자) 추출
            String customDelimiter = matcher.group(1);
            // 두 번째 그룹(숫자 부분) 추출
            String numbersText = matcher.group(2);
            // 추출된 숫자 부분을 커스텀 구분자로 자르기
            return numbersText.split(Pattern.quote(customDelimiter));
        }
        return new String[]{};
    }

    private String[] parseWithDefaultDelimiter(String text) {
        return text.split("[,:]");
    }
}
