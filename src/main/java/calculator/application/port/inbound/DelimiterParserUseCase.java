package calculator.application.port.inbound;

import java.util.List;

public interface DelimiterParserUseCase {
    List<String> toParse(String data);
}
