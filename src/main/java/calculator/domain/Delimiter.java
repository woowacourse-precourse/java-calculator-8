package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Delimiter {
    public static final Pattern CUSTOM = Pattern.compile("//(.)\\n(.*)");
    public static final String DEFAULT_DELIMITER = "[,:]";

    private String regex;
    private String body;

    public static Delimiter of(String s) {
    }

    public String regex() {}
    public String body() {}
}
