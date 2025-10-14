package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Parser {

    private List<String> parsers;

    public Parser() {
        this.parsers = new ArrayList<>(List.of(":", ","));
    }

    public void addCustomParser(String parsingTarget) {
        if (isHaveCustomParser(parsingTarget)) {
            parsers.add(parsingTarget.substring(2, 3));
        }
    }

    public String buildSeparator() {
        StringBuilder separator = new StringBuilder();
        separator.append("[");
        for (String parser : parsers) {
            separator.append(parser);
        }
        separator.append("]");
        return separator.toString();
    }

    public boolean isHaveCustomerParser() {
        for (String parser : parsers) {
            if (isCustomParser(parser)) {
                return true;
            }
        }
        return false;
    }

    private boolean isHaveCustomParser(String origin) {
        if (origin.indexOf("//") == 0 && origin.indexOf("\\n") != 3) {
            throw new IllegalArgumentException("커스텀 구분자가 입력되어야 합니다.");
        }
        return origin.indexOf("//") == 0 && origin.indexOf("\\n") == 3;
    }

    private boolean isCustomParser(String parser) {
        return !parser.equals(":") && !parser.equals(",");
    }
}
