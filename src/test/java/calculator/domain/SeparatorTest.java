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
        String str1 = "//;\\n1;2;3";
        String str2 = "//!!\n23//#@\n";
        String result1 = s.replaceCustomSeparator(str1);
        String result2 = s.replaceCustomSeparator(str2);
        assertThat(result1).isEqualTo(",1,2,3");
        assertThat(result2).isEqualTo(",23,");
//        assertThat(s.isSeparatorExist("!")).isEqualTo(true);
//        assertThat(s.isSeparatorExist("#")).isEqualTo(true);
    }

}