package calculator.parser;

import calculator.dto.Delimiters;

public interface Parser {
    String[] parse(Delimiters delimiters, String input);
}