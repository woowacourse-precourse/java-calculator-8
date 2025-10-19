package calculator.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExpressionTest {

    @Test
    void 입력이_빈칸으로_주어질때() {
        Expression expression = Expression.of("");
        String numberString = expression.getNumberString();
        assertEquals("0", numberString);
    }

    @Test
    void 커스텀_구분자_있는_경우() {
        Expression expression = Expression.of("//;\\n1;2;3");
        String numberString = expression.getNumberString();
        assertEquals("1;2;3", numberString);
    }

    @Test
    void 커스텀_구분자_없는_경우() {
        Expression expression = Expression.of("1;2;3");
        String numberString = expression.getNumberString();
        assertEquals("1;2;3", numberString);
    }

    @Test
    void 커스텀_구분자_추출하기() {
        Expression expression = Expression.of("//can\\n1can2can3");
        String customDelimiter = expression.extractCustomDelimiter();
        assertEquals("can", customDelimiter);
    }

    @Test
    void 커스텀_구분자가_있는_문자열(){
        Expression expression = Expression.of("//can\\n1can2can3");
        assertTrue(expression.hasCustomDelimiter());
    }

    @Test
    void 커스텀_구분자가_없는_문자열(){
        Expression expression = Expression.of("");
        assertFalse(expression.hasCustomDelimiter());
    }
}