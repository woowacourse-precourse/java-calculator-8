package calculator.io;

import calculator.parsing.InputMetadata;

import java.util.List;

public class FormatterRegistry {
    private final List<ResultFormatter> formatters;

    public FormatterRegistry() {
        this.formatters = FormatterFactory.defaultFormatters();
    }

    public void format(InputMetadata inputMetadata, int result) {
        formatters.stream()
                .filter(f -> f.supports(inputMetadata.format()))
                .findFirst()
                // default 로 fallback
                .orElseGet(() -> new PlainTextFormatter())
                .printResult(result);
    }
}
