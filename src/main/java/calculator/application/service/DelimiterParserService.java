package calculator.application.service;

import calculator.application.port.inbound.DelimiterParserUseCase;
import calculator.domain.Delimiter;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class DelimiterParserService implements DelimiterParserUseCase {
    private final Map<Boolean, DelimiterParseDecision> decision = new HashMap<>();

    public DelimiterParserService() {
        decision.put(true, this::customDelimiterParse);
        decision.put(false, this::defaultDelimiterParse);
    }

    @Override
    public List<String> toParse(String data) {
        return decision.get(Delimiter.isExistsCustomDelimiter(data)).apply(data);
    }
    private List<String> customDelimiterParse(String data) {
        String customDelimiter = findCustomDelimiter(data);
        Delimiter.characterValidate(customDelimiter);
        String removeCustomDelimiterData = Delimiter.removeHeaderFromData(data);
        return Pattern.compile(Pattern.quote(customDelimiter))
                .splitAsStream(removeCustomDelimiterData)
                .filter(this::isNotEmpty)
                .toList();
    }

    private List<String> defaultDelimiterParse(String data) {
        String comma = Delimiter.COMMA.getData();
        String colon = Delimiter.COLON.getData();
        return Arrays.stream(data.split(colon))
                .filter(this::isNotEmpty)
                .flatMap(parse -> toFlatMapHelper(parse, comma))
                .toList();
    }

    private String findCustomDelimiter(String data) {
        return Delimiter.extractCustomDelimiter(data);
    }
    private boolean isNotEmpty(String data) {
        return !data.isEmpty();
    }
    private Stream<String> toFlatMapHelper(String data, String delimiter) {
        return Arrays.stream(data.split(delimiter)).filter(this::isNotEmpty);
    }
}
