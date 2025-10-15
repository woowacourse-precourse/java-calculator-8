package calculator.model;

public class InputProcessor {
    private NumberList numberList;
    private Separator separator = new Separator();

    public NumberList numberStringToIntegerList(String inputString) {
        if (inputString.startsWith("//")) { // 커스텀 구분자 추가
            separator.addCustomSeparator(inputString);
            inputString = inputString.substring(inputString.indexOf("\\n") + 2); // 입력 문자열 커스텀 문자열 뒤부터 재정의
        }

        numberList = NumberParser.parseInputString(inputString, separator); // 입력 문자열 구분자로 파싱해 정수 리스트로 변환

        return numberList;
    }
}
