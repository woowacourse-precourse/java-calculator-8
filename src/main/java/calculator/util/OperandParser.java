package calculator.util;

import calculator.domain.Delimiter;
import calculator.domain.Operand;

import java.util.Arrays;
import java.util.List;

public class OperandParser {

    private OperandParser() {
    }

    public static List<Operand> parseOperands(String expression) {
        String operandPart = DelimiterExtractor.getOperandPart(expression);
        Delimiter delimiterPattern = DelimiterExtractor.extract(expression);

        String[] operands = operandPart.split(delimiterPattern.pattern());

        return Arrays.stream(operands)
                .map(OperandParser::validate)
                .toList();
    }


    public static Operand validate(String operandStr) {
        if (!operandStr.matches("\\d+")) {
            throw new IllegalArgumentException();
        }

        return Operand.from(operandStr);
    }
}
