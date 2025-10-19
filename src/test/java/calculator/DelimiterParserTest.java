package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DelimiterParserTest {

    List<BigInteger> oneToOne = List.of(
            BigInteger.valueOf(1)
    );

    List<BigInteger> oneToTen = List.of(
            BigInteger.valueOf(1),
            BigInteger.valueOf(2),
            BigInteger.valueOf(3),
            BigInteger.valueOf(4),
            BigInteger.valueOf(5),
            BigInteger.valueOf(6),
            BigInteger.valueOf(7),
            BigInteger.valueOf(8),
            BigInteger.valueOf(9),
            BigInteger.valueOf(10)
    );

    List<BigInteger> superLarge = List.of(
            BigInteger.TEN.pow(30),
            BigInteger.TEN.pow(30)
    );

    @Test
    @DisplayName("기본 구분자(\",\", \":\") 파싱 테스트 - 정상 입력")
    void parseDefaultDelimiters() {
        // given
        String input1 = "";
        String input2 = "1";
        String input3 = "1,2,3,4,5,6,7,8,9,10";
        String input4 = "1:2:3:4:5:6:7:8:9:10";
        String input5 = "1,2:3,4:5,6,7:8:9,10";
        String input6 = "1000000000000000000000000000000,1000000000000000000000000000000";

        // when
        List<BigInteger> result1 = DelimiterParser.parse(input1);
        List<BigInteger> result2 = DelimiterParser.parse(input2);
        List<BigInteger> result3 = DelimiterParser.parse(input3);
        List<BigInteger> result4 = DelimiterParser.parse(input4);
        List<BigInteger> result5 = DelimiterParser.parse(input5);
        List<BigInteger> result6 = DelimiterParser.parse(input6);

        // then
        assertEquals(result1, List.of());
        assertEquals(result2, oneToOne);
        assertEquals(result3, oneToTen);
        assertEquals(result4, oneToTen);
        assertEquals(result5, oneToTen);
        assertEquals(result6, superLarge);
    }

    @Test
    @DisplayName("기본 구분자(\",\", \":\") 파싱 테스트 - 특이 입력")
    void parseDefaultDelimiters2() {
        // given
        String input1 = ",";
        String input2 = ",:";
        String input3 = ",1,2,3,4,5,6,7,8,9,10";
        String input4 = "1:2:3:4:5:6:7:8:9:10,";
        String input5 = ":1,2:3,4:5,6,7:8:9,10:";
        String input6 = ",1000000000000000000000000000000,1000000000000000000000000000000,";

        // when
        List<BigInteger> result1 = DelimiterParser.parse(input1);
        List<BigInteger> result2 = DelimiterParser.parse(input2);
        List<BigInteger> result3 = DelimiterParser.parse(input3);
        List<BigInteger> result4 = DelimiterParser.parse(input4);
        List<BigInteger> result5 = DelimiterParser.parse(input5);
        List<BigInteger> result6 = DelimiterParser.parse(input6);

        // then
        assertEquals(result1, List.of());
        assertEquals(result2, List.of());
        assertEquals(result3, oneToTen);
        assertEquals(result4, oneToTen);
        assertEquals(result5, oneToTen);
        assertEquals(result6, superLarge);
    }

    @Test
    @DisplayName("기본 구분자(\",\", \":\") 파싱 테스트 - 예외 입력")
    void parseDefaultDelimiters3() {
        // given
        String input1 = "A";
        String input2 = "1b";
        String input3 = "1,2,3,4,5,6,7,8,9+,10";
        String input4 = "1:2:3:4:5:;6:7:8:9:10";
        String input5 = "1,2:3,-4:5,6,7:8:9,10";
        String input6 = "1000000000000000000000000000000,-1000000000000000000000000000000";

        // when  // then
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input1));
        assertEquals("잘못된 입력값입니다.", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input2));
        assertEquals("잘못된 입력값입니다.", e2.getMessage());
        IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input3));
        assertEquals("잘못된 입력값입니다.", e3.getMessage());
        IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input4));
        assertEquals("잘못된 입력값입니다.", e4.getMessage());
        IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input5));
        assertEquals("음수는 입력할 수 없습니다.", e5.getMessage());
        IllegalArgumentException e6 = assertThrows(IllegalArgumentException.class,
                () -> DelimiterParser.parse(input6));
        assertEquals("음수는 입력할 수 없습니다.", e6.getMessage());
    }

    @Test
    @DisplayName("커스텀 구분자 추출 테스트 - 커스텀 구분자가 존재하는 경우")
    void getCustomDelimiters() {
        // given
        String input1 = "//;\\n";
        String input2 = "//+-\\n";
        String input3 = "//;\\n1";
        String input4 = "//+-\\n1";
        String input5 = "//+;-\\n1;2+3+4-5;6;7;8;9-10";
        String input6 = "//\\n";

        // when
        Optional<String> result1 = DelimiterParser.getCustomDelimiters(input1);
        Optional<String> result2 = DelimiterParser.getCustomDelimiters(input2);
        Optional<String> result3 = DelimiterParser.getCustomDelimiters(input3);
        Optional<String> result4 = DelimiterParser.getCustomDelimiters(input4);
        Optional<String> result5 = DelimiterParser.getCustomDelimiters(input5);
        Optional<String> result6 = DelimiterParser.getCustomDelimiters(input6);

        // then
        assertTrue(result1.isPresent());
        assertEquals(";", result1.get());
        assertTrue(result2.isPresent());
        assertEquals("+-", result2.get());
        assertTrue(result3.isPresent());
        assertEquals(";", result3.get());
        assertTrue(result4.isPresent());
        assertEquals("+-", result4.get());
        assertTrue(result5.isPresent());
        assertEquals("+;-", result5.get());
        assertTrue(result6.isPresent());
        assertEquals("", result6.get());
    }

    @Test
    @DisplayName("커스텀 구분자 추출 테스트 - 커스텀 구분자가 존재하지 않는 경우")
    void getCustomDelimiters2() {
        // given
        String input1 = ",";
        String input2 = ",:";
        String input3 = ",1,2,3,4,5,6,7,8,9,10";
        String input4 = "1:2:3:4:5:6:7:8:9:10,";
        String input5 = ":1,2:3,4:5,6,7:8:9,10:";
        String input6 = ",1000000000000000000000000000000,1000000000000000000000000000000,";

        // when
        Optional<String> result1 = DelimiterParser.getCustomDelimiters(input1);
        Optional<String> result2 = DelimiterParser.getCustomDelimiters(input2);
        Optional<String> result3 = DelimiterParser.getCustomDelimiters(input3);
        Optional<String> result4 = DelimiterParser.getCustomDelimiters(input4);
        Optional<String> result5 = DelimiterParser.getCustomDelimiters(input5);
        Optional<String> result6 = DelimiterParser.getCustomDelimiters(input6);

        // then
        assertTrue(result1.isEmpty());
        assertTrue(result2.isEmpty());
        assertTrue(result3.isEmpty());
        assertTrue(result4.isEmpty());
        assertTrue(result5.isEmpty());
        assertTrue(result6.isEmpty());
    }

    @Test
    @DisplayName("커스텀 구분자 패턴 제거 테스트")
    void removeCustomDelimiterPattern() {
        // given
        String input1 = "//;\\n";
        String input2 = "//+-\\n";
        String input3 = "//;\\n1";
        String input4 = "//+-\\n1";
        String input5 = "//+;-\\n1;2+3+4-5;6;7;8;9-10";
        String input6 = "//\\n";

        // when
        String result1 = DelimiterParser.removeCustomDelimiterPattern(input1);
        String result2 = DelimiterParser.removeCustomDelimiterPattern(input2);
        String result3 = DelimiterParser.removeCustomDelimiterPattern(input3);
        String result4 = DelimiterParser.removeCustomDelimiterPattern(input4);
        String result5 = DelimiterParser.removeCustomDelimiterPattern(input5);
        String result6 = DelimiterParser.removeCustomDelimiterPattern(input6);

        // then
        assertEquals("", result1);
        assertEquals("", result2);
        assertEquals("1", result3);
        assertEquals("1", result4);
        assertEquals("1;2+3+4-5;6;7;8;9-10", result5);
        assertEquals("", result6);
    }
}
