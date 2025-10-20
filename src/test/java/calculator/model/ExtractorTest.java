package calculator.model;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ExtractorTest {
    private SoftAssertions softly;
    private Extractor extractor;

    @BeforeEach
    void setUp() {
        softly = new SoftAssertions();
        extractor = new Extractor();
    }

    @Test
    public void 빈_문자열_입력_시_0을_반환한다() {
        //Given
        String expression = "";
        List<Integer> expectedNumbers = List.of(0);

        //When
        List<Integer> actualNumbers = extractor.extractNumbers(expression);

        //Then
        softly.assertThat(actualNumbers).isEqualTo(expectedNumbers);
    }

    @Test
    public void 기본_구분자들로_잘_나누어진다() {
        //Given
        String expression = "1,2:3";
        List<Integer> expectedNumbers = List.of(1, 2, 3);

        //When
        List<Integer> actualNumbers = extractor.extractNumbers(expression);

        //Then
        softly.assertThat(actualNumbers).isEqualTo(expectedNumbers);
    }

    @Test
    public void 커스텀구분자로_잘_나누어진다() {
        //Given
        String expression = "//!\\n1!2!6";
        List<Integer> expectedNumbers = List.of(1, 2, 6);

        //When
        List<Integer> actualNumbers = extractor.extractNumbers(expression);

        //Then
        softly.assertThat(actualNumbers).isEqualTo(expectedNumbers);
    }

    @Test
    public void 숫자와_구분자_사이에_공백이_있어도_잘_나누어진다() {
        //Given
        String expression = "1,2  ,3, 4";
        List<Integer> expectedNumbers = List.of(1, 2, 3, 4);

        //When
        List<Integer> actualNumbers = extractor.extractNumbers(expression);

        //Then
        softly.assertThat(actualNumbers).isEqualTo(expectedNumbers);
    }
}
