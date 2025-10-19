package calculator.output.formatter;

import java.util.List;

public class FormatterFactory {
    public static List<ResultFormatter> defaultFormatters() {
        return List.of(
                new PlainTextFormatter(),
                new JsonResultFormatter()
        );
    }
}
