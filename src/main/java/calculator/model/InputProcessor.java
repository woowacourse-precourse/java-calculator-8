package calculator.model;

import java.util.List;

public class InputProcessor {

    private NumberList numberList;
    private Separator separator;

    public InputProcessor(String inputString) {
        this.separator = new Separator();
        this.numberList = createNumberListFrom(inputString);
    }

    public NumberList createNumberListFrom(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            return new NumberList(List.of());
        }
        separator.addCustomSeparator(inputString); // 커스텀 구분자 추가
        numberList = NumberParser.parseInputString(inputString, separator);

        return numberList;
    }

    public NumberList getNumberList() {
        return numberList;
    }
}
