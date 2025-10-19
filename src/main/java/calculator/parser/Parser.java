package calculator.parser;

import calculator.domain.NumberValues;

public interface Parser {
    NumberValues parse(String input);
}
