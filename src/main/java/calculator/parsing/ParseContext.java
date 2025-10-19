package calculator.parsing;

public record ParseContext(InputRecord inputRecord, RegexRecord regexRecord, InputMetadata inputMetadata) {

    public ParseContext(InputRecord inputRecord) {
        this(inputRecord, RegexFactory.getDefaultRegex(), new InputMetadata("+", "default"));
    }

    public ParseContext(InputRecord inputRecord, RegexRecord regexRecord) {
        this(inputRecord, regexRecord, new InputMetadata("+", "default"));
    }
}