package calculator.resolver;

import calculator.domain.CustomParser;
import calculator.domain.DefaultParser;
import calculator.domain.Parser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DefaultParserResolverTest {

    private ParserResolver parserResolver;

    @BeforeEach
    void setUp() {
        parserResolver = new ParserResolver();
    }

    @Test
    @DisplayName("기본 구분자 패턴일 때 DefaultParser 반환")
    void 기본_구분자_패턴() {
        String input = "1,2:3";

        Parser result = parserResolver.resolve(input);

        assertThat(result).isInstanceOf(DefaultParser.class);
    }

    @Test
    @DisplayName("커스텀 구분자 패턴일 때 CustomParser 반환")
    void 커스텀_구분자_패턴() {
        String input = "//;\n1;2;3";

        Parser result = parserResolver.resolve(input);

        assertThat(result).isInstanceOf(CustomParser.class);
    }
}
