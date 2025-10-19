package calculator.domain.parser;

public class InputParser {

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";

    public static Numbers parse(String text) {
        // 이 단계에서는 커스텀 구분자는 아직 처리하지 않고 기본 구분자만 처리
        String[] numberStrings = text.split(DEFAULT_DELIMITER_REGEX);
        return new Numbers(numberStrings);
    }
}