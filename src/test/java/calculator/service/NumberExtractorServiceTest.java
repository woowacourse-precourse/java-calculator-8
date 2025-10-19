package calculator.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import model.domain.Number;
import model.domain.Numbers;
import model.domain.UserInputString;
import model.service.NumberExtractorService;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class NumberExtractorServiceTest {

    private Numbers run(String inputString) {
        UserInputString input = new UserInputString(inputString);
        NumberExtractorService nes = new NumberExtractorService(input);
        return nes.extractNumbers();
    }

    private static List<String> toStringList(Numbers numbers) {
        List<String> list = new ArrayList<>();
        for (Number number : numbers) {
            list.add(number.toString());
        }
        return list;
    }

    @Test
    void 쉼표와_콜론_구분자에서_정수와_소수를_모두_추출한다() {
        // given
        Numbers numbers = run("1,2:3.5");

        // when & then
        assertEquals(List.of("1", "2", "3.5"), toStringList(numbers));
    }

    @Test
    void 커스텀구분자가_포함된_문장에서_정수와_소수를_모두_추출한다() {
        // given
        Numbers numbers = run("///\\n1,2:3.5/34/3.42");

        // when & then
        assertEquals(List.of("1", "2", "3.5", "34", "3.42"), toStringList(numbers));
    }

    @Test
    void 숫자가_하나도_없으면_예외를_던진다() {
        // given
        UserInputString input = new UserInputString(",,:,:,:,");
        NumberExtractorService nes = new NumberExtractorService(input);

        // when & then
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, nes::extractNumbers);

        assertEquals("숫자를 입력해주세요.", ex.getMessage());
    }
}
