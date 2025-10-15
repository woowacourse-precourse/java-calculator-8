package calculator.model;

public class InputProcessor {

    private NumberList numberList;
    private Separator separator;

    public InputProcessor(String inputString) {
        validateInputString(inputString);
        this.separator = new Separator();
        this.numberList = createNumberListFrom(inputString);
    }

    private void validateInputString(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            throw new IllegalArgumentException("입력 문자열이 비어있습니다.");
        }
    }

    public NumberList createNumberListFrom(String inputString) {
        separator.addCustomSeparator(inputString); // 커스텀 구분자 추가
        numberList = NumberParser.parseInputString(inputString, separator);

        return numberList;
    }

    public NumberList getNumberList() {
        return numberList;
    }
}
