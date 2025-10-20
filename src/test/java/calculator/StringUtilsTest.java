package calculator;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StringUtilsTest {

    @Test
    void reverse_테스트() {
        String inputStr = "123456789";
        String expected = "987654321";

        assertTrue(StringUtils.reverse(inputStr).equals(expected));
    }

    @Test
    void sortByLengthAsc_테스트() {

        String[] input = {"abcd", "abc"};
        String[] result = StringUtils.sortByLengthAsc(input[0], input[1]);

        assertTrue(result[0].equals(input[1]));
        assertTrue(result[1].equals(input[0]));

        String[] correctInput = {"abc", "abcd"};
        String[] correctResult = StringUtils.sortByLengthAsc(correctInput[0], correctInput[1]);

        assertTrue(correctResult[0].equals(correctInput[0]));
        assertTrue(correctResult[1].equals(correctInput[1]));
    }
}