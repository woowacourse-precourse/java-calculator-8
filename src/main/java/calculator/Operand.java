package calculator;


public class Operands {
    private final static String NOT_STRING_MESSAGE = "숫자가 아닌 문자열이 입력되었습니다.";
    private final static String NOT_POSITIVE_MESSAGE = "입력된 숫자가 양수가 아닙니다.";


    public Operands(String[] splitInput) {
        for (String elem : splitInput) {
            Operand operand = new Operand(elem);
            this.operands.add(operand);
        }
    }

    public List<Operand> getOperands() {
        return operands;
    }
}