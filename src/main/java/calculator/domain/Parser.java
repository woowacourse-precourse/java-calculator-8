package calculator.domain;

import calculator.validator.InputValidator;
import java.util.ArrayList;
import java.util.List;

public class Parser {

    private List<String> parsers;

    public Parser() {
        this.parsers = new ArrayList<>(List.of(":", ","));
    }

    public void addCustomParser(String parsingTarget) {
        if (InputValidator.isHaveCustomParser(parsingTarget)) {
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

    private boolean isCustomParser(String parser) {
        return !parser.equals(":") && !parser.equals(",");
    }
}
