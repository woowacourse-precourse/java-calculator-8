package calculator.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimitersTest {

    @Test
    @DisplayName("기본 구분자는 ','와 ':'를 가진다")
    void defaultDelimiters_hasCommaAndColon() {
        Delimiters d = Delimiters.defaultDelimiters();
        Set<String> tokens = d.getTokens();

        assertTrue(tokens.contains(","), "기본 구분자에 ','가 포함되어야 함");
        assertTrue(tokens.contains(":"), "기본 구분자에 ':'가 포함되어야 함");

        String regex = d.getRegex();
        // 정규식이 두 토큰 모두를 포함하는지(순서에 의존하지 않게) 확인
        assertTrue(regex.contains(Pattern.quote(",")));
        assertTrue(regex.contains(Pattern.quote(":")));
    }

    @Test
    @DisplayName("기본 구분자 regex로 '1,2:3'은 3개의 토큰으로 분할된다")
    void defaultRegex_splitsProperly() {
        Delimiters d = Delimiters.defaultDelimiters();
        String regex = d.getRegex();

        String[] parts = "1,2:3".split(regex, -1);
        assertArrayEquals(new String[]{"1", "2", "3"}, parts);
    }

    @Test
    @DisplayName("addFromHeader(null/blank)는 동일 인스턴스를 반환한다")
    void addFromHeader_nullOrEmpty_returnsSameInstance() {
        Delimiters d = Delimiters.defaultDelimiters();
        assertSame(d, d.addFromHeader(null));
        assertSame(d, d.addFromHeader(""));
    }

    @Test
    @DisplayName("헤더 '@@@'는 '@' 하나만 추가된다(중복 무시)")
    void addFromHeader_manySameChar_dedupToOne() {
        Delimiters d = Delimiters.defaultDelimiters().addFromHeader("@@@");
        Set<String> tokens = d.getTokens();

        assertTrue(tokens.contains("@"));
        // 기본 2개(, :) + @ 1개 = 3개 이상이어야 함
        assertTrue(tokens.size() >= 3);
    }

    @Test
    @DisplayName("헤더에 공백이 있으면 공백도 구분자로 추가된다")
    void addFromHeader_spaceAdded() {
        Delimiters d = Delimiters.defaultDelimiters().addFromHeader(" ");
        assertTrue(d.getTokens().contains(" "));
    }

    @Test
    @DisplayName("헤더에 '\\'가 포함되면 'n'도 구분자로 추가된다")
    void addFromHeader_backslashAddsN() {
        // 문자열 리터럴로 백슬래시+엔 문자를 표현 → "\\n"
        Delimiters d = Delimiters.defaultDelimiters().addFromHeader("\\n");
        Set<String> tokens = d.getTokens();

        assertTrue(tokens.contains("\\"), "백슬래시 자체가 구분자여야 함");
        assertTrue(tokens.contains("n"), "'n' 문자도 구분자여야 함");
    }

    @Test
    @DisplayName("추가된 구분자들과 기본 구분자로 잘 분할된다")
    void regex_withAddedDelims_splits() {
        Delimiters d = Delimiters.defaultDelimiters().addFromHeader("@");
        String regex = d.getRegex();

        String[] parts = "1@2,3:4".split(regex, -1);
        assertArrayEquals(new String[]{"1", "2", "3", "4"}, parts);
    }

    @Test
    @DisplayName("생성자(토큰, 정규식)로 직접 구성할 수 있다")
    void ctor_tokensAndRegex() {
        Delimiters d = new Delimiters(Set.of(",", ":", "@"), "\\Q,\\E|\\Q:\\E|\\Q@\\E");
        assertTrue(d.getTokens().contains("@"));
        String[] parts = "1@2,3:4".split(d.getRegex(), -1);
        assertArrayEquals(new String[]{"1", "2", "3", "4"}, parts);
    }

    @Test
    @DisplayName("getTokens()는 불변이어야 한다")
    void tokens_areImmutable() {
        Delimiters d = Delimiters.defaultDelimiters().addFromHeader("@");
        assertThrows(UnsupportedOperationException.class, () -> d.getTokens().add("|"));
    }
}

