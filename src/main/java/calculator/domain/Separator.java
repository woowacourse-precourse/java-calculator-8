package calculator.domain;

import java.util.HashSet;

public class Separator {
    private final HashSet<Character> delimiters = new HashSet<>();

    public Separator() {
        delimiters.add(',');
        delimiters.add(':');
    }

    public String findCustomDelimiter(String str) {
        if (str.startsWith("//")) {
            if (str.startsWith("\\n", 3)) {
                delimiters.add(str.charAt(2));
            } else {
                throw new IllegalArgumentException("커스텀 구분자가 잘못되었음");
            }
        }
        return str.substring(5);
    }
}
