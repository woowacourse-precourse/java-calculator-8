package calculator.domain;

import java.util.List;
import java.util.ArrayList;

public class Parser {
    private Delimiter delimiter;

    Parser(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public List<String> tokens() { // 구분자를 통해 토큰 반환
        String[] tokens = delimiter.body().split(delimiter.regex());
        return List.of(tokens);
    }

    public Numbers parse() {
        // TODO: Numbers 클래스 구현 후 아래 주석 해제
        // return Numbers.from(tokens());
        return null;
    }
}
