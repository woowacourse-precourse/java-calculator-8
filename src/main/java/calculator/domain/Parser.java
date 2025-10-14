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
}
