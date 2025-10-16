package calculator.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import calculator.domain.Expression;
import calculator.domain.Numbers;
import org.junit.jupiter.api.Test;

class NumberParserTest {

    @Test
    void 커스텀_구분자가_있는_문자열이_주어질때() {
        NumberParser numberParser = new NumberParser();
        Expression expression = Expression.of("//can\\n1can2can3");
        Numbers numbers = numberParser.parse(expression);
        String[] nums = new String[]{"1", "2", "3"};
        Numbers target = Numbers.from(nums);
        assertEquals(target, numbers);
    }

    @Test
    void 구분자가_없는_문자열이_주어질때() {
        NumberParser numberParser = new NumberParser();
        Expression expression = Expression.of("1");
        Numbers numbers = numberParser.parse(expression);
        String[] nums = new String[]{"1"};
        Numbers target = Numbers.from(nums);
        assertEquals(target, numbers);
    }

    @Test
    void 일반구분자_문자열이_주어질때() {
        NumberParser numberParser = new NumberParser();
        Expression expression = Expression.of("1:2");
        Numbers numbers = numberParser.parse(expression);
        String[] nums = new String[]{"1", "2"};
        Numbers target = Numbers.from(nums);
        assertEquals(target, numbers);
    }
}