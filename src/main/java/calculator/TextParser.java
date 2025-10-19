package calculator;

import java.util.ArrayList;
import java.util.Arrays;

public class TextParser {
    private String inputText;
    private ArrayList<String> delimiters = new ArrayList<>(Arrays.asList(",", ":"));

    public TextParser(String inputText) {
        this.inputText = inputText;
    }

    public String[] parseNumbers() {
        String[] splitedInputTexts = splitByDelimiter();
        return splitedInputTexts;
    }

    private String[] splitByDelimiter() {
        // Split 위한 정규 표현식
        String re = String.join("|", delimiters);
        return this.inputText.split(re);
    }
}
