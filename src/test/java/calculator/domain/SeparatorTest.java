package calculator.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SeparatorTest {

    Separator s;

    @BeforeEach
    void setup(){
        s = new Separator();
    }

    @DisplayName("커스텀 구분자 추출 확인")
    @Test
    void testRegex(){
        String str = "//!\n23//#\n";
        String result = s.saveCustomSeparator(str);
        assertThat(result).isEqualTo("!23#");
//        assertThat(s.isSeparatorExist("!")).isEqualTo(true);
//        assertThat(s.isSeparatorExist("#")).isEqualTo(true);
    }

}