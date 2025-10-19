package calculator.parsing;

import calculator.input.metadata.InputMetadata;

public record ParseContext(InputRecord inputRecord, RegexRecord regexRecord, InputMetadata inputMetadata) {

    public ParseContext(InputRecord inputRecord) {
        this(inputRecord, RegexFactory.getDefaultRegex(), new InputMetadata("+", "default"));
    }

    public ParseContext(InputRecord inputRecord, InputMetadata inputMetadata) {
        this(inputRecord, RegexFactory.getDefaultRegex(), inputMetadata);
    }

    public ParseContext(InputRecord inputRecord, RegexRecord regexRecord) {
        this(inputRecord, regexRecord, new InputMetadata("+", "default"));
    }
}