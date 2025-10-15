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
        if (inputString.startsWith("//")) { // 커스텀 구분자 추가
            separator.addCustomSeparator(inputString);
            inputString = inputString.substring(inputString.indexOf("\\n") + 2); // 입력 문자열 커스텀 문자열 뒤부터 재정의
        }

        numberList = NumberParser.parseInputString(inputString, separator); // 입력 문자열 구분자로 파싱해 정수 리스트로 변환

        return numberList;
    }

    public NumberList getNumberList() {
        return numberList;
    }
}
