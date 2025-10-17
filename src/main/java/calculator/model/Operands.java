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

        this.operands = getOperandNumbers(operands);
    }

    private void validateNull(String operands) {
        if(operands.isBlank()) {
            throw new IllegalArgumentException("문자열은 한 글자 이상 작성해야 해요.");
        }
    }

    public List<Integer> getOperands() {
        return operands;
    }

    private List<Integer> getOperandNumbers(final String operands) {
        final Pattern customSeparatorPattern = Pattern.compile("//(.*?)\\\\n");
        final Matcher customSeparatorMatcher = customSeparatorPattern.matcher(operands);

        return getOperands(operands, customSeparatorMatcher);
    }

    private List<Integer> getOperands(final String operands, final Matcher customSeparatorMatcher) {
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
}
