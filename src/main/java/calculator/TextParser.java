package calculator;

import java.util.ArrayList;
import java.util.Arrays;

public class TextParser {
    private String inputText;
    private ArrayList<String> separators = new ArrayList<>(Arrays.asList(",", ":"));

    public TextParser(String inputText) {
        this.inputText = inputText;
    }

    public String[] parseNumbers() {
        String[] splitedInputTexts = splitBySeparator();
        return splitedInputTexts;
    }

    private String[] splitBySeparator() {
        // Split 위한 정규 표현식
        String re = String.join("|", separators);
        return this.inputText.split(re);
    }
}
