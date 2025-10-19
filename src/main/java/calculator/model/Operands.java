package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Operands {

    private final List<Integer> operands;

    public Operands(String operands) {
        validateNull(operands);
        validateOperandsFormat(operands);

        this.operands = getOperandNumbers(operands);
    }

    private void validateNull(String operands) {
        if(operands == null || operands.isBlank()) {
            throw new IllegalArgumentException("문자열은 한 글자 이상 작성해야 해요.");
        }
    }

    private void validateOperandsFormat(String operands) {
        final Pattern customSeparatorPattern = Pattern.compile("//(.*?)\\\\n");
        final Matcher customSeparatorMatcher = customSeparatorPattern.matcher(operands);

        final boolean hasCustomSeparator = customSeparatorMatcher.find();

        String separator = "";

        if(hasCustomSeparator) {
            separator = customSeparatorMatcher.group(1);
        }

        String allPattern = "^(?:(//|" + Pattern.quote(separator) + "|[,:\\\\n]|[0-9]))*$";

        if(!operands.matches(allPattern)) {
            throw new IllegalArgumentException("올바르지 않은 형태의 문자열이에요.");
        }
    }

    private List<Integer> getOperandNumbers(final String operands) {
        final Pattern customSeparatorPattern = Pattern.compile("//(.*?)\\\\n");
        final Matcher customSeparatorMatcher = customSeparatorPattern.matcher(operands);

        final boolean hasCustomSeparator = customSeparatorMatcher.find();

        String separator = "";
        String separatorPattern = "[,:]";
        String pureOperands = operands;

        if(hasCustomSeparator) {
            separator = customSeparatorMatcher.group(1);
            separatorPattern = "[,:" + Pattern.quote(separator) + "]";
            pureOperands = operands.substring(customSeparatorMatcher.end());
        }

        return Arrays.stream(pureOperands.split(separatorPattern))
            .filter(token -> !token.isBlank())
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    }

    public List<Integer> getOperands() {
        return operands;
    }
}
