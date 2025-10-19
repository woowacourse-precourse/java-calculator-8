package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Delimiter {
    public static final Pattern CUSTOM = Pattern.compile("//(.)\\n(.*)");
    public static final String DEFAULT_DELIMITER = "[,:]";

    private String regex;
    private String body;

    public Delimiter(String regex, String body) {
        this.regex = regex;
        this.body = body;
    }

    public static Delimiter of(String input) {
        String s = input.replace("\\n", "\n");
        Matcher m = CUSTOM.matcher(s); // 커스텀 패턴 매치
        if (m.matches()) {
            return new Delimiter(m.group(1), m.group(2)); // m.group(1):regex, m.group(2):body
        } else {
            return new Delimiter(DEFAULT_DELIMITER, s);
        }
    }

    public String regex() {
        return regex;
    }

    public String body() {
        return body;
    }
}