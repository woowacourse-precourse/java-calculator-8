package calculator.domain;

import java.util.regex.Pattern;

public class Delimiter {
    public static final Delimiter DEFAULT_DELIMITER = new Delimiter("[,:]");

    private final String regex;

    public Delimiter(String delimiterChar) {
        this.regex = Pattern.quote(delimiterChar); // 특수문자를 정규식으로 인식하지 않도록 이스케이프
    }

    private Delimiter(String regex, boolean isRegex) { // 내부적으로만 사용하는 생성자 (기본 구분자용)
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }
}