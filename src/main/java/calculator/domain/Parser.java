package calculator.domain;

import java.util.List;

public class Parser {
    private final Delimiter delimiter;

    Parser(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public List<String> tokens() { // 구분자를 통해 토큰 반환
        String[] tokens = delimiter.body().split(delimiter.regex());
        return List.of(tokens);
    }

    public Numbers parse() {
        return Numbers.from(tokens());
    }
}
