package calculator.model;

public class Operands {

    private final String operands;

    public Operands(String operands) {
        validateNull(operands);

        this.operands = operands;
    }

    private void validateNull(String operands) {
        if(operands.isBlank()) {
            throw new IllegalArgumentException("문자열은 한 글자 이상 작성해야 해요.");
        }
    }
}
