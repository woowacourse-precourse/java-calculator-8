package calculator.parsing;

public record ParseContext(InputRecord inputRecord, RegexRecord regexRecord) {

    public ParseContext(InputRecord inputRecord) {
        this(inputRecord, RegexFactory.getDefaultRegex());
    }
}